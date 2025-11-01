package p000X;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.facebook.inject.FbInjector;

/* loaded from: classes9.dex */
public final class NDX {
    public Context A00;
    public final ContentResolver A01;
    public final HTL A02;
    public final HTL A03;
    public final L77 A04;

    public NDX() {
        Context contextA00 = FbInjector.A00();
        this.A00 = contextA00;
        this.A01 = (ContentResolver) C28231Dh.A01(contextA00, 131205);
        this.A02 = AbstractC36435HSq.A0s(408);
        this.A03 = AbstractC36435HSq.A0s(409);
        this.A04 = (L77) C272118f.A01(65777);
    }

    public static Cursor A00(Uri uri, NDX ndx) {
        try {
            return C09J.A01(ndx.A01, uri, null, "contact_id", ME1.A01, null, -1089879450);
        } catch (Exception e) {
            C18960nH.A09(NDX.class, "Got Exception in getCursorByEndpoint, closing open cursor.", e, C18N.A1Z());
            return null;
        }
    }
}
