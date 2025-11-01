package p000X;

import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.facebook.litho.LithoView;
import com.facebook.widget.RoundedCornersFrameLayout;

/* renamed from: X.KSe */
/* loaded from: classes8.dex */
public final class RunnableC42952KSe implements Runnable {
    public static final String __redex_internal_original_name = "InstantGamesCustomShareNTViewController$renderNTorBKView$1";
    public final /* synthetic */ C40965JZu A00;

    public RunnableC42952KSe(C40965JZu c40965JZu) {
        this.A00 = c40965JZu;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C40965JZu c40965JZu = this.A00;
        C273418w.A0G(c40965JZu.A07);
        C37342HoG c37342HoG = c40965JZu.A0C;
        C41880Jr0.A00(c37342HoG, null);
        RoundedCornersFrameLayout roundedCornersFrameLayout = c37342HoG.A03;
        ViewGroup.LayoutParams layoutParams = roundedCornersFrameLayout != null ? roundedCornersFrameLayout.getLayoutParams() : null;
        C24750yX.A0K(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.addRule(13);
        if (roundedCornersFrameLayout != null) {
            roundedCornersFrameLayout.setLayoutParams(layoutParams2);
        }
        LithoView lithoView = c37342HoG.A01;
        if (lithoView != null) {
            C41681s6 c41681s6 = lithoView.A0A;
            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A01.A2V();
            anonymousClass273A01.A0T();
            anonymousClass273A01.A0g(190.0f);
            C1287364s c1287364sA05 = C1287264r.A05(c41681s6);
            c1287364sA05.A01.A01 = AbstractC22352AkD.A01(c1287364sA05, 40.0f);
            anonymousClass273A01.A2O(c1287364sA05);
            lithoView.A10(anonymousClass273A01.A00);
        }
    }
}
