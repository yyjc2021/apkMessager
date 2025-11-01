package p000X;

/* renamed from: X.PjT, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public enum EnumC52261PjT implements InterfaceC55761Ro5 {
    READY(0),
    MAIN(1),
    UNRECOGNIZED(-1);

    public final int value;

    EnumC52261PjT(int i) {
        this.value = i;
    }

    public static EnumC52261PjT forNumber(int i) {
        if (i == 0) {
            return READY;
        }
        if (i != 1) {
            return null;
        }
        return MAIN;
    }

    @Override // p000X.InterfaceC55761Ro5
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw AbstractC50863Ofy.A0e();
    }
}
