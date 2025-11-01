package p000X;

import android.content.Context;
import android.net.Uri;

/* renamed from: X.G6j */
/* loaded from: classes7.dex */
public final class C34115G6j {
    public void A00(Context context, String str) {
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(str);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        if (uriA04 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String queryParameter = uriA04.getQueryParameter("invoice_id");
        if (C24750yX.areEqual(uriA04.getScheme(), "fb-pma") && queryParameter != null && queryParameter.length() != 0) {
            try {
                uriA04 = C0C4.A04(AbstractC10760Rg.A0Z("fb-messenger://messaging_commerce/order_details/?order_id=", queryParameter));
                if (uriA04 != null) {
                }
            } catch (SecurityException | UnsupportedOperationException unused2) {
            }
            throw AnonymousClass001.A0P("Required value was null.");
        }
        new C15450fI(new C16070gR("com.facebook.orca.notify.SECURE_VIEW")).Bd4(context, uriA04);
    }
}
