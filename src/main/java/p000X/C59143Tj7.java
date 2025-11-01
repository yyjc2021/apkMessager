package p000X;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Tj7, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59143Tj7 implements InterfaceC60125U9o {
    public static final FrameLayout.LayoutParams A0b = new FrameLayout.LayoutParams(-1, -1);
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public float A05;
    public float A06;
    public float A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;
    public int A0C;
    public Context A0D;
    public PointF A0E;
    public Drawable A0F;
    public ScaleGestureDetector A0G;
    public View A0H;
    public ViewGroup.LayoutParams A0I;
    public ViewGroup A0J;
    public OverScroller A0K;
    public SKU A0L;
    public TXn A0M;
    public C175438Gx A0N;
    public C175438Gx A0O;
    public C175438Gx A0P;
    public C56366S3k A0Q;
    public Integer A0R;
    public C0K4 A0S;
    public C0K4 A0T;
    public Function0 A0U;
    public Function0 A0V;
    public Function1 A0W;
    public Function1 A0X;
    public boolean A0Y;
    public boolean A0Z;
    public boolean A0a;

    public static final C03R A00(C59143Tj7 c59143Tj7, float f) {
        View view = c59143Tj7.A0H;
        float fA04 = ((AbstractC36435HSq.A04(view) * f) - AbstractC36435HSq.A04(view)) / 2.0f;
        float fA05 = ((f * AbstractC36435HSq.A05(view)) - AbstractC36435HSq.A05(view)) / 2.0f;
        return C18N.A17(Float.valueOf(C18N.A00(AbstractC066207a.A06(Float.valueOf(c59143Tj7.A04), new C22180su(-fA04, fA04)))), Float.valueOf(C18N.A00(AbstractC066207a.A06(Float.valueOf(c59143Tj7.A05), new C22180su(-fA05, fA05)))));
    }

    public static final void A01(C59143Tj7 c59143Tj7) {
        C175438Gx c175438Gx;
        double d;
        C175438Gx c175438Gx2;
        c59143Tj7.A0Y = false;
        View view = c59143Tj7.A0H;
        float fA04 = AbstractC36435HSq.A04(view) / 2.0f;
        float fA05 = AbstractC36435HSq.A05(view) / 2.0f;
        PointF pointF = c59143Tj7.A0E;
        pointF.x = fA04;
        pointF.y = fA05;
        boolean z = c59143Tj7.A0Z;
        C175438Gx c175438Gx3 = c59143Tj7.A0P;
        if (z) {
            c175438Gx3.A01(1.0d);
            c175438Gx = c59143Tj7.A0N;
            d = 0.0d;
            c175438Gx.A01(0.0d);
            c175438Gx2 = c59143Tj7.A0O;
        } else {
            c175438Gx3.A01(c59143Tj7.A02);
            c175438Gx = c59143Tj7.A0N;
            c175438Gx.A01(c59143Tj7.A04);
            c175438Gx2 = c59143Tj7.A0O;
            d = c59143Tj7.A05;
        }
        c175438Gx2.A01(d);
        c175438Gx3.A0D.remove(c59143Tj7);
        c175438Gx.A0D.remove(c59143Tj7);
        c175438Gx2.A0D.remove(c59143Tj7);
        view.setHasTransientState(false);
        c59143Tj7.A0I = null;
        c59143Tj7.A07(C0RG.A00);
    }

    public static final void A02(C59143Tj7 c59143Tj7) {
        SKU sku = c59143Tj7.A0L;
        C56366S3k c56366S3k = c59143Tj7.A0Q;
        View view = c59143Tj7.A0H;
        if (c56366S3k == null || c56366S3k.getChildCount() != 1) {
            return;
        }
        view.setHasTransientState(false);
        c56366S3k.detachViewFromParent(view);
        if (sku != null) {
            sku.attachViewToParent(view, 0, c59143Tj7.A0I);
        }
        view.requestLayout();
        ViewGroup viewGroup = c59143Tj7.A0J;
        if (viewGroup != null) {
            viewGroup.removeView(c56366S3k);
        }
        c59143Tj7.A0Q = null;
    }

    public static final void A03(C59143Tj7 c59143Tj7, double d, double d2, double d3, boolean z) {
        c59143Tj7.A07(C0RG.A01);
        c59143Tj7.A0Y = false;
        C175438Gx c175438Gx = c59143Tj7.A0P;
        c175438Gx.A05(c59143Tj7);
        C175438Gx c175438Gx2 = c59143Tj7.A0N;
        c175438Gx2.A05(c59143Tj7);
        C175438Gx c175438Gx3 = c59143Tj7.A0O;
        c175438Gx3.A05(c59143Tj7);
        if (z) {
            c175438Gx.A01(d);
            c175438Gx2.A01(d2);
            c175438Gx3.A01(d3);
        } else {
            c175438Gx.A02(d);
            c175438Gx2.A02(d2);
            c175438Gx3.A02(d3);
        }
        if (c175438Gx.A06() && c175438Gx2.A06() && c175438Gx3.A06()) {
            A01(c59143Tj7);
        }
    }

    public static final boolean A04(C59143Tj7 c59143Tj7, float f) {
        float f2 = c59143Tj7.A02;
        View view = c59143Tj7.A0H;
        float fA04 = ((f2 * AbstractC36435HSq.A04(view)) - AbstractC36435HSq.A04(view)) / 2.0f;
        float f3 = c59143Tj7.A07;
        float f4 = fA04 + f3;
        float f5 = -f4;
        float f6 = c59143Tj7.A04;
        return f5 <= f6 && f6 <= f4 && Math.abs(f) > f3;
    }

    public static final boolean A05(C59143Tj7 c59143Tj7, float f) {
        float f2 = c59143Tj7.A02;
        View view = c59143Tj7.A0H;
        float fA05 = ((f2 * AbstractC36435HSq.A05(view)) - AbstractC36435HSq.A05(view)) / 2.0f;
        float f3 = c59143Tj7.A07;
        float f4 = fA05 + f3;
        float f5 = -f4;
        float f6 = c59143Tj7.A05;
        return f5 <= f6 && f6 <= f4 && Math.abs(f) > f3;
    }

    public final void A06(float f) {
        float fA01 = AbstractC066207a.A01(f, 0.0f, this.A06);
        if (fA01 != this.A02) {
            this.A02 = fA01;
            Drawable drawable = this.A0F;
            if (drawable != null) {
                float f2 = fA01 - 1.0f;
                if (f2 < 0.0f) {
                    f2 = 0.0f;
                }
                float f3 = this.A06 - 1.0f;
                if (f3 < Float.MIN_VALUE) {
                    f3 = Float.MIN_VALUE;
                }
                int iA01 = C09670Ly.A01(((f2 / f3) * this.A08) + this.A09);
                if (iA01 < 0) {
                    iA01 = 0;
                } else if (iA01 > 255) {
                    iA01 = 255;
                }
                drawable.setAlpha(iA01);
            }
        }
    }

    public final void A07(Integer num) {
        Function0 function0;
        C24750yX.A0G(num, 0);
        if (this.A0R != num) {
            this.A0R = num;
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                function0 = this.A0U;
            } else if (iIntValue != 2) {
                return;
            } else {
                function0 = this.A0V;
            }
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    @Override // p000X.InterfaceC60125U9o
    public void CVV(C175438Gx c175438Gx) {
        A02(this);
        A01(this);
    }

    @Override // p000X.InterfaceC60125U9o
    public void CVZ(C175438Gx c175438Gx) {
        if (this.A0R == C0RG.A01) {
            A06((float) this.A0P.A09.A00);
            float f = this.A02;
            if (Float.isNaN(f)) {
                f = 1.0f;
            }
            View view = this.A0H;
            view.setScaleX(f);
            view.setScaleY(f);
            float f2 = (float) this.A0N.A09.A00;
            this.A04 = f2;
            float f3 = (float) this.A0O.A09.A00;
            this.A05 = f3;
            View view2 = this.A0H;
            view2.setTranslationX(f2);
            view2.setTranslationY(f3);
        }
    }
}
