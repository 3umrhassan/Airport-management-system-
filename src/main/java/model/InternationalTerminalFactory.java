package model;

public class InternationalTerminalFactory extends AbstractTerminalFactory {

    private InternationalTerminalFactory() {}

    private static class Holder {
        private static final InternationalTerminalFactory INSTANCE = new InternationalTerminalFactory();
    }

    public static InternationalTerminalFactory getInstance() {
        return Holder.INSTANCE;
    }

    @Override
    public Terminal createTerminal(String name, int id) {
        return new InternationalTerminal(name, id);
    }
}
