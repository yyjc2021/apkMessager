package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* renamed from: X.Fzy, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34008Fzy {
    public Context A00;
    public C273418w A01;

    public static final void A00(C34008Fzy c34008Fzy, String str) {
        Intent intentA03 = AbstractC76803hP.A03();
        intentA03.setAction("android.intent.action.VIEW");
        try {
            Uri uriA04 = C0C4.A04(str);
            if (uriA04 != null) {
                intentA03.setData(uriA04);
                ((C06I) C273418w.A0D(c34008Fzy.A01)).A01().A0B(c34008Fzy.A00, intentA03);
            }
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
    }
}
