package p000X;

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.WindowManager;
import android.view.WindowMetrics;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.perf.events.events.AIBotOnSwipeDownFromNullState;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewAiBotParamsMetadata;
import com.facebook.resources.p103ui.FbProgressBar;
import com.facebook.xapp.messaging.aibot.logging.events.OnNullStateVisible;
import com.facebook.xapp.messaging.aibot.logging.events.OnSwipeDownFromAiNullState;
import com.facebook.xapp.messaging.composer.quickreply.event.QuickReplyImpressionLoggingEvent;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class AwE extends FrameLayout implements InterfaceC60125U9o {
    public int A00;
    public int A01;
    public ViewGroup A02;
    public C07510Be A03;
    public C0B7 A04;
    public NestedScrollView A05;
    public RecyclerView A06;
    public FbUserSession A07;
    public C27283Crw A08;
    public C175438Gx A09;
    public C0K4 A0A;
    public C03R A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public double A0G;
    public int A0H;
    public int A0I;
    public ViewPropertyAnimator A0J;
    public ViewPropertyAnimator A0K;
    public boolean A0L;

    public static final void A00(AwE awE) {
        C23064AwU c23064AwU;
        C27283Crw c27283Crw = awE.A08;
        if (c27283Crw != null) {
            boolean z = awE.A0E;
            boolean z2 = !awE.A0D;
            if (z2 && c27283Crw.A00 != z) {
                c27283Crw.A00 = z;
                C25694C4p c25694C4p = c27283Crw.A03;
                ((C1SJ) C273418w.A0D(c25694C4p.A06)).A08(null, c25694C4p.A01, null, !z ? "agent_thread" : "meta_ai_thread_null_state", null, null);
                C23065AwW c23065AwW = c25694C4p.A0B;
                if (z) {
                    if (c23065AwW != null) {
                        C23065AwW.A03(c23065AwW, 0L);
                    }
                    C23065AwW c23065AwW2 = c25694C4p.A0B;
                    if (c23065AwW2 != null) {
                        c23065AwW2.A0T = true;
                    }
                    C23064AwU c23064AwU2 = c25694C4p.A0A;
                    if (c23064AwU2 != null) {
                        c23064AwU2.A0E = true;
                    }
                } else if (c23065AwW != null) {
                    c23065AwW.A0Q();
                }
            }
            C25694C4p c25694C4p2 = c27283Crw.A03;
            if (!z) {
                c25694C4p2.A0E.Cjl(OnSwipeDownFromAiNullState.A00);
                ThreadKey threadKey = c25694C4p2.A08;
                C24750yX.A0G(threadKey, 1);
                AIBotOnSwipeDownFromNullState aIBotOnSwipeDownFromNullState = new AIBotOnSwipeDownFromNullState(C18O.A03(threadKey));
                aIBotOnSwipeDownFromNullState.A00 = threadKey;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C25W.A02(aIBotOnSwipeDownFromNullState);
            } else if (!c25694C4p2.A0H.isEmpty()) {
                c25694C4p2.A0D.ARc(new QuickReplyImpressionLoggingEvent(c25694C4p2.A0H, false, true));
            }
            if (z2 && (c23064AwU = c25694C4p2.A0A) != null && !z) {
                c23064AwU.A06.A01(0, 0);
            }
            AwE awE2 = ((AbstractC142366lK) c25694C4p2).A05;
            View childAt = awE2 != null ? awE2.getChildAt(0) : null;
            AwE awE3 = ((AbstractC142366lK) c25694C4p2).A05;
            if (awE3 != null) {
                awE3.removeView(childAt);
            }
            AwE awE4 = ((AbstractC142366lK) c25694C4p2).A05;
            if (awE4 != null) {
                awE4.addView(childAt);
            }
        }
    }

    public static final void A01(AwE awE, int i) {
        FbProgressBar fbProgressBar;
        FbProgressBar fbProgressBar2;
        if (awE.A0I != i) {
            awE.A0I = i;
            if (i >= 100) {
                awE.performHapticFeedback(3);
            }
            C27283Crw c27283Crw = awE.A08;
            if (c27283Crw == null || awE.A0F) {
                return;
            }
            C25694C4p c25694C4p = c27283Crw.A03;
            C23065AwW c23065AwW = c25694C4p.A0B;
            if (c23065AwW != null && (fbProgressBar2 = c23065AwW.A0K) != null && !c23065AwW.A0T) {
                fbProgressBar2.setVisibility(i > 0 ? 0 : 8);
                fbProgressBar2.setProgress(i);
            }
            C23064AwU c23064AwU = c25694C4p.A0A;
            if (c23064AwU == null || (fbProgressBar = c23064AwU.A09) == null || c23064AwU.A0E) {
                return;
            }
            fbProgressBar.setVisibility(i > 0 ? 0 : 8);
            fbProgressBar.setProgress(i);
        }
    }

    public static final void A02(AwE awE, C03R c03r) {
        if (C24750yX.areEqual(awE.A0B, c03r)) {
            return;
        }
        awE.A0B = c03r;
        C27283Crw c27283Crw = awE.A08;
        if (c27283Crw != null) {
            ((Number) c03r.first).floatValue();
            float fA00 = C18N.A00(c03r.second);
            C23065AwW c23065AwW = c27283Crw.A03.A0B;
            if (c23065AwW != null) {
                ImageView imageView = c23065AwW.A07;
                imageView.clearAnimation();
                float fMax = Math.max((fA00 * 1.0f) / 100.0f, 0.2f);
                imageView.setScaleX(fMax);
                imageView.setScaleY(fMax);
            }
        }
    }

    public static final void A03(AwE awE, boolean z, boolean z2, boolean z3) {
        C27283Crw c27283Crw;
        InterfaceC875945w interfaceC875945w;
        if (z3 || z != awE.A0E) {
            C175438Gx c175438Gx = awE.A09;
            double d = c175438Gx.A09.A00;
            c175438Gx.A02(0.0d);
            if (d != 0.0d && awE.A06 != null) {
                awE.stopNestedScroll();
            }
            awE.A0E = z;
            A00(awE);
            awE.A0L = z;
            float f = 0.0f;
            float f2 = 100.0f;
            if (z) {
                f2 = 0.0f;
                f = 100.0f;
            }
            A02(awE, C18N.A17(Float.valueOf(f2), Float.valueOf(f)));
            float f3 = ((float) (awE.A09.A09.A00 / (awE.A01 - awE.A00))) * 100.0f;
            if (f3 > 100.0f) {
                f3 = 100.0f;
            }
            A01(awE, (int) f3);
            awE.A0H = !z ? 1 : 0;
            if (z && (c27283Crw = awE.A08) != null && (interfaceC875945w = c27283Crw.A02) != null) {
                interfaceC875945w.Cjl(OnNullStateVisible.A00);
            }
            awE.A04(z2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A04(boolean z) {
        NestedScrollView nestedScrollView;
        ViewPropertyAnimator viewPropertyAnimatorTranslationY;
        ViewPropertyAnimator viewPropertyAnimatorTranslationY2;
        ViewPropertyAnimator viewPropertyAnimatorTranslationY3;
        if (this.A0D != z) {
            this.A0D = z;
            A00(this);
        }
        ViewGroup viewGroup = this.A02;
        if (viewGroup == null || (nestedScrollView = this.A05) == null) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.A0K;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        ViewPropertyAnimator viewPropertyAnimator2 = this.A0J;
        if (viewPropertyAnimator2 != null) {
            viewPropertyAnimator2.cancel();
        }
        if (!z) {
            if (this.A0E) {
                nestedScrollView.setTranslationY(0.0f);
                viewGroup.setTranslationY(getHeight() * (-1.0f));
            } else {
                viewGroup.setTranslationY(0.0f);
                nestedScrollView.setTranslationY(getHeight());
            }
            ViewGroup viewGroup2 = this.A02;
            if (viewGroup2 != null) {
                if (this.A0D) {
                    this.A0D = false;
                    A00(this);
                }
                this.A0F = this.A0E;
                AbstractC186008pI.A00(viewGroup2);
                return;
            }
            return;
        }
        this.A0K = viewGroup.animate().setDuration(500L);
        this.A0J = nestedScrollView.animate().setDuration(500L);
        boolean z2 = this.A0E;
        ViewPropertyAnimator viewPropertyAnimator3 = this.A0K;
        if (z2) {
            if (viewPropertyAnimator3 != null && (viewPropertyAnimatorTranslationY3 = viewPropertyAnimator3.translationY(getHeight() * (-1.0f))) != null) {
                viewPropertyAnimatorTranslationY3.start();
            }
            ViewPropertyAnimator viewPropertyAnimator4 = this.A0J;
            if (viewPropertyAnimator4 != null) {
                viewPropertyAnimatorTranslationY = viewPropertyAnimator4.translationY(0.0f);
                if (viewPropertyAnimatorTranslationY != null) {
                    viewPropertyAnimatorTranslationY.start();
                }
            }
        } else {
            if (viewPropertyAnimator3 != null && (viewPropertyAnimatorTranslationY2 = viewPropertyAnimator3.translationY(0.0f)) != null) {
                viewPropertyAnimatorTranslationY2.start();
            }
            ViewPropertyAnimator viewPropertyAnimator5 = this.A0J;
            if (viewPropertyAnimator5 != null) {
                viewPropertyAnimatorTranslationY = viewPropertyAnimator5.translationY(getHeight());
                if (viewPropertyAnimatorTranslationY != null) {
                }
            }
        }
        nestedScrollView.postDelayed(new RunnableC28623Ddy(this), 500L);
    }

    @Override // p000X.InterfaceC60125U9o
    public void CVV(C175438Gx c175438Gx) {
    }

    @Override // p000X.InterfaceC60125U9o
    public void CVZ(C175438Gx c175438Gx) {
        ViewGroup viewGroup;
        C24750yX.A0G(c175438Gx, 0);
        if (this.A0D || (viewGroup = this.A02) == null) {
            return;
        }
        float f = (float) c175438Gx.A09.A00;
        float f2 = -f;
        if (this.A0H == 0) {
            f2 = f;
        }
        if (this.A0E) {
            viewGroup.setTranslationY(f2 - getHeight());
            NestedScrollView nestedScrollView = this.A05;
            if (nestedScrollView != null) {
                nestedScrollView.setTranslationY(f2);
            }
        } else {
            viewGroup.setTranslationY(f2);
            NestedScrollView nestedScrollView2 = this.A05;
            if (nestedScrollView2 != null) {
                nestedScrollView2.setTranslationY(getHeight() + f2);
            }
        }
        invalidate(0, 0, getWidth(), (int) f);
        AbstractC186008pI.A00(viewGroup);
        NestedScrollView nestedScrollView3 = this.A05;
        if (nestedScrollView3 != null) {
            AbstractC186008pI.A00(nestedScrollView3);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        C24750yX.A0G(view, 0);
        super.addView(view, i, layoutParams);
        if (getChildCount() > 2) {
            throw AnonymousClass001.A0P("Only two child view is allowed");
        }
        if (this.A05 == null && (view instanceof NestedScrollView)) {
            this.A05 = (NestedScrollView) view;
            view.setOnTouchListener(new DFR(view, this, 0));
        } else if ((view instanceof ViewGroup) && this.A02 == null) {
            this.A02 = (ViewGroup) view;
        }
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.A03.A06(f, f2, z);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f, float f2) {
        return this.A03.A05(f, f2);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return this.A03.A08(iArr, iArr2, i, i2, 0);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return C07510Be.A02(this.A03, iArr, null, i, i2, i3, i4, 0);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C0B7 c0b7 = this.A04;
        return c0b7.A01 | c0b7.A00;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return this.A03.A01 != null;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.A03.A02;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        C27283Crw c27283Crw;
        InterfaceC875945w interfaceC875945w;
        int iA06 = C0DX.A06(1478476179);
        super.onAttachedToWindow();
        this.A09.A05(this);
        if (this.A0E && (c27283Crw = this.A08) != null && (interfaceC875945w = c27283Crw.A02) != null) {
            interfaceC875945w.Cjl(OnNullStateVisible.A00);
        }
        C0DX.A0C(1955808663, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-1220076046);
        super.onDetachedFromWindow();
        this.A09.A0D.remove(this);
        C0DX.A0C(-1573562648, iA06);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata;
        ViewParent parent;
        C24750yX.A0G(motionEvent, 0);
        C27283Crw c27283Crw = this.A08;
        if (c27283Crw != null && (threadViewAiBotParamsMetadata = c27283Crw.A01) != null && threadViewAiBotParamsMetadata.A0X && (parent = getParent()) != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        return this.A03.A05(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        C24750yX.A0G(iArr, 3);
        if (this.A0L && !this.A0E) {
            iArr[0] = 0;
            iArr[1] = 0;
            return;
        }
        C175438Gx c175438Gx = this.A09;
        float f = (float) c175438Gx.A09.A00;
        int i3 = -i2;
        if (this.A0H == 0) {
            i3 = i2;
        }
        if (f > 0.0f && i3 > 0) {
            float fMax = Math.max(0.0f, f - i3);
            c175438Gx.A01(fMax);
            int i4 = (int) (f - fMax);
            if (this.A0H != 0) {
                i4 = -i4;
            }
            iArr[1] = i4;
        }
        dispatchNestedPreScroll(i, i2, iArr, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        if (!this.A0L || this.A0E) {
            C175438Gx c175438Gx = this.A09;
            float f = (float) c175438Gx.A09.A00;
            int i5 = -i4;
            if (this.A0H == 0) {
                i5 = i4;
            }
            float fSqrt = f - i5;
            if (fSqrt > (this.A01 - this.A00) * 0.8f) {
                fSqrt = f + (f - ((float) Math.sqrt(Math.max(0.0f, (r2 * r1) + (f * f)))));
            }
            float f2 = 0.0f < fSqrt ? fSqrt : 0.0f;
            c175438Gx.A01(f2);
            int i6 = (int) (f2 - f);
            if (this.A0H != 0) {
                i6 = -i6;
            }
            dispatchNestedScroll(i, i6, i3, i4 - i6, null);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i) {
        C24750yX.A0I(view, view2);
        this.A0G = this.A09.A09.A00;
        this.A04.A01 = i;
        startNestedScroll(2);
    }

    @Override // android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        ViewGroup viewGroup = this.A02;
        if (viewGroup != null) {
            AbstractC186008pI.A00(viewGroup);
        }
        NestedScrollView nestedScrollView = this.A05;
        if (nestedScrollView != null) {
            AbstractC186008pI.A00(nestedScrollView);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(160006204);
        super.onSizeChanged(i, i2, i3, i4);
        if (i2 > 0) {
            A04(false);
        }
        C0DX.A0C(-489720731, iA06);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i) {
        C24750yX.A0G(view2, 1);
        if (this.A06 == null && (view2 instanceof C2TT)) {
            this.A06 = (RecyclerView) view2;
        }
        return (i & 2) != 0 && isEnabled();
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x003a  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onStopNestedScroll(View view) {
        C24750yX.A0G(view, 0);
        double d = this.A0G;
        C175438Gx c175438Gx = this.A09;
        double d2 = c175438Gx.A09.A00;
        if (d != d2 && c175438Gx.A06()) {
            int i = this.A01 - this.A00;
            boolean zA1T = C18O.A1T((d2 > i ? 1 : (d2 == i ? 0 : -1)));
            if (zA1T) {
                if (d2 != 0.0d) {
                }
                if (this.A09.A09.A00 > this.A01 - this.A00) {
                    RecyclerView recyclerView = this.A06;
                    if (recyclerView != null) {
                        recyclerView.stopNestedScroll();
                    }
                    if (this.A0C) {
                        A03(this, !this.A0E, true, false);
                    } else {
                        A03(this, true, true, false);
                    }
                }
            } else {
                i = 0;
            }
            double d3 = i;
            c175438Gx.A02(d3);
            if (d2 != d3 && this.A06 != null && !zA1T) {
                stopNestedScroll();
            }
            if (this.A09.A09.A00 > this.A01 - this.A00) {
            }
        }
        this.A04.A01 = 0;
        stopNestedScroll();
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.A03.A04(z);
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i) {
        int iWidth;
        int iHeight;
        C0PO c0poA0C;
        int i2;
        Context contextA0B = AbstractC93734aB.A0B(this);
        int i3 = Build.VERSION.SDK_INT;
        Object systemService = contextA0B.getSystemService("window");
        if (i3 >= 30) {
            if (systemService == null) {
                throw AnonymousClass001.A0O();
            }
            WindowMetrics currentWindowMetrics = ((WindowManager) systemService).getCurrentWindowMetrics();
            C24750yX.A0C(currentWindowMetrics);
            iWidth = currentWindowMetrics.getBounds().width();
            iHeight = currentWindowMetrics.getBounds().height();
        } else {
            if (systemService == null) {
                throw AnonymousClass001.A0O();
            }
            Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
            defaultDisplay.getRealSize(new Point());
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            int i4 = point.x;
            int i5 = point.y;
            if (i4 > i5) {
                point.set(i5, i4);
            }
            iWidth = point.x;
            iHeight = point.y;
        }
        int i6 = new Point(iWidth, iHeight).y;
        C0A1 c0a1A00 = AbstractC09630Lu.A00(this);
        int i7 = 0;
        if (c0a1A00 != null && (c0poA0C = c0a1A00.A00.A0C(8)) != null && (i2 = c0poA0C.A00) > 0 && i6 > 0 && i2 < i6) {
            i7 = (this.A01 * i2) / i6;
        }
        this.A00 = i7;
        return this.A03.A07(i, 0);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        this.A03.A03(0);
    }
}
