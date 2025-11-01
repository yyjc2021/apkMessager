package p000X;

/* renamed from: X.PjU, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public enum EnumC52262PjU implements InterfaceC55761Ro5 {
    UNKNOWN_ROLE(0),
    PARTICIPANT(1),
    CREATOR(2),
    UNRECOGNIZED(-1);

    public final int value;

    EnumC52262PjU(int i) {
        this.value = i;
    }

    public static EnumC52262PjU forNumber(int i) {
        if (i == 0) {
            return UNKNOWN_ROLE;
        }
        if (i == 1) {
            return PARTICIPANT;
        }
        if (i != 2) {
            return null;
        }
        return CREATOR;
    }

    @Override // p000X.InterfaceC55761Ro5
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw AbstractC50863Ofy.A0e();
    }
}
