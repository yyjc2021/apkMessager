package p000X;

/* loaded from: classes7.dex */
public enum FNC {
    UNRECOGNIZED(-1),
    APP(0),
    PAGE(1),
    GAME(2);

    public final int mValue;

    FNC(int i) {
        this.mValue = i;
    }

    public static FNC A00(int i) {
        return i != 0 ? i != 1 ? i != 2 ? UNRECOGNIZED : GAME : PAGE : APP;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static FNC A01(String str) {
        switch (str.hashCode()) {
            case 65025:
                if (str.equals("APP")) {
                    return APP;
                }
                break;
            case 2180082:
                if (str.equals("GAME")) {
                    return GAME;
                }
                break;
            case 2448015:
                if (str.equals("PAGE")) {
                    return PAGE;
                }
                break;
        }
        return UNRECOGNIZED;
    }
}
