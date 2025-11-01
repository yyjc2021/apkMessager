package p000X;

import com.facebook.quicklog.MarkerEditor;
import com.facebook.quicklog.QuickPerformanceLogger;

/* renamed from: X.NLq */
/* loaded from: classes9.dex */
public abstract class AbstractC48704NLq {
    public int A00;
    public C118925iq A01;
    public boolean A02;

    public static MarkerEditor A00(AbstractC48704NLq abstractC48704NLq) {
        MarkerEditor markerEditorWithMarker = abstractC48704NLq.A03().withMarker(abstractC48704NLq.A00);
        C24750yX.A0F(markerEditorWithMarker);
        return markerEditorWithMarker;
    }

    public static void A01(AbstractC48704NLq abstractC48704NLq, C118925iq c118925iq, String str) {
        abstractC48704NLq.A03().markerPoint(abstractC48704NLq.A00, C118925iq.A00(c118925iq, str, false, false));
    }

    public static void A02(AbstractC48704NLq abstractC48704NLq, C118925iq c118925iq, String str, boolean z, boolean z2) {
        abstractC48704NLq.A03().markerPoint(abstractC48704NLq.A00, C118925iq.A00(c118925iq, str, z, z2));
    }

    public QuickPerformanceLogger A03() {
        return C273418w.A0C(((C46418Lzn) this).A00);
    }

    public final void A04() {
        A01(this, this.A01, "interstitial_chain_launcher_end");
    }

    public final void A05(String str) {
        if (this.A02) {
            A03().markerPoint(this.A00, "QpLoginInterstitialQpl_clear_points_counter");
            this.A01.A01();
            QuickPerformanceLogger quickPerformanceLoggerA03 = A03();
            int i = this.A00;
            quickPerformanceLoggerA03.markerPoint(i, str);
            A03().markerEnd(i, (short) 3);
            this.A02 = false;
        }
    }
}
