package p000X;

import android.content.res.Resources;

/* loaded from: classes8.dex */
public final class KTD implements Runnable {
    public static final String __redex_internal_original_name = "ContentSearchController$3";
    public final /* synthetic */ C42018Jtu A00;

    public KTD(C42018Jtu c42018Jtu) {
        this.A00 = c42018Jtu;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        C42018Jtu c42018Jtu = this.A00;
        c42018Jtu.A0Q = null;
        if (c42018Jtu.A0U) {
            C42018Jtu.A05(c42018Jtu, false, false);
        }
    }
}
