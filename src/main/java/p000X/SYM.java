package p000X;

/* loaded from: classes11.dex */
public enum SYM implements InterfaceC24470xs {
    Set(0),
    Clear(1);

    public final int value;

    SYM(int i) {
        this.value = i;
    }

    public static SYM A00(int i) {
        if (i == 0) {
            return Set;
        }
        if (i != 1) {
            return null;
        }
        return Clear;
    }

    @Override // p000X.InterfaceC24470xs
    public int getValue() {
        return this.value;
    }
}
