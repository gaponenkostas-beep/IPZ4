package task2;

public class PostRequestHandler extends AbstractRequestHandler {

    @Override
    public void handle(HttpRequest request) {
        if ("POST".equalsIgnoreCase(request.getType())) {
            System.out.println("Обробка POST-запиту: " + request.getUrl());
            System.out.println("Тіло: " + request.getBody());
        } else {
            passToNext(request);
        }
    }
}
