import repository.StudentRepository;
import service.StudentService;
import ui.MainFrame;

public class Main {
    public static void main(String[] args){
        StudentRepository repository = new StudentRepository();
        StudentService service = new StudentService(repository);
        new MainFrame(service);
    }
}