package p000X;

import android.text.TextUtils;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.ArrayList;
import java.util.Random;

/* renamed from: X.NFd, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48661NFd {
    public final C0M4 A00 = C271818c.A00(132774);

    private String A00(String str, String str2, double d, double d2) {
        if (d > 1.0d) {
            d = 1.0d;
        }
        String str3 = null;
        if (d2 < d && new Random().nextDouble() >= d2 / d) {
            str3 = "100x:overflow_hold_off";
        }
        ArrayList arrayListA15 = ECG.A15(str);
        arrayListA15.add(str2);
        StringBuilder sbA0o = AnonymousClass001.A0o("%s:%s");
        if (!TextUtils.isEmpty(str3)) {
            sbA0o.append(":%s");
            arrayListA15.add(str3);
        }
        return StringFormatUtil.formatStrLocaleSafe(sbA0o.toString(), arrayListA15.toArray(new String[arrayListA15.size()]));
    }

    public String A01(String str, String str2) {
        double dAkV;
        double dAkV2;
        C0M4 c0m4 = this.A00;
        C48642NDx c48642NDx = (C48642NDx) c0m4.get();
        if (c48642NDx.A06) {
            dAkV = c48642NDx.A02;
        } else {
            dAkV = ((MobileConfigUnsafeContext) c48642NDx.A08).AkV(C1DO.A09, 37154739876397105L);
            c48642NDx.A02 = dAkV;
            c48642NDx.A06 = true;
        }
        C48642NDx c48642NDx2 = (C48642NDx) c0m4.get();
        if (c48642NDx2.A04) {
            dAkV2 = c48642NDx2.A00;
        } else {
            dAkV2 = ((MobileConfigUnsafeContext) c48642NDx2.A08).AkV(C1DO.A09, 37154739879215157L);
            c48642NDx2.A00 = dAkV2;
            c48642NDx2.A04 = true;
        }
        return A00(str, str2, dAkV, dAkV2);
    }

    public String A02(String str, String str2) {
        double dAkV;
        double dAkV2;
        C0M4 c0m4 = this.A00;
        C48642NDx c48642NDx = (C48642NDx) c0m4.get();
        if (c48642NDx.A07) {
            dAkV = c48642NDx.A03;
        } else {
            dAkV = ((MobileConfigUnsafeContext) c48642NDx.A08).AkV(C1DO.A09, 37154739876462642L);
            c48642NDx.A03 = dAkV;
            c48642NDx.A07 = true;
        }
        C48642NDx c48642NDx2 = (C48642NDx) c0m4.get();
        if (c48642NDx2.A05) {
            dAkV2 = c48642NDx2.A01;
        } else {
            dAkV2 = ((MobileConfigUnsafeContext) c48642NDx2.A08).AkV(C1DO.A09, 37154739879149620L);
            c48642NDx2.A01 = dAkV2;
            c48642NDx2.A05 = true;
        }
        return A00(str, str2, dAkV, dAkV2);
    }
}
