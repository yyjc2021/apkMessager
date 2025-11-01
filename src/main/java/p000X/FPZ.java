package p000X;

/* loaded from: classes7.dex */
public enum FPZ implements InterfaceC24470xs {
    PROMOTED(1),
    DEMOTED(2),
    SHADOWED(3);

    public final int value;

    FPZ(int i) {
        this.value = i;
    }

    @Override // p000X.InterfaceC24470xs
    public int getValue() {
        return this.value;
    }
}
