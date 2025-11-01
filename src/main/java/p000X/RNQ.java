package p000X;

import android.graphics.Bitmap;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* loaded from: classes10.dex */
public final class RNQ implements Runnable {
    public static final String __redex_internal_original_name = "DefaultPhotoReviewFragment$loadImages$2$2";
    public final /* synthetic */ P4f A00;

    public RNQ(P4f p4f) {
        this.A00 = p4f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        P4f p4f = this.A00;
        Bitmap bitmap = p4f.A06;
        if (bitmap != null) {
            FrameLayout frameLayout = p4f.A0B;
            C24750yX.A0F(frameLayout);
            float width = frameLayout.getWidth();
            p4f.A01 = width;
            p4f.A00 = (width / bitmap.getWidth()) * bitmap.getHeight();
            ImageView imageView = p4f.A0G;
            C24750yX.A0F(imageView);
            imageView.setImageBitmap(bitmap);
        }
    }
}
