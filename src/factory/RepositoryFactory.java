package factory;

import repository.ImagenRepository;
import repository.ImagenRepositoryImpl;
import util.VariablesEnv;
import config.OracleConnection;

public class RepositoryFactory {
    //Por ahora solo tenemos una implementacion concreta (Oracle)
    public static ImagenRepository getImagenRepository(String usuarioSeleccionado) {
        String user, pass;

        switch (usuarioSeleccionado.toLowerCase()) {
            case "areli":
                user = VariablesEnv.USER_ARELI;
                pass = VariablesEnv.PASS_ARELI;
                break;
            case "linmax":
                user = VariablesEnv.USER_LINMAX;
                pass = VariablesEnv.PASS_LINMAX;
                break;
            case "rodolfo":
                user = VariablesEnv.USER_RODOLFO;
                pass = VariablesEnv.PASS_RODOLFO;
                break;
            default:
                throw new IllegalArgumentException("¡El usuario " + usuarioSeleccionado + " no está autorizado!");
        }

        OracleConnection.getInstance(VariablesEnv.URL, user, pass);
        return new ImagenRepositoryImpl();
    }
}
