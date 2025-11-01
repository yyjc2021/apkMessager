package p000X;

import com.facebook.location.platform.api.Location;

/* loaded from: classes11.dex */
public final class SAr extends AbstractC58358TBk {
    public static final Object A00;
    public static final Object[] A01;
    public static final String[] A02;

    static {
        String[] strArr = {"user_id", "user_name", "groupish_id", Location.LATITUDE, "longitude", "full_address", "time_millis", "expiration_time_millis", "message_id"};
        A02 = strArr;
        A01 = new Object[]{"live_location_sharers.inserters.Full", "live_location_sharers", strArr, 5, AbstractC57786Sv8.A00, new int[0], null, 0, null, 0};
        A00 = U6X.class;
    }

    public SAr() {
        super(A01, U6X.class);
    }
}
