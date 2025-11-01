package p000X;

import android.content.res.Resources;
import com.facebook.messaging.montage.composer.art.view.ArtItemView;

/* renamed from: X.KWe */
/* loaded from: classes8.dex */
public final class RunnableC43056KWe implements Runnable {
    public static final String __redex_internal_original_name = "ArtItemView$onSizeChanged$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ ArtItemView A02;

    public RunnableC43056KWe(ArtItemView artItemView, int i, int i2) {
        this.A02 = artItemView;
        this.A01 = i;
        this.A00 = i2;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        C42348K4b c42348K4b = this.A02.A03;
        if (c42348K4b != null) {
            c42348K4b.A0M(this.A01, this.A00);
        }
    }
}
