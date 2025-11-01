package p000X;

/* renamed from: X.PjV, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public enum EnumC52263PjV implements InterfaceC55761Ro5 {
    LOG_TYPE_UNSPECIFIED(0),
    LOG_TYPE_CONSOLE(1),
    LOG_TYPE_CALL_EVENT(2),
    UNRECOGNIZED(-1);

    public final int value;

    EnumC52263PjV(int i) {
        this.value = i;
    }

    public static EnumC52263PjV forNumber(int i) {
        if (i == 0) {
            return LOG_TYPE_UNSPECIFIED;
        }
        if (i == 1) {
            return LOG_TYPE_CONSOLE;
        }
        if (i != 2) {
            return null;
        }
        return LOG_TYPE_CALL_EVENT;
    }

    @Override // p000X.InterfaceC55761Ro5
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw AbstractC50863Ofy.A0e();
    }
}
