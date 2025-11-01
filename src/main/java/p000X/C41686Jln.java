package p000X;

import android.view.View;
import com.facebook.messaging.media.editing.trimmer.DraweeStripView;
import com.facebook.messaging.media.editing.trimmer.VideoEditGalleryTrimmerFilmstripView;

/* renamed from: X.Jln */
/* loaded from: classes8.dex */
public final class C41686Jln {
    public int A00;
    public View A01;
    public View A02;
    public DraweeStripView A03;
    public VideoEditGalleryTrimmerFilmstripView A04;

    public static int A00(C41686Jln c41686Jln) {
        return c41686Jln.A02.getRight() - c41686Jln.A00;
    }

    public static int A01(C41686Jln c41686Jln) {
        return c41686Jln.A01.getLeft() + c41686Jln.A00;
    }

    public void A02(int i) {
        if (this.A02.getLeft() + i < 0 || this.A01.getRight() + i > this.A03.getWidth()) {
            return;
        }
        int iA00 = A00(this) + i;
        VideoEditGalleryTrimmerFilmstripView videoEditGalleryTrimmerFilmstripView = this.A04;
        if (videoEditGalleryTrimmerFilmstripView != null) {
            videoEditGalleryTrimmerFilmstripView.A0W(iA00);
        }
        int iA01 = A01(this) + i;
        VideoEditGalleryTrimmerFilmstripView videoEditGalleryTrimmerFilmstripView2 = this.A04;
        if (videoEditGalleryTrimmerFilmstripView2 != null) {
            videoEditGalleryTrimmerFilmstripView2.A0U(iA01);
        }
    }
}
