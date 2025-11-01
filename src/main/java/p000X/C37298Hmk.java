package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;

/* renamed from: X.Hmk */
/* loaded from: classes8.dex */
public final class C37298Hmk extends FrameLayout {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public Drawable A05;
    public CallerContext A06;
    public C41921Jrm A07;
    public ComponentTree A08;
    public C89744Gn A09;
    public LithoView A0A;
    public CharSequence A0B;
    public Integer A0C;
    public Integer A0D;
    public Integer A0E;
    public String A0F;

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        int i;
        C24750yX.A0G(canvas, 0);
        super.dispatchDraw(canvas);
        Drawable hv4 = this.A05;
        if (hv4 != null) {
            Context context = getContext();
            if (hv4.getBounds().isEmpty() && context != null) {
                float f = this.A0D == C0RG.A0C ? 15.0f : 18.0f;
                int left = getLeft();
                int top = getTop();
                int right = getRight();
                int bottom = getBottom();
                int iA00 = C0CS.A00(context, 14.0f);
                int iA002 = C0CS.A00(context, f) + 1;
                boolean zA1W = C18O.A1W(this.A0E, C0RG.A0N);
                int i2 = right - left;
                int i3 = bottom - top;
                int intrinsicWidth = hv4.getIntrinsicWidth();
                int intrinsicHeight = hv4.getIntrinsicHeight();
                Integer num = this.A0D;
                int iIntValue = num.intValue();
                if (iIntValue != 2) {
                    i = this.A01;
                    if (iIntValue != 0) {
                        i = (i + intrinsicWidth) - i2;
                    }
                } else {
                    i = i2 / 2;
                }
                int i4 = i - iA00;
                int i5 = (zA1W ? i3 - intrinsicHeight : 0) + iA002;
                if (this.A0C == C0RG.A00) {
                    i4 -= this.A00;
                }
                if (num == C0RG.A01) {
                    hv4 = HV4.A00(hv4);
                }
                if (!zA1W) {
                    hv4 = new HV4(hv4, true, false);
                }
                hv4.setBounds(i4, i5, intrinsicWidth + i4, intrinsicHeight + i5);
            }
            hv4.draw(canvas);
            this.A05 = hv4;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(87691973);
        super.onAttachedToWindow();
        post(new KR6(this));
        C0DX.A0C(107723866, iA06);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) throws Resources.NotFoundException {
        C1GB c1gbA0T;
        AnonymousClass273 anonymousClass273A00;
        C41681s6 c41681s6 = this.A0A.A0A;
        C41921Jrm c41921JrmA00 = this.A07;
        if (c41921JrmA00 == null) {
            c41921JrmA00 = C41921Jrm.A00();
        }
        CallerContext callerContext = this.A06;
        if (callerContext == null) {
            callerContext = CallerContext.A08;
        }
        CharSequence charSequence = this.A0B;
        ComponentTree componentTree = this.A08;
        AnonymousClass273 anonymousClass273A002 = AbstractC474926y.A00(c41681s6);
        anonymousClass273A002.A0F();
        anonymousClass273A002.A0y(8.0f);
        anonymousClass273A002.A0P();
        AnonymousClass277 anonymousClass277 = AnonymousClass277.BOTTOM;
        anonymousClass273A002.A1t(anonymousClass277, 24.0f);
        if (charSequence == null) {
            c1gbA0T = null;
        } else {
            C24750yX.A0F(c41681s6);
            I14 i14A08 = AbstractC42040JuP.A08(c41681s6, 0);
            i14A08.A06 = charSequence;
            i14A08.A04 = EnumC40022Iym.A07;
            c41921JrmA00.A04(this.A04);
            AbstractC42040JuP.A0O(i14A08, c41921JrmA00);
            i14A08.A0s(AnonymousClass277.START, 16.0f);
            i14A08.A0s(AnonymousClass277.VERTICAL, 16.0f);
            i14A08.A0s(AnonymousClass277.END, C18N.A00((this.A09 == null || C466423l.A00(AbstractC93734aB.A0B(this))) ? Float.valueOf(16.0f) : 0));
            i14A08.A89(C28u.CENTER);
            c1gbA0T = i14A08.A0T(callerContext);
        }
        anonymousClass273A002.A2P(c1gbA0T);
        C24750yX.A0F(c41681s6);
        C24750yX.A0F(callerContext);
        if (this.A09 == null || C466423l.A00(AbstractC93734aB.A0B(this))) {
            anonymousClass273A00 = null;
        } else {
            anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
            anonymousClass273A00.A0h(40.0f);
            I1T i1tA01 = AbstractC41831JpM.A01(c41681s6);
            i1tA01.A0s(SY2.A6a);
            i1tA01.A0u(EnumC40081Izv.OUTLINE);
            i1tA01.A0t(EnumC40079Izt.SIZE_16);
            ((I13) i1tA01).A00 = this.A03;
            i1tA01.A0Z(40.0f);
            i1tA01.A0X(40.0f);
            i1tA01.A0e(anonymousClass277, 8.0f);
            AbstractC42040JuP.A0D(callerContext, i1tA01, anonymousClass273A00);
            anonymousClass273A00.A1a(this.A09);
            String strA0k = this.A0F;
            if (strA0k == null) {
                strA0k = AbstractC93744aC.A0k(AbstractC165607oQ.A09(c41681s6), 2132021596);
            }
            anonymousClass273A00.A2L(strA0k);
            anonymousClass273A00.A2H(true);
        }
        anonymousClass273A002.A2O(anonymousClass273A00);
        anonymousClass273A002.A2L(charSequence);
        String strA0k2 = this.A0F;
        if (strA0k2 == null) {
            strA0k2 = AbstractC93744aC.A0k(AbstractC165607oQ.A09(c41681s6), 2132021596);
        }
        anonymousClass273A002.A26(strA0k2);
        componentTree.A0L(anonymousClass273A002.A00);
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        if (this.A02 != i) {
            this.A02 = i;
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY);
            Drawable drawable = this.A05;
            if (drawable != null) {
                drawable.setColorFilter(porterDuffColorFilter);
            }
            this.A0A.getBackground().setColorFilter(porterDuffColorFilter);
            invalidate();
        }
    }

    public final void setTextColor(int i) {
        if (this.A04 != i) {
            this.A04 = i;
            requestLayout();
            invalidate();
        }
    }
}
