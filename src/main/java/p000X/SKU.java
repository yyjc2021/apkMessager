package p000X;

import android.content.Context;
import android.graphics.PointF;
import android.view.Choreographer;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class SKU extends C56366S3k implements C0JV, InterfaceC60075U6m {
    public final C59143Tj7 A00;
    public final AbstractC36581HZq A01;
    public final C07510Be A02;

    public SKU(Context context) {
        super(context);
        C36590Ha1 c36590Ha1 = new C36590Ha1(context);
        this.A01 = c36590Ha1;
        C59143Tj7 c59143Tj7 = new C59143Tj7();
        c59143Tj7.A0D = context;
        c59143Tj7.A0H = c36590Ha1;
        c59143Tj7.A08 = 255;
        c59143Tj7.A06 = 4.0f;
        c59143Tj7.A02 = 1.0f;
        c59143Tj7.A0R = C0RG.A00;
        c59143Tj7.A03 = 4.0f;
        c59143Tj7.A0a = true;
        c59143Tj7.A0K = new OverScroller(context);
        c59143Tj7.A0A = ViewConfiguration.get(context).getScaledMinimumFlingVelocity();
        c59143Tj7.A07 = 4.0f * AbstractC36438HSt.A05(c59143Tj7.A0D);
        c59143Tj7.A0E = new PointF();
        C2IO.A02("init() must be called on the main thread");
        C175428Gw c175428Gw = new C175428Gw(new C175418Gv(Choreographer.getInstance()));
        C175438Gx c175438GxA00 = c175428Gw.A00();
        c175438GxA00.A04(C175458Gz.A00(90.0d, 10.0d));
        c175438GxA00.A01(1.0d);
        c59143Tj7.A0P = c175438GxA00;
        C175438Gx c175438GxA002 = c175428Gw.A00();
        c175438GxA002.A04(C175458Gz.A00(90.0d, 10.0d));
        c59143Tj7.A0N = c175438GxA002;
        C175438Gx c175438GxA003 = c175428Gw.A00();
        c175438GxA003.A04(C175458Gz.A00(90.0d, 10.0d));
        c59143Tj7.A0O = c175438GxA003;
        TXn tXn = new TXn(c59143Tj7);
        c59143Tj7.A0M = tXn;
        Integer num = C0RG.A0C;
        c59143Tj7.A0T = AnonymousClass016.A00(num, new C56252Rz4(c59143Tj7, 40));
        ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(context, tXn);
        scaleGestureDetector.setQuickScaleEnabled(false);
        c59143Tj7.A0G = scaleGestureDetector;
        c59143Tj7.A0S = AnonymousClass016.A00(num, new C56252Rz4(c59143Tj7, 39));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c59143Tj7;
        this.A02 = new C07510Be(this);
        addView(c36590Ha1, new FrameLayout.LayoutParams(-1, -1));
        c36590Ha1.setClipChildren(false);
        c36590Ha1.setClipToPadding(false);
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.A02.A06(f, f2, z);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f, float f2) {
        return this.A02.A05(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-693561667);
        super.onAttachedToWindow();
        this.A02.A04(true);
        C59143Tj7 c59143Tj7 = this.A00;
        if (c59143Tj7.A0Z) {
            SKU sku = c59143Tj7.A0L;
            if (sku == null) {
                throw AnonymousClass001.A0O();
            }
            View rootView = sku.getRootView();
            C24750yX.A0K(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
            c59143Tj7.A0J = (ViewGroup) rootView;
        }
        C0DX.A0C(-1256077085, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(117138133);
        this.A02.A04(false);
        super.onDetachedFromWindow();
        C59143Tj7 c59143Tj7 = this.A00;
        C59143Tj7.A02(c59143Tj7);
        c59143Tj7.A0J = null;
        C0DX.A0C(1902566735, iA06);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.A00.A0Y;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked;
        int iA05 = C0DX.A05(404208463);
        C24750yX.A0G(motionEvent, 0);
        C59143Tj7 c59143Tj7 = this.A00;
        if (!c59143Tj7.A0Y && ((actionMasked = motionEvent.getActionMasked()) == 0 ? !(c59143Tj7.A0Z || c59143Tj7.A02 - 1.0f <= 0.05f) : !(actionMasked == 2 ? c59143Tj7.A0Z || c59143Tj7.A0R != C0RG.A0Y : actionMasked != 5))) {
            c59143Tj7.A0Y = true;
            SKU sku = c59143Tj7.A0L;
            if (sku == null) {
                throw AnonymousClass001.A0O();
            }
            sku.getParent().requestDisallowInterceptTouchEvent(true);
        }
        c59143Tj7.A0a = AnonymousClass001.A1P(motionEvent.getPointerCount(), 1);
        if (c59143Tj7.A0Z) {
            if ((c59143Tj7.A0X != null || c59143Tj7.A0W != null) && c59143Tj7.A0R != C0RG.A0C && motionEvent.getPointerCount() == 1) {
                ((GestureDetector) c59143Tj7.A0S.getValue()).onTouchEvent(motionEvent);
            }
            if (c59143Tj7.A0R.intValue() != 0 || motionEvent.getPointerCount() == 2) {
                c59143Tj7.A0G.onTouchEvent(motionEvent);
            }
            int actionMasked2 = motionEvent.getActionMasked();
            if (actionMasked2 == 1 || actionMasked2 == 3) {
                if (c59143Tj7.A0R == C0RG.A0C) {
                    C03R c03rA00 = C59143Tj7.A00(c59143Tj7, 1.0f);
                    C59143Tj7.A03(c59143Tj7, 1.0d, C18N.A00(c03rA00.first) + c59143Tj7.A0B, C18N.A00(c03rA00.second) + c59143Tj7.A0C, false);
                }
                c59143Tj7.A0Y = false;
                SKU sku2 = c59143Tj7.A0L;
                if (sku2 == null) {
                    throw AnonymousClass001.A0O();
                }
                sku2.getParent().requestDisallowInterceptTouchEvent(false);
            }
        } else {
            if (motionEvent.getActionMasked() == 0) {
                if (c59143Tj7.A0R == C0RG.A01) {
                    C175438Gx c175438Gx = c59143Tj7.A0P;
                    c175438Gx.A02(c175438Gx.A09.A00);
                    C175438Gx c175438Gx2 = c59143Tj7.A0N;
                    c175438Gx2.A02(c175438Gx2.A09.A00);
                    C175438Gx c175438Gx3 = c59143Tj7.A0O;
                    c175438Gx3.A02(c175438Gx3.A09.A00);
                    c175438Gx.A00();
                    c175438Gx3.A00();
                    c175438Gx2.A00();
                    C59143Tj7.A01(c59143Tj7);
                }
                if (c59143Tj7.A0R == C0RG.A0u) {
                    c59143Tj7.A07(C0RG.A00);
                }
                c59143Tj7.A0K.forceFinished(true);
            }
            c59143Tj7.A0G.onTouchEvent(motionEvent);
            if (c59143Tj7.A0R != C0RG.A0N && motionEvent.getPointerCount() == 1) {
                ((GestureDetector) c59143Tj7.A0S.getValue()).onTouchEvent(motionEvent);
            }
            int actionMasked3 = motionEvent.getActionMasked();
            if (actionMasked3 == 1 || actionMasked3 == 3) {
                Integer num = c59143Tj7.A0R;
                if (num != C0RG.A0u && num != C0RG.A01) {
                    float fA00 = C18N.A00(AbstractC066207a.A06(Float.valueOf(c59143Tj7.A02), new C22180su(1.0f, c59143Tj7.A06)));
                    C03R c03rA002 = C59143Tj7.A00(c59143Tj7, fA00);
                    C59143Tj7.A03(c59143Tj7, fA00, C18N.A00(c03rA002.first), C18N.A00(c03rA002.second), false);
                }
                c59143Tj7.A0Y = false;
                SKU sku3 = c59143Tj7.A0L;
                if (sku3 == null) {
                    throw AnonymousClass001.A0O();
                }
                sku3.getParent().requestDisallowInterceptTouchEvent(false);
                c59143Tj7.A00 = 0.0f;
                c59143Tj7.A01 = 0.0f;
            }
        }
        C0DX.A0B(1674992832, iA05);
        return true;
    }
}
