package task2;

public interface RequestHandler {
    void setNextHandler(RequestHandler nextHandler);
    void handle(HttpRequest request);
}
