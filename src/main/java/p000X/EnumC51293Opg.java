package p000X;

/* renamed from: X.Opg, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public enum EnumC51293Opg implements InterfaceC55761Ro5 {
    IN_CALL_STATE_NONE(0),
    IN_CALL_STATE_UNKNOWN(1),
    IN_CALL_STATE_CONTACTING(2),
    IN_CALL_STATE_CONNECTING(3),
    IN_CALL_STATE_DIALING(4),
    IN_CALL_STATE_RINGING(5),
    IN_CALL_STATE_ACTIVE(6),
    IN_CALL_STATE_RECONNECTING(7),
    IN_CALL_STATE_ENDING(8),
    IN_CALL_STATE_ENDED(9),
    UNRECOGNIZED(-1);

    public final int value;

    EnumC51293Opg(int i) {
        this.value = i;
    }

    public static EnumC51293Opg forNumber(int i) {
        switch (i) {
            case 0:
                return IN_CALL_STATE_NONE;
            case 1:
                return IN_CALL_STATE_UNKNOWN;
            case 2:
                return IN_CALL_STATE_CONTACTING;
            case 3:
                return IN_CALL_STATE_CONNECTING;
            case 4:
                return IN_CALL_STATE_DIALING;
            case 5:
                return IN_CALL_STATE_RINGING;
            case 6:
                return IN_CALL_STATE_ACTIVE;
            case 7:
                return IN_CALL_STATE_RECONNECTING;
            case 8:
                return IN_CALL_STATE_ENDING;
            case 9:
                return IN_CALL_STATE_ENDED;
            default:
                return null;
        }
    }

    @Override // p000X.InterfaceC55761Ro5
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw AbstractC50863Ofy.A0e();
    }
}
