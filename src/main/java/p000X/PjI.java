package p000X;

/* loaded from: classes10.dex */
public enum PjI implements InterfaceC55581Rko {
    UNKNOWN_KEYMATERIAL(0),
    SYMMETRIC(1),
    ASYMMETRIC_PRIVATE(2),
    ASYMMETRIC_PUBLIC(3),
    REMOTE(4),
    UNRECOGNIZED(-1);

    public final int value;

    PjI(int value) {
        this.value = value;
    }
}
