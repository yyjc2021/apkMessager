package p000X;

import com.facebook.acra.anr.processmonitor.detector.ProcessErrorMonitorANRDetector;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.util.AbstractMap;
import java.util.HashMap;

/* renamed from: X.TzW, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59897TzW extends HashMap {

    /* renamed from: $t */
    public final int f3458$t;

    public C59897TzW(int i) {
        int i2;
        int i3;
        Object objA0a;
        Object objValueOf;
        this.f3458$t = i;
        switch (i) {
            case 0:
                put(C0C5.A00(72), 2000);
                put(C0C5.A00(62), 2000);
                objA0a = C0C5.A00(98);
                objValueOf = Integer.valueOf(ProcessErrorMonitorANRDetector.START_DELAY_MS);
                break;
            case 1:
                objA0a = C0C5.A00(98);
                objValueOf = Long.valueOf(LocationComponentOptions.STALE_STATE_DELAY_MS);
                break;
            case 2:
                i2 = 1440;
                i3 = 1080;
                put(AbstractC56224RyX.A0a("Huawei", "HUAWEI GRA-CL00"), AbstractC58553TNs.A00(new C53992Qki(1440, 1080)));
                A00("HUAWEI GRA-CL10", this);
                A00("HUAWEI GRA-L09", this);
                A00("HUAWEI GRA-TL00", this);
                A00("HUAWEI GRA-UL00", this);
                A00("HUAWEI GRA-UL10", this);
                A00("HUAWEI MT7-CL00", this);
                A00("HUAWEI MT7-J1", this);
                A00("HUAWEI MT7-L09", this);
                A00("HUAWEI MT7-TL00", this);
                A00("HUAWEI MT7-TL10", this);
                objA0a = AbstractC56224RyX.A0a("Huawei", "HUAWEI MT7-UL00");
                objValueOf = AbstractC58553TNs.A00(new C53992Qki(i2, i3));
                break;
            default:
                objA0a = AbstractC56224RyX.A0a("Amazon", "SD4930UR");
                i2 = 2592;
                i3 = 1944;
                objValueOf = AbstractC58553TNs.A00(new C53992Qki(i2, i3));
                break;
        }
        put(objA0a, objValueOf);
    }

    public static void A00(String str, AbstractMap abstractMap) {
        abstractMap.put(new C58532TMb("Huawei", str), AbstractC58553TNs.A00(new C53992Qki(1440, 1080)));
    }
}
