package p000X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.facebook.media.attachment.Kaleidoscope;

/* loaded from: classes6.dex */
public final class Aw1 extends ViewGroup {
    public Aw1 A00;
    public C36667HbG A01;
    public C36667HbG A02;
    public C118825ig A03;
    public HTZ A04;
    public boolean A05;
    public boolean A06;
    public ViewGroup A07;
    public final CHQ A08;
    public final int[] A09;
    public final int[] A0A;
    public final int[] A0B;

    public Aw1(Context context) {
        super(context);
        CHQ chq = new CHQ(context);
        this.A08 = chq;
        this.A0B = new int[2];
        this.A09 = new int[2];
        this.A0A = new int[2];
        if (!this.A06) {
            this.A06 = true;
            addView(chq);
            requestLayout();
        }
        chq.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
    }

    public final void A00() {
        this.A05 = false;
        CHQ chq = this.A08;
        ViewParent parent = chq.getParent();
        C24750yX.A0K(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) parent).removeView(chq);
        ViewGroup.LayoutParams layoutParams = chq.getLayoutParams();
        C24750yX.A0K(layoutParams, AbstractC93724aA.A00(0));
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.leftMargin = 0;
        marginLayoutParams.topMargin = 0;
        chq.A0a(this.A02, this.A03);
        chq.setScaleX(1.0f);
        chq.setScaleY(1.0f);
        if (this.A06) {
            return;
        }
        this.A06 = true;
        addView(chq);
        requestLayout();
    }

    public final void A01() {
        this.A05 = true;
        if (this.A06) {
            this.A06 = false;
            removeView(this.A08);
            requestLayout();
        }
        ViewGroup viewGroup = this.A07;
        if (viewGroup == null) {
            throw AnonymousClass001.A0O();
        }
        viewGroup.addView(this.A08);
    }

    public final void A02(HTZ htz, float f, float f2, int i, int i2, int i3, int i4) {
        CHQ chq = this.A08;
        ViewGroup.LayoutParams layoutParams = chq.getLayoutParams();
        C24750yX.A0K(layoutParams, AbstractC93724aA.A00(0));
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.leftMargin = i;
        marginLayoutParams.topMargin = i2;
        chq.setScaleX(f);
        chq.setScaleY(f2);
        C118825ig c118825ig = this.A03;
        if (htz == null || c118825ig == null) {
            chq.A01 = i3;
            chq.A00 = i4;
            CHQ.A00(chq);
        } else {
            C36667HbG c36667HbG = this.A01;
            C36653Hb2 c36653Hb2 = C36667HbG.A04;
            Context context = c118825ig.A00;
            C24750yX.A0C(context);
            C49632Go c49632GoA01 = c36653Hb2.A01(context, c36667HbG, c118825ig, AbstractC36654Hb3.A00(c118825ig), -1);
            C49502Gb c49502Gb = C49502Gb.$redex_init_class;
            C36667HbG c36667HbGA03 = c36653Hb2.A03(c49632GoA01, htz, null, AbstractC49552Gg.A00(View.MeasureSpec.makeMeasureSpec(i3, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), View.MeasureSpec.makeMeasureSpec(i4, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING)));
            this.A01 = c36667HbGA03;
            chq.A0b(c36667HbGA03, c118825ig, i3, i4);
        }
        chq.requestLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0009  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int[] A03() {
        boolean z;
        Aw1 aw1 = this.A00;
        if (aw1 != null) {
            z = aw1.A05;
        }
        if (!z) {
            int[] iArr = this.A09;
            getLocationOnScreen(iArr);
            ViewGroup viewGroup = this.A07;
            if (viewGroup != null) {
                viewGroup.getLocationOnScreen(this.A0A);
            }
            int i = iArr[0];
            int[] iArr2 = this.A0A;
            iArr[0] = i - iArr2[0];
            iArr[1] = iArr[1] - iArr2[1];
            return iArr;
        }
        if (aw1 == null) {
            throw AnonymousClass001.A0O();
        }
        int[] iArr3 = this.A09;
        int[] iArr4 = this.A0B;
        int i2 = iArr4[0];
        int[] iArr5 = aw1.A09;
        int i3 = i2 + iArr5[0];
        int[] iArr6 = aw1.A0B;
        iArr3[0] = i3 - iArr6[0];
        iArr3[1] = (iArr4[1] + iArr5[1]) - iArr6[1];
        return iArr3;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-1633400718);
        super.onAttachedToWindow();
        View rootView = getRootView();
        C24750yX.A0K(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
        this.A07 = (ViewGroup) rootView;
        C0DX.A0C(535923859, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(1227281287);
        super.onDetachedFromWindow();
        this.A07 = null;
        C0DX.A0C(-1831641457, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.A06) {
            this.A08.layout(0, 0, i3 - i, i4 - i2);
            getLocationOnScreen(this.A0B);
        }
        if (this.A00 == null) {
            Aw1 aw1 = null;
            for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
                if (parent instanceof Aw1) {
                    aw1 = (Aw1) parent;
                }
            }
            this.A00 = aw1;
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        CHQ chq = this.A08;
        chq.measure(i, i2);
        setMeasuredDimension(chq.getMeasuredWidth(), chq.getMeasuredHeight());
    }
}
