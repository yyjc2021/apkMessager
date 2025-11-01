package p000X;

import android.os.Handler;
import android.view.View;
import com.facebook.messaging.media.editing.trimmer.VideoEditGalleryTrimmerFilmstripView;

/* renamed from: X.J8n */
/* loaded from: classes8.dex */
public final class C40292J8n {
    public Handler A00;
    public View A01;
    public C41801Jno A02;
    public C41686Jln A03;
    public C40914JXr A04;
    public VideoEditGalleryTrimmerFilmstripView A05;
    public C40625JLt A06;
    public Runnable A07;
    public Runnable A08;
    public boolean A09;

    public void A00() {
        this.A09 = false;
        this.A00.removeCallbacks(this.A08);
        View view = this.A01;
        if (view != null) {
            view.setVisibility(4);
        }
    }

    public void A01(int i) {
        if (this.A05 == null || this.A01 == null) {
            return;
        }
        A00();
        this.A01.setVisibility(0);
        C40625JLt c40625JLt = this.A06;
        if (c40625JLt != null) {
            int iA00 = this.A04.A00(i);
            C41801Jno c41801Jno = c40625JLt.A00.A0F;
            C41801Jno.A00(c41801Jno).DDD();
            C41801Jno.A00(c41801Jno).Bcv(iA00);
            C41801Jno.A01(c41801Jno, iA00);
        }
        VideoEditGalleryTrimmerFilmstripView videoEditGalleryTrimmerFilmstripView = this.A05;
        if (videoEditGalleryTrimmerFilmstripView != null) {
            videoEditGalleryTrimmerFilmstripView.A0V(i);
        }
    }
}
