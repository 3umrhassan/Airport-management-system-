package model;

public class CargoTerminalFactory extends AbstractTerminalFactory {

    private CargoTerminalFactory() {}

    private static class Holder {
        private static final CargoTerminalFactory INSTANCE = new CargoTerminalFactory();
    }

    public static CargoTerminalFactory getInstance() {
        return Holder.INSTANCE;
    }

    @Override
    public Terminal createTerminal(String name, int id) {
        return new CargoTerminal(name, id);
    }
}
