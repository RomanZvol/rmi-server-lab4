import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 * Віддалений інтерфейс для обчислення матриці Y3
 * Цей файл потрібен і на сервері, і на клієнті (ІДЕНТИЧНИЙ!)
 */
public interface RemoteCompute extends Remote {
    
    /**
     * Обчислює Y3 = A2 × B2 - C2
     * @param A2 - матриця A2 (n×n)
     * @param B2 - матриця B2 (n×n)
     * @return ResultData з матрицею Y3 та максимальним значенням
     * @throws RemoteException при помилках мережі
     */
    ResultData computeY3(double[][] A2, double[][] B2) throws RemoteException;
    
    /**
     * Перевірка зв'язку з сервером
     */
    String ping() throws RemoteException;
}
