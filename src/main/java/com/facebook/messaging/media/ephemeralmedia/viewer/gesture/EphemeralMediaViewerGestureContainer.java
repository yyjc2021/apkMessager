package com.facebook.messaging.media.ephemeralmedia.viewer.gesture;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165647oU;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0ID;
import p000X.C0M4;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C40628JLw;
import p000X.C41958JsT;
import p000X.C42063Juo;
import p000X.C5VO;
import p000X.C7TC;
import p000X.ECK;
import p000X.EnumC105054wK;
import p000X.GJJ;
import p000X.HUM;
import p000X.J4H;
import p000X.JZT;
import p000X.RunnableC42925KRd;

/* loaded from: classes8.dex */
public final class EphemeralMediaViewerGestureContainer extends FbFrameLayout {
    public float A00;
    public float A01;
    public C40628JLw A02;
    public VelocityTracker A03;
    public boolean A04;
    public final int A05;
    public final Handler A06;
    public final Runnable A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EphemeralMediaViewerGestureContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A06 = AnonymousClass001.A09();
        this.A00 = -1.0f;
        this.A01 = -1.0f;
        this.A05 = (int) Math.pow(AbstractC36437HSs.A08(context), 2.0d);
        this.A07 = new RunnableC42925KRd(this);
    }

    private final void A00(MotionEvent motionEvent) {
        if (this.A03 != null) {
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            AbstractC36438HSt.A18(motionEvent, motionEventObtain);
            VelocityTracker velocityTracker = this.A03;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEventObtain);
            }
        }
    }

    public static final void A01(EphemeralMediaViewerGestureContainer ephemeralMediaViewerGestureContainer, boolean z) {
        ViewGroup.LayoutParams layoutParams = ephemeralMediaViewerGestureContainer.getLayoutParams();
        if (layoutParams != null) {
            View viewFindViewById = ephemeralMediaViewerGestureContainer.getRootView().findViewById(R.id.content);
            int height = viewFindViewById != null ? viewFindViewById.getHeight() : 0;
            ValueAnimator valueAnimatorA0R = AbstractC36437HSs.A0R((int) ephemeralMediaViewerGestureContainer.getTranslationY(), z ? height : 0);
            valueAnimatorA0R.setDuration(250L);
            valueAnimatorA0R.addUpdateListener(new C42063Juo(height, 1, layoutParams, ephemeralMediaViewerGestureContainer));
            if (z) {
                HUM.A00(valueAnimatorA0R, ephemeralMediaViewerGestureContainer, 8);
            }
            C0ID.A00(valueAnimatorA0R);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0076  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        C41958JsT c41958JsT;
        GJJ gjj;
        boolean z;
        J4H j4h;
        int i;
        int iA05 = C0DX.A05(583373592);
        C24750yX.A0G(motionEvent, 0);
        int rawY = (int) motionEvent.getRawY();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                A00(motionEvent);
                float x = motionEvent.getX() - this.A00;
                float y = motionEvent.getY() - this.A01;
                if ((x * x) + (y * y) < this.A05 && motionEvent.getEventTime() - motionEvent.getDownTime() < 1000) {
                    float f = this.A00;
                    if (f != -1.0f || this.A01 != -1.0f) {
                        boolean z2 = AbstractC36436HSr.A03(this, f) < 0.25f;
                        C40628JLw c40628JLw = this.A02;
                        if (z2) {
                            if (c40628JLw != null) {
                                C41958JsT c41958JsT2 = c40628JLw.A00;
                                C7TC c7tc = c41958JsT2.A0L;
                                if (c7tc == null || (i = c7tc.A00) <= 0) {
                                    if (c41958JsT2.A0J != null && c7tc != null && c7tc.A00() != null && c41958JsT2.A0L.A00().A02 == C5VO.A0I && (j4h = c41958JsT2.A0J.A06) != null) {
                                        j4h.A02.A0M(EnumC105054wK.A2h, 0);
                                    }
                                    if (c41958JsT2.A0L != null) {
                                        C0M4 c0m4 = c41958JsT2.A0E;
                                        JZT jzt = (JZT) c0m4.get();
                                        C7TC c7tc2 = c41958JsT2.A0L;
                                        jzt.A02(c7tc2.A00, c7tc2.A05.size(), c41958JsT2.A0L.A00().A00);
                                        ((JZT) c0m4.get()).A01();
                                    }
                                } else {
                                    c7tc.A00 = i - 1;
                                    C41958JsT.A00(c41958JsT2);
                                }
                            }
                        } else if (c40628JLw != null) {
                            C41958JsT.A03(c40628JLw.A00, false);
                        }
                    }
                }
            } else if (actionMasked == 2) {
                A00(motionEvent);
                int i2 = rawY - ((int) this.A01);
                if (i2 > 200) {
                    setTranslationY(i2);
                    this.A04 = true;
                }
            } else if (actionMasked == 3) {
            }
            this.A06.removeCallbacks(this.A07);
            C40628JLw c40628JLw2 = this.A02;
            if (c40628JLw2 != null) {
                C41958JsT c41958JsT3 = c40628JLw2.A00;
                if (!c41958JsT3.A0U) {
                    c41958JsT3.A01.setVisibility(0);
                    C41958JsT.A02(c41958JsT3);
                }
                c41958JsT3.A0U = false;
            }
            if (this.A03 != null) {
                A00(motionEvent);
                VelocityTracker velocityTracker = this.A03;
                if (velocityTracker != null) {
                    velocityTracker.computeCurrentVelocity(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                }
                int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                VelocityTracker velocityTracker2 = this.A03;
                float yVelocity = velocityTracker2 != null ? velocityTracker2.getYVelocity(pointerId) : 0.0f;
                VelocityTracker velocityTracker3 = this.A03;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                }
                this.A03 = null;
                if (Math.abs(yVelocity) > 100.0f) {
                    A01(this, C18O.A1T((yVelocity > 0.0f ? 1 : (yVelocity == 0.0f ? 0 : -1))));
                } else if (this.A04) {
                    A01(this, true);
                }
            }
            this.A00 = -1.0f;
            this.A01 = -1.0f;
            this.A04 = false;
        } else {
            this.A00 = motionEvent.getX();
            this.A01 = motionEvent.getY();
            this.A04 = false;
            VelocityTracker velocityTracker4 = this.A03;
            if (velocityTracker4 == null) {
                this.A03 = VelocityTracker.obtain();
            } else {
                velocityTracker4.clear();
            }
            A00(motionEvent);
            C40628JLw c40628JLw3 = this.A02;
            if (c40628JLw3 != null && (gjj = (c41958JsT = c40628JLw3.A00).A0H) != null) {
                if (gjj.A00.getVisibility() == 0) {
                    GJJ.A00(gjj);
                    z = true;
                } else {
                    z = false;
                }
                c41958JsT.A0U = z;
            }
            this.A06.postDelayed(this.A07, 500L);
        }
        C0DX.A0B(52133830, iA05);
        return true;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EphemeralMediaViewerGestureContainer(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ EphemeralMediaViewerGestureContainer(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EphemeralMediaViewerGestureContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
