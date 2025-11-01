package p000X;

/* renamed from: X.FPc, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public enum EnumC32552FPc implements InterfaceC24470xs {
    MARK_READ(1),
    MARK_UNREAD(2),
    KEEP_AS_IS(3);

    public final int value;

    EnumC32552FPc(int i) {
        this.value = i;
    }

    @Override // p000X.InterfaceC24470xs
    public int getValue() {
        return this.value;
    }
}
