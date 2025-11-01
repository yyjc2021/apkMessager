package p000X;

import com.facebook.messaging.media.editing.trimmer.DraweeStripView;
import com.facebook.messaging.media.editing.trimmer.VideoEditGalleryTrimmerFilmstripView;

/* renamed from: X.KRb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC42923KRb implements Runnable {
    public static final String __redex_internal_original_name = "StripSlidingController$1$1";
    public final /* synthetic */ C43294KcO A00;

    public RunnableC42923KRb(C43294KcO c43294KcO) {
        this.A00 = c43294KcO;
    }

    @Override // java.lang.Runnable
    public void run() {
        C41686Jln c41686Jln;
        C43294KcO c43294KcO = this.A00;
        J6G j6g = c43294KcO.A00;
        if (j6g.A07) {
            J3E j3e = j6g.A03;
            C40914JXr c40914JXr = j6g.A02;
            C41686Jln c41686Jln2 = j6g.A01;
            int iA00 = c40914JXr.A00(C41686Jln.A01(c41686Jln2)) - c40914JXr.A00(C41686Jln.A00(c41686Jln2));
            int i = j3e.A01;
            if (i <= 0 || iA00 >= i) {
                int i2 = j3e.A00;
                if (i2 <= 0 || iA00 <= i2) {
                    Integer num = c43294KcO.A02;
                    Integer num2 = c43294KcO.A01;
                    int i3 = 10;
                    Integer num3 = C0RG.A00;
                    DraweeStripView draweeStripView = j6g.A00;
                    if (num == num3) {
                        int scrollX = draweeStripView.getScrollX();
                        if (scrollX <= 0) {
                            return;
                        }
                        draweeStripView.setScrollX(AbstractC36435HSq.A0F(scrollX, 10, 0));
                        c41686Jln = j6g.A01;
                    } else {
                        int scrollX2 = draweeStripView.getScrollX();
                        int width = draweeStripView.getWidth() + scrollX2;
                        int i4 = draweeStripView.A08.A03;
                        if (width >= i4) {
                            return;
                        }
                        draweeStripView.setScrollX(Math.min(scrollX2 + 10, i4 - draweeStripView.getWidth()));
                        c41686Jln = j6g.A01;
                        i3 = -10;
                    }
                    if (num2 == num3) {
                        int iA01 = C41686Jln.A01(c41686Jln) + i3;
                        VideoEditGalleryTrimmerFilmstripView videoEditGalleryTrimmerFilmstripView = c41686Jln.A04;
                        if (videoEditGalleryTrimmerFilmstripView != null) {
                            videoEditGalleryTrimmerFilmstripView.A0U(iA01);
                        }
                    } else {
                        int iA002 = C41686Jln.A00(c41686Jln) + i3;
                        VideoEditGalleryTrimmerFilmstripView videoEditGalleryTrimmerFilmstripView2 = c41686Jln.A04;
                        if (videoEditGalleryTrimmerFilmstripView2 != null) {
                            videoEditGalleryTrimmerFilmstripView2.A0W(iA002);
                        }
                    }
                    C41919Jrk c41919Jrk = j6g.A04.A00;
                    c41919Jrk.A0H.A00();
                    C41686Jln c41686Jln3 = c41919Jrk.A0G;
                    if (num2 != num3) {
                        c41919Jrk.A07(C41686Jln.A01(c41686Jln3));
                        return;
                    }
                    int iA003 = C41686Jln.A00(c41686Jln3);
                    C41919Jrk.A02(c41919Jrk, iA003);
                    c41919Jrk.A0F.A05(c41919Jrk.A0J.A00(iA003), true);
                }
            }
        }
    }
}
