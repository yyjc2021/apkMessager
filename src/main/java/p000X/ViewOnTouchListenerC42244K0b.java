package p000X;

import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.viewer.swipeablemediapicker.MontageViewerSwipeableMediaPickerContainerView;
import com.facebook.messaging.montage.viewer.swipeablemediapicker.MontageViewerSwipeableMediaPickerView;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;

/* renamed from: X.K0b, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewOnTouchListenerC42244K0b implements View.OnTouchListener {
    public final FbUserSession A00;
    public final /* synthetic */ MontageViewerSwipeableMediaPickerView A01;

    public ViewOnTouchListenerC42244K0b(FbUserSession fbUserSession, MontageViewerSwipeableMediaPickerView montageViewerSwipeableMediaPickerView) {
        C24750yX.A0G(fbUserSession, 2);
        this.A01 = montageViewerSwipeableMediaPickerView;
        this.A00 = fbUserSession;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0065  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouch(View view, MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 1);
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        int rawY = (int) motionEvent.getRawY();
        MontageViewerSwipeableMediaPickerView montageViewerSwipeableMediaPickerView = this.A01;
        MontageViewerSwipeableMediaPickerContainerView montageViewerSwipeableMediaPickerContainerView = montageViewerSwipeableMediaPickerView.A04;
        ViewGroup.LayoutParams layoutParams = montageViewerSwipeableMediaPickerContainerView.getLayoutParams();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            boolean z = false;
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    MontageViewerSwipeableMediaPickerView.A03(motionEvent, montageViewerSwipeableMediaPickerView);
                    int i = montageViewerSwipeableMediaPickerView.A00;
                    int iA0D = AbstractC36435HSq.A0D(rawY, i);
                    int i2 = layoutParams.height;
                    int iMax = rawY > i ? Math.max(i2 - iA0D, MontageViewerSwipeableMediaPickerView.A00(montageViewerSwipeableMediaPickerView)) : Math.min(iA0D + i2, MontageViewerSwipeableMediaPickerView.A01(montageViewerSwipeableMediaPickerView));
                    if (i2 != iMax) {
                        if (iMax > MontageViewerSwipeableMediaPickerView.A00(montageViewerSwipeableMediaPickerView)) {
                            MontageViewerSwipeableMediaPickerView.A04(montageViewerSwipeableMediaPickerContainerView, montageViewerSwipeableMediaPickerView);
                        } else {
                            montageViewerSwipeableMediaPickerView.A0U(montageViewerSwipeableMediaPickerContainerView, new FrameLayout.LayoutParams(montageViewerSwipeableMediaPickerContainerView.getWidth(), montageViewerSwipeableMediaPickerContainerView.getHeight(), 80));
                            L6B l6b = montageViewerSwipeableMediaPickerView.A02;
                            if (l6b != null) {
                                l6b.CG0();
                            }
                        }
                        layoutParams.height = iMax;
                        montageViewerSwipeableMediaPickerContainerView.requestLayout();
                        montageViewerSwipeableMediaPickerView.A00 = rawY;
                        montageViewerSwipeableMediaPickerContainerView.A0U((iMax - MontageViewerSwipeableMediaPickerView.A00(montageViewerSwipeableMediaPickerView)) / (MontageViewerSwipeableMediaPickerView.A01(montageViewerSwipeableMediaPickerView) - MontageViewerSwipeableMediaPickerView.A00(montageViewerSwipeableMediaPickerView)));
                    }
                } else if (actionMasked != 3 && actionMasked != 4) {
                    return false;
                }
            }
            if (montageViewerSwipeableMediaPickerView.A01 != null) {
                MontageViewerSwipeableMediaPickerView.A03(motionEvent, montageViewerSwipeableMediaPickerView);
                VelocityTracker velocityTracker = montageViewerSwipeableMediaPickerView.A01;
                C24750yX.A0F(velocityTracker);
                velocityTracker.computeCurrentVelocity(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                VelocityTracker velocityTracker2 = montageViewerSwipeableMediaPickerView.A01;
                C24750yX.A0F(velocityTracker2);
                float yVelocity = velocityTracker2.getYVelocity(pointerId);
                VelocityTracker velocityTracker3 = montageViewerSwipeableMediaPickerView.A01;
                C24750yX.A0F(velocityTracker3);
                velocityTracker3.recycle();
                montageViewerSwipeableMediaPickerView.A01 = null;
                if (Math.abs(yVelocity) > 100.0f) {
                    if (yVelocity > 0.0f) {
                        z = true;
                    }
                } else if (layoutParams.height < (MontageViewerSwipeableMediaPickerView.A00(montageViewerSwipeableMediaPickerView) + MontageViewerSwipeableMediaPickerView.A01(montageViewerSwipeableMediaPickerView)) / 2) {
                }
            }
            montageViewerSwipeableMediaPickerView.A0W(z);
            return true;
        }
        montageViewerSwipeableMediaPickerView.A00 = rawY;
        VelocityTracker velocityTracker4 = montageViewerSwipeableMediaPickerView.A01;
        if (velocityTracker4 == null) {
            montageViewerSwipeableMediaPickerView.A01 = VelocityTracker.obtain();
        } else {
            velocityTracker4.clear();
        }
        MontageViewerSwipeableMediaPickerView.A03(motionEvent, montageViewerSwipeableMediaPickerView);
        L6B l6b2 = montageViewerSwipeableMediaPickerView.A02;
        if (l6b2 != null) {
            l6b2.Cah();
            return true;
        }
        return true;
    }
}
