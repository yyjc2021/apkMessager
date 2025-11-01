package p000X;

import android.content.Context;

/* loaded from: classes8.dex */
public final class JW5 {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C37787HxT A01;

    public JW5(Context context, C37787HxT c37787HxT) {
        this.A01 = c37787HxT;
        this.A00 = context;
    }

    public void A00() {
        C37787HxT c37787HxT = this.A01;
        c37787HxT.A1X(this.A00);
        C1922094d c1922094d = (C1922094d) C272118f.A01(67355);
        String str = c37787HxT.A03.A01;
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c1922094d.A00), "ads_thread_context_fetch_failed");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("pigeon_reserved_keyword_module", "ads_thread_context");
            c62112rgA0A.A6X("ad_id", Long.valueOf((str == null || str.length() == 0) ? -1L : Long.parseLong(str)));
            c62112rgA0A.A7f("errorDescription", null);
            c62112rgA0A.Beo();
        }
    }
}
