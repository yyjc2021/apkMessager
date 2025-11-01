package p000X;

import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.expandablecomponent.ExpandableBottomSheetContainer;
import com.facebook.messaging.nativepagereply.savedreplies.keyboard.p057ui.SwipeableSavedRepliesTrayKeyboardView;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;

/* loaded from: classes8.dex */
public final class K0Z implements View.OnTouchListener {
    public final FbUserSession A00;
    public final /* synthetic */ AbstractC39182Ii6 A01;

    public K0Z(FbUserSession fbUserSession, AbstractC39182Ii6 abstractC39182Ii6) {
        C24750yX.A0G(fbUserSession, 2);
        this.A01 = abstractC39182Ii6;
        this.A00 = fbUserSession;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
    
        if (r1 != 4) goto L17;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        C24750yX.A0G(motionEvent, 1);
        AbstractC39182Ii6 abstractC39182Ii6 = this.A01;
        if (abstractC39182Ii6.A04 != null) {
            int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
            int rawY = (int) motionEvent.getRawY();
            ExpandableBottomSheetContainer expandableBottomSheetContainer = abstractC39182Ii6.A04;
            if (expandableBottomSheetContainer == null || (layoutParams = expandableBottomSheetContainer.getLayoutParams()) == null) {
                throw AnonymousClass001.A0O();
            }
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                abstractC39182Ii6.A00 = rawY;
                VelocityTracker velocityTracker = abstractC39182Ii6.A01;
                if (velocityTracker == null) {
                    abstractC39182Ii6.A01 = VelocityTracker.obtain();
                } else {
                    velocityTracker.clear();
                }
                VelocityTracker velocityTracker2 = abstractC39182Ii6.A01;
                if (velocityTracker2 != null) {
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    AbstractC36438HSt.A18(motionEvent, motionEventObtain);
                    velocityTracker2.addMovement(motionEventObtain);
                }
                boolean zA0g = abstractC39182Ii6.A0g();
                AbstractC39182Ii6.A04(abstractC39182Ii6.A04, abstractC39182Ii6);
                abstractC39182Ii6.A00 = rawY;
                abstractC39182Ii6.A0e(zA0g);
                return true;
            }
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    VelocityTracker velocityTracker3 = abstractC39182Ii6.A01;
                    if (velocityTracker3 != null) {
                        MotionEvent motionEventObtain2 = MotionEvent.obtain(motionEvent);
                        AbstractC36438HSt.A18(motionEvent, motionEventObtain2);
                        velocityTracker3.addMovement(motionEventObtain2);
                    }
                    int i = abstractC39182Ii6.A00;
                    int iAbs = (int) Math.abs(rawY - i);
                    int i2 = layoutParams.height;
                    int iMax = (int) (rawY > i ? Math.max(i2 - iAbs, abstractC39182Ii6.A0V()) : Math.min(i2 + iAbs, AbstractC39182Ii6.A02(abstractC39182Ii6)));
                    abstractC39182Ii6.A00 = rawY;
                    if (i2 != iMax) {
                        layoutParams.height = iMax;
                        ExpandableBottomSheetContainer expandableBottomSheetContainer2 = abstractC39182Ii6.A04;
                        if (expandableBottomSheetContainer2 != null) {
                            expandableBottomSheetContainer2.requestLayout();
                        }
                        float fA0V = (iMax - abstractC39182Ii6.A0V()) / (AbstractC39182Ii6.A02(abstractC39182Ii6) - abstractC39182Ii6.A0V());
                        if (!(abstractC39182Ii6 instanceof SwipeableSavedRepliesTrayKeyboardView)) {
                            AbstractC39182Ii6.A07(abstractC39182Ii6, fA0V);
                            return true;
                        }
                        SwipeableSavedRepliesTrayKeyboardView swipeableSavedRepliesTrayKeyboardView = (SwipeableSavedRepliesTrayKeyboardView) abstractC39182Ii6;
                        AbstractC39182Ii6.A07(swipeableSavedRepliesTrayKeyboardView, fA0V);
                        J3O j3o = swipeableSavedRepliesTrayKeyboardView.A02.A0A.A0B;
                        if (j3o != null) {
                            int i3 = (int) ((1.0f - fA0V) * j3o.A00);
                            View view2 = j3o.A01;
                            if (view2.getLayoutParams() != null && (layoutParams2 = view2.getLayoutParams()) != null) {
                                layoutParams2.height = i3;
                                view2.setLayoutParams(layoutParams2);
                                view2.requestLayout();
                            }
                        }
                    }
                    return true;
                }
                if (actionMasked != 3) {
                }
            }
            VelocityTracker velocityTracker4 = abstractC39182Ii6.A01;
            if (velocityTracker4 != null) {
                MotionEvent motionEventObtain3 = MotionEvent.obtain(motionEvent);
                AbstractC36438HSt.A18(motionEvent, motionEventObtain3);
                velocityTracker4.addMovement(motionEventObtain3);
                VelocityTracker velocityTracker5 = abstractC39182Ii6.A01;
                if (velocityTracker5 != null) {
                    velocityTracker5.computeCurrentVelocity(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                }
                float yVelocity = abstractC39182Ii6.A01.getYVelocity(pointerId);
                VelocityTracker velocityTracker6 = abstractC39182Ii6.A01;
                if (velocityTracker6 != null) {
                    velocityTracker6.recycle();
                }
                abstractC39182Ii6.A01 = null;
                if (Math.abs(yVelocity) > 100.0d) {
                    abstractC39182Ii6.A0b(null, yVelocity > 0.0f);
                    return true;
                }
            }
            abstractC39182Ii6.A0b(null, layoutParams.height < (abstractC39182Ii6.A0V() + AbstractC39182Ii6.A02(abstractC39182Ii6)) / 2);
            return true;
        }
        return false;
    }
}
