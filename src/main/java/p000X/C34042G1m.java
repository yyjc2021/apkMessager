package p000X;

import android.net.Uri;
import com.facebook.inject.FbInjector;
import redex.C$StoreFenceHelper;

/* renamed from: X.G1m */
/* loaded from: classes7.dex */
public final class C34042G1m {
    public final Uri A00;
    public final FSB A01;
    public final String A02;

    public C34042G1m() {
        String strA0k = AbstractC10760Rg.A0k(FbInjector.A00().getPackageName(), ".", "experiments");
        this.A02 = strA0k;
        Uri uriA04 = C0C4.A04(AbstractC10760Rg.A0Z("content://", strA0k));
        this.A00 = uriA04;
        FSB fsb = new FSB();
        fsb.A00 = Uri.withAppendedPath(uriA04, "metainfo");
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = fsb;
    }
}
