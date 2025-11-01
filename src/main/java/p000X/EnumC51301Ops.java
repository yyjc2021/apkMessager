package p000X;

/* renamed from: X.Ops, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public enum EnumC51301Ops implements InterfaceC55761Ro5 {
    CALL_ROLE_UNSPECIFIED(0),
    CALL_ROLE_CALLEE(1),
    CALL_ROLE_CALLER(2),
    UNRECOGNIZED(-1);

    public final int value;

    EnumC51301Ops(int i) {
        this.value = i;
    }

    public static EnumC51301Ops forNumber(int i) {
        if (i == 0) {
            return CALL_ROLE_UNSPECIFIED;
        }
        if (i == 1) {
            return CALL_ROLE_CALLEE;
        }
        if (i != 2) {
            return null;
        }
        return CALL_ROLE_CALLER;
    }

    @Override // p000X.InterfaceC55761Ro5
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw AbstractC50863Ofy.A0e();
    }
}
