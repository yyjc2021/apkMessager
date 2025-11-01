package p000X;

import android.widget.ImageView;
import android.widget.LinearLayout;

/* loaded from: classes10.dex */
public final class RNN implements Runnable {
    public static final String __redex_internal_original_name = "DefaultPhotoReviewFragment$adjustImageMaxHeight$1";
    public final /* synthetic */ P4f A00;

    public RNN(P4f p4f) {
        this.A00 = p4f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        P4f p4f = this.A00;
        ImageView imageView = p4f.A0D;
        C24750yX.A0F(imageView);
        LinearLayout linearLayout = p4f.A0J;
        C24750yX.A0F(linearLayout);
        imageView.setMaxHeight(linearLayout.getHeight() / 2);
    }
}
