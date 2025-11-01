package p000X;

/* renamed from: X.Opr, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public enum EnumC51300Opr implements InterfaceC55761Ro5 {
    CALL_STATE_UNSPECIFIED(0),
    CALL_STATE_REMOTE(1),
    CALL_STATE_PRE(2),
    CALL_STATE_ACTIVE(3),
    CALL_STATE_POST(4),
    UNRECOGNIZED(-1);

    public final int value;

    EnumC51300Opr(int i) {
        this.value = i;
    }

    public static EnumC51300Opr forNumber(int i) {
        if (i == 0) {
            return CALL_STATE_UNSPECIFIED;
        }
        if (i == 1) {
            return CALL_STATE_REMOTE;
        }
        if (i == 2) {
            return CALL_STATE_PRE;
        }
        if (i == 3) {
            return CALL_STATE_ACTIVE;
        }
        if (i != 4) {
            return null;
        }
        return CALL_STATE_POST;
    }

    @Override // p000X.InterfaceC55761Ro5
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw AbstractC50863Ofy.A0e();
    }
}
