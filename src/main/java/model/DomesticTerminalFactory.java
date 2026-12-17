package model;

public class DomesticTerminalFactory extends AbstractTerminalFactory {

    private DomesticTerminalFactory() {}

    public static DomesticTerminalFactory getInstance() {
        return Holder.INSTANCE;
    }

    private static class Holder {
        private static final DomesticTerminalFactory INSTANCE = new DomesticTerminalFactory();
    }

    @Override
    public Terminal createTerminal(String name, int id) {
        return new DomesticTerminal(name, id);
    }
}
