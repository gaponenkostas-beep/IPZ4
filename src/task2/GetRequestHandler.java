package task2;

public class GetRequestHandler extends AbstractRequestHandler {

    @Override
    public void handle(HttpRequest request) {
        if ("GET".equalsIgnoreCase(request.getType())) {
            System.out.println("Обробка GET-запиту: " + request.getUrl());
        } else {
            passToNext(request);
        }
    }
}

