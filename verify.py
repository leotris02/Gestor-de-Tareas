import subprocess, pathlib, tempfile, unittest, datetime
ROOT = pathlib.Path(__file__).resolve().parent
class SystemTests(unittest.TestCase):
    @classmethod
    def setUpClass(cls):
        cls.tmp = tempfile.TemporaryDirectory()
        subprocess.run(['javac','--release','8','-d',cls.tmp.name]+[str(p) for p in (ROOT/'src/main/java').rglob('*.java')],check=True)
    @classmethod
    def tearDownClass(cls): cls.tmp.cleanup()
    def cli(self, commands):
        return subprocess.run(['java','-cp',self.tmp.name,'com.codurance.training.tasks.TaskList'],input='\n'.join(commands+['quit'])+'\n',text=True,capture_output=True,check=True).stdout
    def test_original(self):
        out=self.cli(['add project clase','add task clase estudiar','show','check 1','show','uncheck 1','show'])
        self.assertEqual(out.count('[ ] 1: estudiar'),2)
        self.assertIn('[x] 1: estudiar',out)
    def test_missing(self):
        out=self.cli(['add task nada prueba','check 99'])
        self.assertIn('Could not find a project with the name "nada".',out)
        self.assertIn('Could not find a task with an ID of 99.',out)
if __name__=='__main__': unittest.main(verbosity=2)
