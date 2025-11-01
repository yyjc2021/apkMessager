package p000X;

import android.graphics.Bitmap;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.video.plugins.SeekBarPreviewThumbnailView;

/* loaded from: classes8.dex */
public final class KZV implements Runnable {
    public static final String __redex_internal_original_name = "ScrubberPreviewThumbnailController$updateCurrentShowingBitmapRefInBackgroundThread$1$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C2D2 A03;
    public final /* synthetic */ C42015Jtq A04;
    public final /* synthetic */ boolean A05;

    public KZV(FbUserSession fbUserSession, C2D2 c2d2, C42015Jtq c42015Jtq, int i, int i2, boolean z) {
        this.A04 = c42015Jtq;
        this.A03 = c2d2;
        this.A02 = fbUserSession;
        this.A01 = i;
        this.A00 = i2;
        this.A05 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SeekBarPreviewThumbnailView seekBarPreviewThumbnailView;
        C42015Jtq c42015Jtq = this.A04;
        if (c42015Jtq.A0I) {
            return;
        }
        C42015Jtq.A04(c42015Jtq);
        c42015Jtq.A0G = true;
        C2D2 c2d2 = this.A03;
        c42015Jtq.A05 = c2d2;
        int i = this.A01;
        int i2 = this.A00;
        boolean z = this.A05;
        if (c2d2.A0A() && (seekBarPreviewThumbnailView = c42015Jtq.A0C) != null) {
            Bitmap bitmapA0C = AbstractC22357AkI.A0C(c2d2);
            C24750yX.A0G(bitmapA0C, 0);
            seekBarPreviewThumbnailView.A0U(bitmapA0C, i, i2);
            seekBarPreviewThumbnailView.A02.setVisibility(AbstractC165627oS.A01(z ? 1 : 0));
        }
        if (c42015Jtq.A0I) {
            c42015Jtq.A07();
        }
    }
}
