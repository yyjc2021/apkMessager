package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class SAs extends AbstractC58358TBk implements U81 {
    public static final Object A00;
    public static final Object[] A01;
    public static final String[] A02;

    static {
        Integer numA10 = AbstractC93734aB.A10();
        String[] strArr = {"expiration_time_millis"};
        A02 = strArr;
        A01 = new Object[]{"live_location_sessions.updaters.SoftDeleteObject", "live_location_sessions", strArr, numA10, null, null, "_id = ?", 1, null, numA10};
        A00 = U6W.class;
    }

    public SAs() {
        super(A01, U6W.class);
    }

    @Override // p000X.U81
    public /* bridge */ /* synthetic */ U6S BlO(InterfaceC60146UAo interfaceC60146UAo) {
        SAn sAn = new SAn();
        sAn.A00 = interfaceC60146UAo;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return sAn;
    }
}
