package p000X;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.facebook.maps.FbMapViewDelegate;

/* renamed from: X.Qxf, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class ViewOnTouchListenerC54173Qxf implements View.OnTouchListener {

    /* renamed from: $t */
    public final int f3146$t;
    public final Object A00;

    public ViewOnTouchListenerC54173Qxf(Object obj, int i) {
        this.f3146$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d6  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouch(View view, MotionEvent motionEvent) {
        TGW tgw;
        float y;
        switch (this.f3146$t) {
            case 0:
                C51664OxH c51664OxH = (C51664OxH) this.A00;
                View.OnTouchListener onTouchListener = c51664OxH.A02;
                if (onTouchListener != null && onTouchListener.onTouch(view, motionEvent)) {
                    return true;
                }
                GestureDetector gestureDetector = c51664OxH.A00;
                if (gestureDetector != null) {
                    boolean z = gestureDetector.onTouchEvent(motionEvent);
                    ScaleGestureDetector scaleGestureDetector = c51664OxH.A01;
                    if (scaleGestureDetector != null) {
                        boolean z2 = scaleGestureDetector.onTouchEvent(motionEvent);
                        if (c51664OxH.A07 && (z || z2)) {
                            return true;
                        }
                    }
                }
                return false;
            case 1:
                int action = motionEvent.getAction();
                if (action == 0) {
                    FbMapViewDelegate fbMapViewDelegate = (FbMapViewDelegate) this.A00;
                    fbMapViewDelegate.A03 = true;
                    fbMapViewDelegate.requestDisallowInterceptTouchEvent(true);
                    return false;
                }
                if (action != 1 && action != 3) {
                    return false;
                }
                ((FbMapViewDelegate) this.A00).A03 = false;
                return false;
            case 2:
                R2F r2f = ((C53916QiY) this.A00).A04;
                if (r2f == null || (tgw = r2f.A04) == null) {
                    return true;
                }
                tgw.A03(motionEvent, 0);
                return true;
            case 3:
                C24750yX.A0G(motionEvent, 1);
                P4f p4f = (P4f) this.A00;
                ScaleGestureDetector scaleGestureDetector2 = p4f.A07;
                if (scaleGestureDetector2 != null) {
                    scaleGestureDetector2.onTouchEvent(motionEvent);
                }
                int actionIndex = motionEvent.getActionIndex();
                int pointerId = motionEvent.getPointerId(actionIndex);
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked != 0) {
                    if (actionMasked != 1) {
                        if (actionMasked != 2) {
                            if (actionMasked != 3) {
                                return true;
                            }
                        } else {
                            if (pointerId != p4f.A05) {
                                return true;
                            }
                            float x = motionEvent.getX(actionIndex);
                            y = motionEvent.getY(actionIndex);
                            ImageView imageView = p4f.A0G;
                            C24750yX.A0F(imageView);
                            float translationX = imageView.getTranslationX() + (x - p4f.A02);
                            ImageView imageView2 = p4f.A0G;
                            C24750yX.A0F(imageView2);
                            float translationY = imageView2.getTranslationY() + (y - p4f.A03);
                            float f = p4f.A01;
                            float f2 = p4f.A04;
                            float f3 = f * f2;
                            float f4 = p4f.A00 * f2;
                            FrameLayout frameLayout = p4f.A0B;
                            C24750yX.A0F(frameLayout);
                            float width = frameLayout.getWidth();
                            FrameLayout frameLayout2 = p4f.A0B;
                            C24750yX.A0F(frameLayout2);
                            float height = frameLayout2.getHeight();
                            float f5 = (f3 - width) / 2.0f;
                            float fMax = Math.max(Math.min(translationX, f5), -f5);
                            ImageView imageView3 = p4f.A0G;
                            C24750yX.A0F(imageView3);
                            imageView3.setTranslationX(fMax);
                            if (f4 >= height) {
                                float f6 = (f4 - height) / 2.0f;
                                float fMax2 = Math.max(Math.min(translationY, f6), -f6);
                                ImageView imageView4 = p4f.A0G;
                                C24750yX.A0F(imageView4);
                                imageView4.setTranslationY(fMax2);
                            }
                            p4f.A02 = x;
                        }
                    }
                    p4f.A05 = -1;
                    return true;
                }
                p4f.A05 = pointerId;
                p4f.A02 = motionEvent.getX();
                y = motionEvent.getY();
                p4f.A03 = y;
                return true;
            default:
                return false;
        }
    }
}
