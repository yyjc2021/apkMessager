package p000X;

import android.content.Context;
import android.content.Intent;

/* renamed from: X.Mbt */
/* loaded from: classes9.dex */
public abstract class AbstractC47075Mbt {
    public static final void A00(Context context, String str, String str2, String str3, String str4) {
        boolean zA0V = C24750yX.A0V(context, str);
        C24750yX.A0G(str3, 3);
        Intent intentA0D = AbstractC93734aB.A0D(AbstractC93734aB.A0F(str));
        intentA0D.putExtra("iab_click_source", AbstractC27654CzP.A01(C0RG.A0n));
        AbstractC93754aD.A13(context);
        if (C18N.A1X(AbstractC93744aC.A0L(AbstractC47559MkP.A01), 36320962170799118L)) {
            intentA0D.putExtra("BrowserLiteIntent.PERFORMANCE_LOGGER_SKIP_LOGGING", zA0V);
        }
        intentA0D.putExtra("BrowserLiteIntent.IABLoggingExtras.IAB_SESSION_ID", str3);
        if (str2 != null && !AbstractC18130li.A0Q(str2)) {
            intentA0D.putExtra("BrowserLiteIntent.EXTRA_TAB_ID", str2);
        }
        intentA0D.setFlags(67108864);
        if (!AbstractC18130li.A0Q(str4)) {
            intentA0D.putExtra("tracking_codes", str4);
        }
        ((C06I) C272118f.A01(3)).A05().A0B(context, intentA0D);
    }
}
