package task2;

public class DeleteRequestHandler extends AbstractRequestHandler {

    @Override
    public void handle(HttpRequest request) {
        if ("DELETE".equalsIgnoreCase(request.getType())) {
            System.out.println("Обробка DELETE-запиту: " + request.getUrl());
        } else {
            passToNext(request);
        }
    }
}

