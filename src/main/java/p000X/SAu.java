package p000X;

import com.facebook.location.platform.api.Location;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class SAu extends AbstractC58358TBk implements U81 {
    public static final Object A00;
    public static final Object[] A01;
    public static final String[] A02;

    static {
        Integer numA10 = AbstractC93734aB.A10();
        String[] strArr = {"user_name", Location.LATITUDE, "longitude", "full_address", "time_millis", "expiration_time_millis", "message_id"};
        A02 = strArr;
        A01 = new Object[]{"live_location_sharers.updaters.UpdateObject", "live_location_sharers", strArr, numA10, null, null, "_id = ?", 1, null, numA10};
        A00 = U6X.class;
    }

    public SAu() {
        super(A01, U6X.class);
    }

    @Override // p000X.U81
    public /* bridge */ /* synthetic */ U6S BlO(InterfaceC60146UAo interfaceC60146UAo) {
        SAp sAp = new SAp();
        sAp.A00 = interfaceC60146UAo;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return sAp;
    }
}
