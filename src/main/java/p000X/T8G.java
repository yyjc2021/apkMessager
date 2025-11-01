package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class T8G {
    public static final Set A00;

    static {
        String[] strArr = {OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, "SPLIT", "SHUTTER", "ELLIPSE", "RECTANGLE"};
        U0G u0g = U0G.A03;
        List listAsList = Arrays.asList(strArr);
        C24750yX.A0C(listAsList);
        U05 u05 = new U05();
        u05.A03 = u0g;
        u05.A00 = u0g.A00;
        u05.A01 = u0g.A01;
        C59920Tzt c59920Tzt = u0g.A02;
        U02 u02 = new U02();
        u02.A03 = c59920Tzt;
        u02.A05 = new C57731SuC();
        u02.A04 = c59920Tzt.A01;
        u02.A01 = c59920Tzt.size();
        u05.A02 = u02;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        u05.addAll(listAsList);
        C59920Tzt c59920TztA04 = u05.A02.A04();
        U0G u0g2 = u05.A03;
        if (c59920TztA04 != u0g2.A02) {
            Object obj = u05.A00;
            Object obj2 = u05.A01;
            u0g2 = new U0G();
            u0g2.A00 = obj;
            u0g2.A01 = obj2;
            u0g2.A02 = c59920TztA04;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        u05.A03 = u0g2;
        A00 = u0g2;
    }
}
