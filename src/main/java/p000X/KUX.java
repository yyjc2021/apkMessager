package p000X;

import com.facebook.messaging.media.editing.trimmer.VideoEditGalleryTrimmerFilmstripView;

/* loaded from: classes8.dex */
public final class KUX implements Runnable {
    public static final String __redex_internal_original_name = "StripScrubberController$2";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C40292J8n A01;

    public KUX(C40292J8n c40292J8n, int i) {
        this.A01 = c40292J8n;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        C40292J8n c40292J8n = this.A01;
        if (c40292J8n.A09) {
            C41801Jno c41801Jno = c40292J8n.A02;
            int iAhp = C41801Jno.A00(c41801Jno).Ahp();
            C40914JXr c40914JXr = c40292J8n.A04;
            int iA01 = c40914JXr.A01(iAhp);
            C41686Jln c41686Jln = c40292J8n.A03;
            int iMax = Math.max(iA01, C41686Jln.A00(c41686Jln));
            VideoEditGalleryTrimmerFilmstripView videoEditGalleryTrimmerFilmstripView = c40292J8n.A05;
            if (videoEditGalleryTrimmerFilmstripView != null) {
                videoEditGalleryTrimmerFilmstripView.A0V(iMax);
            }
            if (!C41801Jno.A00(c41801Jno).BRs() && iAhp < c40914JXr.A00(C41686Jln.A01(c41686Jln))) {
                c40292J8n.A00.postDelayed(c40292J8n.A08, this.A00);
                return;
            }
            C40625JLt c40625JLt = c40292J8n.A06;
            if (c40625JLt != null) {
                C41919Jrk c41919Jrk = c40625JLt.A00;
                c41919Jrk.A0H.A00();
                C41801Jno.A00(c41919Jrk.A0F).DDD();
                if (c41919Jrk.A0Q && c41919Jrk.A0V) {
                    c41919Jrk.A05();
                }
            }
        }
    }
}
