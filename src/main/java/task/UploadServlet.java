package task;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

import java.io.IOException;

@WebServlet("/upload")
@MultipartConfig(fileSizeThreshold = 1024 * 1024, maxFileSize = 1024 * 1024 * 10)
public class UploadServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            Part bookPart = req.getPart("book");
            String name = bookPart.getSubmittedFileName();
            bookPart.write("D:\\" + name);
            resp.getWriter().print("Книга успешно загрузилась :)");
        } catch (Exception e) {
            resp.getWriter().print("Что-то пошло не так:(");
        }
    }
}
