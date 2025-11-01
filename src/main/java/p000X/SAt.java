package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class SAt extends AbstractC58358TBk implements U81 {
    public static final Object A00;
    public static final Object[] A01;
    public static final String[] A02;

    static {
        Integer numA10 = AbstractC93734aB.A10();
        String[] strArr = {"user_alias_id", "session_id", "optimistic_session_id", "start_time_millis", "expiration_time_millis", "message_id"};
        A02 = strArr;
        A01 = new Object[]{"live_location_sessions.updaters.UpdateObject", "live_location_sessions", strArr, numA10, null, null, "_id = ?", 1, null, numA10};
        A00 = U6W.class;
    }

    public SAt() {
        super(A01, U6W.class);
    }

    @Override // p000X.U81
    public /* bridge */ /* synthetic */ U6S BlO(InterfaceC60146UAo interfaceC60146UAo) {
        SAo sAo = new SAo();
        sAo.A00 = interfaceC60146UAo;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return sAo;
    }
}
