package p000X;

import android.net.Uri;
import android.util.LruCache;

/* renamed from: X.3JH */
/* loaded from: classes2.dex */
public final class C3JH {
    public final C273418w A00 = C273518x.A00(131140);
    public final C273418w A01 = C273518x.A00(16469);

    public final Uri A00() {
        LruCache lruCache = C0C4.A00;
        Uri.Builder builderBuildUpon = Uri.parse("http://portal.fb.com/mobile/redirect/").buildUpon();
        C273418w.A0D(this.A00);
        builderBuildUpon.appendQueryParameter("cid", "256002347743983");
        builderBuildUpon.appendQueryParameter("locale", ((C1D3) C273418w.A0D(this.A01)).A01());
        Uri uriBuild = builderBuildUpon.build();
        C24750yX.A0C(uriBuild);
        return uriBuild;
    }
}
