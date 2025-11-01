package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.Arrays;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.9vp */
/* loaded from: classes5.dex */
public final class C208679vp {
    public final C273418w A00 = C273318u.A00(68078);

    public final List A00() {
        C0M4 c0m4 = this.A00.A00;
        if (AbstractC18130li.A0Q(C18O.A0k(AbstractC93744aC.A0L(((C136276a9) c0m4.get()).A00), 36876481829864179L))) {
            return C17700kr.A00;
        }
        String strA0k = C18O.A0k(AbstractC93744aC.A0L(((C136276a9) c0m4.get()).A00), 36876481829864179L);
        List listAsList = Arrays.asList(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
        C24750yX.A0C(listAsList);
        C264615g c264615g = new C264615g(listAsList, 2);
        C18890n1 c18890n1 = new C18890n1();
        c18890n1.A01 = strA0k;
        c18890n1.A00 = 0;
        c18890n1.A02 = c264615g;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return C09O.A03(C09O.A05(new C22404Al4(this, 3), C09O.A08(C21798AaZ.A00, C09O.A0A(new C24940yw(strA0k, 7), c18890n1))));
    }
}
