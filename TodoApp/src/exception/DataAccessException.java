package TodoApp.src.exception;

// データベースアクセスに関する例外を表すクラス
public class DataAccessException extends RuntimeException {
    public DataAccessException(String message, Throwable cause) {
        super(message, cause);
    }
}
