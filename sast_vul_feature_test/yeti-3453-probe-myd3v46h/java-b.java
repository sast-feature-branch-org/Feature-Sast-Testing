import javax.servlet.http.HttpServletRequest;

public class Runner {
    public void run(HttpServletRequest request) throws Exception {
        String command = request.getParameter("command");
        Runtime.getRuntime().exec("sh -c " + command);
    }
}
