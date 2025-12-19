package task2;

public class RequestProcessor {
    private RequestHandler firstHandler;
    private RequestHandler lastHandler;

    public void addHandler(RequestHandler handler) {
        if (firstHandler == null) {
            firstHandler = handler;
            lastHandler = handler;
        } else {
            lastHandler.setNextHandler(handler);
            lastHandler = handler;
        }
    }

    public void process(HttpRequest request) {
        if (firstHandler != null) {
            firstHandler.handle(request);
        } else {
            System.out.println("Ланцюжок обробників порожній, ніхто не може обробити запит.");
        }
    }
}

