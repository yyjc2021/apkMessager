package p000X;

import android.view.ScaleGestureDetector;
import android.widget.ImageView;

/* renamed from: X.Orw, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51376Orw extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public final /* synthetic */ P4f A00;

    public C51376Orw(P4f p4f) {
        this.A00 = p4f;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        C24750yX.A0G(scaleGestureDetector, 0);
        P4f p4f = this.A00;
        float scaleFactor = p4f.A04 * scaleGestureDetector.getScaleFactor();
        p4f.A04 = scaleFactor;
        p4f.A04 = Math.max(1.0f, Math.min(scaleFactor, 5.0f));
        ImageView imageView = p4f.A0G;
        C24750yX.A0F(imageView);
        imageView.setScaleX(p4f.A04);
        ImageView imageView2 = p4f.A0G;
        C24750yX.A0F(imageView2);
        imageView2.setScaleY(p4f.A04);
        return true;
    }
}
