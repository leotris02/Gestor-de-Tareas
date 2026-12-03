import subprocess, pathlib, tempfile, unittest, datetime
ROOT = pathlib.Path(__file__).resolve().parent
class SystemTests(unittest.TestCase):
    @classmethod
    def setUpClass(cls):
        cls.tmp = tempfile.TemporaryDirectory()
        subprocess.run(['javac','--release','8','-d',cls.tmp.name]+[str(p) for p in (ROOT/'src/main/java').rglob('*.java')],check=True)
        subprocess.run(['javac','--release','8','-cp',cls.tmp.name,'-d',cls.tmp.name,str(next((ROOT/'src/test/java').rglob('Checks.java')))],check=True)
    def test_java_checks(self):
        result=subprocess.run(['java','-cp',self.tmp.name,'com.codurance.training.tasks.Checks'],text=True,capture_output=True,check=True)
        print(result.stdout.strip())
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
    def test_deadline(self):
        out=self.cli(['add project p','add task p tarea','deadline 1 2026-12-04','show','deadline 1 2026-02-30'])
        self.assertIn('(deadline: 2026-12-04)',out)
        self.assertIn('Invalid date',out)
    def test_today(self):
        date=datetime.date.today().isoformat()
        out=self.cli(['add project p','add task p pendiente','add task p hecha','add task p sinfecha','deadline 1 '+date,'deadline 2 '+date,'check 2','today'])
        self.assertIn('pendiente',out)
        self.assertNotIn('hecha',out)
        self.assertNotIn('sinfecha',out)
    def test_custom_id(self):
        out=self.cli(['add project p','add task-id p ABC1 tarea','check ABC1','add task-id p ABC1 duplicada','add task-id p A-1 invalida','show'])
        self.assertIn('[x] ABC1: tarea',out)
        self.assertIn('Duplicate ID',out)
        self.assertIn('Invalid ID',out)
    def test_delete(self):
        out=self.cli(['add project p','add task-id p A1 borrar','delete A1','show','check A1'])
        self.assertNotIn('borrar',out)
        self.assertIn('Could not find a task with an ID of A1.',out)
    def test_views(self):
        out=self.cli(['add project p','add task p tarde','add task p pronto','add task p sinfecha','deadline 1 2026-12-30','deadline 2 2026-12-04','view by deadline'])
        self.assertLess(out.index('pronto'),out.index('tarde'))
        self.assertIn('No deadline',out)
        self.assertIn(datetime.date.today().isoformat(),self.cli(['add project p','add task p tarea','view by date']))
        self.assertIn('p\n',self.cli(['add project p','view by project']))
if __name__=='__main__': unittest.main(verbosity=2)
