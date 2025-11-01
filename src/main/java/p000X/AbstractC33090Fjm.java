package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.facebook.messaging.gdpr.MessagingConsentsActivity;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;

/* renamed from: X.Fjm, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33090Fjm {
    public static final void A00(Context context, String str) {
        Intent intentA0E = C18N.A0E(context, MessagingConsentsActivity.class);
        if (str != null && str.length() != 0) {
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(str);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            String queryParameter = uriA04 != null ? uriA04.getQueryParameter(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY) : null;
            String queryParameter2 = uriA04 != null ? uriA04.getQueryParameter("extra_data") : null;
            if (queryParameter != null) {
                intentA0E.putExtra(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, queryParameter);
            }
            if (queryParameter2 != null) {
                intentA0E.putExtra("extra_data", queryParameter2);
            }
        }
        intentA0E.addFlags(268435456);
        AbstractC10200Or.A09(context, intentA0E);
    }
}
