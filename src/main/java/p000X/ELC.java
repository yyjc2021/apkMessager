package p000X;

/* loaded from: classes7.dex */
public abstract class ELC {
    public static final C1CQ A00(EnumC121675o9 enumC121675o9) {
        if (enumC121675o9 != null) {
            int iOrdinal = enumC121675o9.ordinal();
            if (iOrdinal == 2) {
                return C1CQ.CANNOT_REQUEST;
            }
            if (iOrdinal == 1) {
                return C1CQ.ARE_FRIENDS;
            }
            if (iOrdinal == 4) {
                return C1CQ.INCOMING_REQUEST;
            }
            if (iOrdinal == 5) {
                return C1CQ.OUTGOING_REQUEST;
            }
            if (iOrdinal == 3) {
                return C1CQ.CAN_REQUEST;
            }
        }
        return C1CQ.UNKNOWN;
    }
}
