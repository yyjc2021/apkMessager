package p000X;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.facebook.messaging.montage.composer.capturebutton.CaptureButton;

/* renamed from: X.HkW, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37214HkW extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ CaptureButton A00;

    public C37214HkW(CaptureButton captureButton) {
        this.A00 = captureButton;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        CaptureButton captureButton = this.A00;
        captureButton.A0C = true;
        CaptureButton.A03(captureButton, true);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        CaptureButton captureButton = this.A00;
        float f = CaptureButton.A0b;
        captureButton.A0C = false;
        captureButton.A07();
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        CaptureButton captureButton = this.A00;
        float f = CaptureButton.A0b;
        captureButton.A0C = false;
        return captureButton.A08();
    }
}
