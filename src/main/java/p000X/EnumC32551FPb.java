package p000X;

/* renamed from: X.FPb, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public enum EnumC32551FPb implements InterfaceC24470xs {
    READ_ONCE(0),
    REPLAYABLE(1),
    PERMANENT(2);

    public final int value;

    EnumC32551FPb(int i) {
        this.value = i;
    }

    @Override // p000X.InterfaceC24470xs
    public int getValue() {
        return this.value;
    }
}
