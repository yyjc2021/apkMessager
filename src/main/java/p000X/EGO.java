package p000X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.google.common.base.Preconditions;

/* loaded from: classes7.dex */
public final class EGO {
    public static final C865641e A0I = C865641e.A01();
    public float A00;
    public float A01;
    public float A02;
    public float A03 = 2.0f;
    public C4Ib A04;
    public HQP A05;
    public Float A06;
    public Integer A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public C113465Tw A0B;
    public final VelocityTracker A0C;
    public final View A0D;
    public final View A0E;
    public final C113475Ty A0F;
    public final float A0G;
    public final int A0H;

    public EGO(View view, View view2, Integer num) {
        if (view != null) {
            this.A0E = view;
            if (view2 != null) {
                this.A0D = view2;
                this.A07 = num;
                Context context = view.getContext();
                C113465Tw c113465Tw = (C113465Tw) AbstractC272018e.A05(49282);
                this.A0B = c113465Tw;
                if (c113465Tw != null) {
                    C113475Ty c113475Ty = new C113475Ty(c113465Tw);
                    c113475Ty.A09(A0I);
                    c113475Ty.A05 = true;
                    c113475Ty.A0A(new EH9(this));
                    this.A0F = c113475Ty;
                    this.A0C = VelocityTracker.obtain();
                    this.A0G = context.getResources().getDimensionPixelSize(2132344938);
                    this.A0H = ViewConfiguration.get(context).getScaledTouchSlop();
                    return;
                }
                Preconditions.checkNotNull(c113465Tw);
            } else {
                Preconditions.checkNotNull(view2);
            }
        } else {
            Preconditions.checkNotNull(view);
        }
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:174:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(MotionEvent motionEvent, EGO ego) {
        VelocityTracker velocityTracker;
        Integer num;
        Integer num2;
        C4Ib c4Ib;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                if (ego.A09) {
                    return;
                }
                ego.A09 = false;
                ego.A02 = Float.NaN;
                ego.A01 = Float.NaN;
                velocityTracker = ego.A0C;
                velocityTracker.computeCurrentVelocity(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                float yVelocity = velocityTracker.getYVelocity();
                num = ego.A07;
                num2 = C0RG.A00;
                if (num == num2) {
                    yVelocity = -yVelocity;
                }
                View view = ego.A0E;
                int iAbs = Math.abs((int) view.getTranslationY());
                int height = view.getHeight() / 5;
                Float f = ego.A06;
                if ((f == null || yVelocity < f.floatValue()) && (iAbs < height || yVelocity < ego.A0G)) {
                    if (Math.abs((int) view.getTranslationY()) == 0) {
                        HQP hqp = ego.A05;
                        if (hqp != null) {
                            hqp.BtA();
                            return;
                        }
                        return;
                    }
                    if (num == num2) {
                        yVelocity = -yVelocity;
                    }
                    C113475Ty c113475Ty = ego.A0F;
                    c113475Ty.A06(view.getTranslationY());
                    c113475Ty.A08(yVelocity);
                    c113475Ty.A07(0.0d);
                    return;
                }
            } else if (action != 2) {
                if (action != 3) {
                    return;
                }
                if (ego.A09) {
                }
            } else {
                if (!Float.isNaN(ego.A02) && !Float.isNaN(ego.A01)) {
                    velocityTracker = ego.A0C;
                    velocityTracker.addMovement(motionEvent);
                    int rawY = (int) (motionEvent.getRawY() - ego.A02);
                    int rawX = (int) (motionEvent.getRawX() - ego.A01);
                    num = ego.A07;
                    num2 = C0RG.A00;
                    if (num == num2) {
                        rawY = -rawY;
                    }
                    if (!ego.A09) {
                        if (rawY < ego.A0H) {
                            return;
                        }
                        boolean zA1W = AbstractC165627oS.A1W(Math.abs(rawX), Math.abs(rawY));
                        if ((ego.A08 && zA1W) || ((c4Ib = ego.A04) != null && !c4Ib.ADi(motionEvent))) {
                            ego.A0A = true;
                            return;
                        }
                        ego.A09 = true;
                    }
                    int iMax = (int) (Math.max(0, rawY) / ego.A03);
                    View view2 = ego.A0E;
                    if (iMax >= view2.getHeight() / 3) {
                        float y = motionEvent.getY() + ego.A0D.getTop();
                        if (num != C0RG.A01 ? y < 0.0f : y > view2.getHeight()) {
                            ego.A09 = false;
                            ego.A02 = Float.NaN;
                            ego.A01 = Float.NaN;
                        }
                    }
                    int iAbs2 = Math.abs((int) view2.getTranslationY());
                    if (iMax > 0 && iAbs2 == 0) {
                        HQP hqp2 = ego.A05;
                        if (hqp2 != null) {
                            hqp2.CVt();
                        }
                        view2.dispatchTouchEvent(motionEvent);
                        motionEvent.setAction(3);
                        view2.dispatchTouchEvent(motionEvent);
                    }
                    if (num == num2) {
                        iMax = -iMax;
                    }
                    C113475Ty c113475Ty2 = ego.A0F;
                    c113475Ty2.A06(iMax);
                    c113475Ty2.A02();
                }
                if (!Float.isNaN(ego.A02)) {
                    return;
                }
            }
            ego.A0A = true;
            HQP hqp3 = ego.A05;
            if (hqp3 != null) {
                velocityTracker.computeCurrentVelocity(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                float yVelocity2 = velocityTracker.getYVelocity();
                if (num == num2) {
                    yVelocity2 = -yVelocity2;
                }
                hqp3.C22(yVelocity2 / ego.A03);
                return;
            }
            return;
        }
        ego.A09 = false;
        ego.A02 = motionEvent.getRawY();
        ego.A01 = motionEvent.getRawX();
        VelocityTracker velocityTracker2 = ego.A0C;
        velocityTracker2.clear();
        velocityTracker2.addMovement(motionEvent);
    }
}
