package p000X;

/* loaded from: classes10.dex */
public enum PjS implements InterfaceC55761Ro5 {
    Secp256r1(0),
    UNRECOGNIZED(-1);

    public final int value;

    PjS(int i) {
        this.value = i;
    }

    public static PjS forNumber(int i) {
        if (i != 0) {
            return null;
        }
        return Secp256r1;
    }

    @Override // p000X.InterfaceC55761Ro5
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw AbstractC50863Ofy.A0e();
    }
}
