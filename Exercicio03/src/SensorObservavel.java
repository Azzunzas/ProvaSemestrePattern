public interface SensorObservavel {
    void registrarObservador(ObservadorSensor observador);
    void removerObservador(ObservadorSensor observador);
    void notificarObservadores();

}
