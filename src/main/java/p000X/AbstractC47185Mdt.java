package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* renamed from: X.Mdt */
/* loaded from: classes9.dex */
public abstract class AbstractC47185Mdt {
    public static final void A00(Context context, String str) {
        C24750yX.A0I(context, str);
        if (AbstractC18130li.A0Q(str)) {
            return;
        }
        try {
            Uri uriA04 = C0C4.A04(str);
            if (uriA04 != null) {
                Intent intentA03 = AbstractC76803hP.A03();
                intentA03.setAction("android.intent.action.VIEW").setData(uriA04);
                AbstractC22354AkF.A10(context, intentA03, AbstractC22359AkK.A0q());
            }
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
    }
}
