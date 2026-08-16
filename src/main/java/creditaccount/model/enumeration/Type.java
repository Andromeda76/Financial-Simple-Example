package creditaccount.model.enumeration;

public enum Type {

    REAL {
        public int getNumber() {
            return 1;
        }
    },
    LEGAL{
        public int getNumber() {
            return 2;
        }
    };

    public abstract int getNumber();

}
