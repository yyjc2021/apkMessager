package p000X;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.facebook.messaging.photos.editing.ColorAdjustmentControlsLayout;

/* renamed from: X.HkV */
/* loaded from: classes8.dex */
public final class C37213HkV extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ ColorAdjustmentControlsLayout A00;

    public C37213HkV(ColorAdjustmentControlsLayout colorAdjustmentControlsLayout) {
        this.A00 = colorAdjustmentControlsLayout;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        JWC jwc = this.A00.A03;
        if (jwc != null) {
            jwc.A00(false);
        }
    }
}
