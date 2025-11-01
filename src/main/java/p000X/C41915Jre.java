package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jre, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41915Jre {
    public final J6U A00;

    public C41915Jre(Context context) {
        J6U j6u = new J6U();
        j6u.A01 = context;
        j6u.A02 = C41921Jrm.A00();
        j6u.A04 = EnumC39933IxG.A03;
        j6u.A00 = AbstractC40401JCs.A00(C0RG.A00);
        j6u.A05 = C40533JIa.A00;
        j6u.A09 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = j6u;
    }

    public static C41915Jre A00(Context context) {
        C24750yX.A0G(context, 0);
        C41915Jre c41915Jre = new C41915Jre(context);
        c41915Jre.A06(false);
        c41915Jre.A04(EnumC39933IxG.A02);
        return c41915Jre;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0143  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(CallerContext callerContext, C41915Jre c41915Jre, J6U j6u, C37940I1k c37940I1k) {
        boolean zBooleanValue;
        Boolean bool = j6u.A06;
        boolean z = false;
        boolean zA1O = AnonymousClass001.A1O(j6u.A00);
        Context context = j6u.A01;
        C24750yX.A0G(context, 1);
        C37298Hmk c37298Hmk = new C37298Hmk(context, null);
        Integer num = C0RG.A00;
        c37298Hmk.A0C = num;
        c37298Hmk.A0E = C0RG.A0N;
        c37298Hmk.A0D = num;
        c37298Hmk.setWillNotDraw(false);
        LithoView lithoView = new LithoView(context);
        c37298Hmk.A0A = lithoView;
        lithoView.setBackgroundResource(C01892.fds_tooltip_bg);
        lithoView.setPadding(0, 0, 0, 0);
        AnonymousClass209 anonymousClass209 = new AnonymousClass209(lithoView.A0A);
        anonymousClass209.A01(false);
        ComponentTree componentTreeA00 = anonymousClass209.A00();
        c37298Hmk.A08 = componentTreeA00;
        lithoView.A12(componentTreeA00);
        FrameLayout.LayoutParams layoutParamsA0a = AbstractC36437HSs.A0a();
        ((ViewGroup.MarginLayoutParams) layoutParamsA0a).topMargin -= C0CS.A00(context, 8.0f);
        ((ViewGroup.MarginLayoutParams) layoutParamsA0a).bottomMargin -= C0CS.A00(context, 24.0f);
        ((ViewGroup.MarginLayoutParams) layoutParamsA0a).leftMargin -= C0CS.A00(context, 16.0f);
        ((ViewGroup.MarginLayoutParams) layoutParamsA0a).rightMargin -= C0CS.A00(context, 16.0f);
        lithoView.setLayoutParams(layoutParamsA0a);
        c37298Hmk.addView(lithoView);
        Resources resources = c37298Hmk.getResources();
        int iA0A = AbstractC36436HSr.A0A(resources);
        c37298Hmk.setPadding(0, iA0A, 0, iA0A);
        c37298Hmk.setClipToPadding(false);
        c37298Hmk.A00 = resources.getDimensionPixelOffset(C01882._name_removed__res_0x7f19000d);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c37298Hmk.A06 = callerContext;
        CharSequence charSequence = j6u.A07;
        if (charSequence == null || !charSequence.equals(c37298Hmk.A0B)) {
            c37298Hmk.A0B = charSequence;
            c37298Hmk.requestLayout();
            c37298Hmk.invalidate();
        }
        C41921Jrm c41921Jrm = j6u.A02;
        c41921Jrm.A0H = !j6u.A0A;
        c41921Jrm.A03 = 20;
        C41921Jrm c41921Jrm2 = c37298Hmk.A07;
        if (c41921Jrm2 == null || !c41921Jrm2.equals(c41921Jrm)) {
            c37298Hmk.A07 = c41921Jrm;
            c37298Hmk.requestLayout();
            c37298Hmk.invalidate();
        }
        C41601rw c41601rw = new C41601rw(context, null);
        c37298Hmk.setBackgroundColor(c41601rw.A00(j6u.A04.backgroundColor));
        c37298Hmk.setTextColor(c41601rw.A00(j6u.A04.textColor));
        c37298Hmk.A03 = c41601rw.A00(j6u.A04.iconColor);
        String str = j6u.A08;
        if (str != null) {
            c37298Hmk.A0F = str;
        }
        if (zA1O) {
            c37298Hmk.A09 = AbstractC165607oQ.A0b(new HV6(c37940I1k, 22));
            if (!AbstractC879047q.A00(context)) {
                c37940I1k.A00.A0H(true);
            } else if (j6u.A09) {
                I01 i01 = c37940I1k.A00;
                if (bool != null && bool.booleanValue() && !AbstractC879047q.A00(context)) {
                    z = true;
                }
                i01.A0H(z);
                c37298Hmk.setImportantForAccessibility(4);
            } else if (bool != null && ((zBooleanValue = bool.booleanValue()) || !AbstractC879047q.A00(context))) {
                c37940I1k.A00.A0H(zBooleanValue);
            }
        }
        I01 i012 = c37940I1k.A00;
        i012.A07 = c41915Jre.A00.A09;
        i012.A0B(c37298Hmk);
        i012.A03 = j6u.A00;
        if (j6u.A03 != null) {
            i012.A0L = new C42380K5i(c41915Jre, c37940I1k);
        }
        if (Resources.getSystem().getConfiguration().keyboard == 2 || Resources.getSystem().getConfiguration().keyboard == 3) {
            c37298Hmk.setFocusableInTouchMode(true);
            c37298Hmk.requestFocus();
            i012.A0H(true);
            c37298Hmk.setOnKeyListener(new K0F(c37940I1k, 2));
        }
    }

    public final AbstractC42488K9m A02(CallerContext callerContext) {
        C24750yX.A0G(callerContext, 0);
        J6U j6u = this.A00;
        if (j6u.A07 == null) {
            return new C37941I1l();
        }
        Context context = j6u.A01;
        C24750yX.A0G(context, 1);
        C37940I1k c37940I1k = new C37940I1k();
        I01 i01 = new I01(context, 0);
        i01.A06 = new KR5(i01);
        Resources resources = context.getResources();
        i01.A00 = resources.getDimensionPixelOffset(2132344832);
        i01.A01 = resources.getDimensionPixelOffset(2132344901);
        i01.A02 = resources.getDimensionPixelOffset(C01882._name_removed__res_0x7f190004);
        i01.A04 = AnonymousClass001.A09();
        i01.A0I.setBackgroundResource(0);
        i01.A0F(" ");
        if (((C42019Jtv) i01).A00 != 0.0f) {
            ((C42019Jtv) i01).A00 = 0.0f;
        }
        if (i01.A07) {
            i01.A0H(false);
        }
        i01.A0Q = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c37940I1k.A00 = i01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (AbstractC42311tU.A01()) {
            A01(callerContext, this, j6u, c37940I1k);
            return c37940I1k;
        }
        AnonymousClass001.A09().post(new RunnableC43091KXn(callerContext, this, j6u, c37940I1k));
        return c37940I1k;
    }

    public final void A03(int i) {
        J6U j6u = this.A00;
        j6u.A07 = j6u.A01.getString(i);
        j6u.A02.A0F = true;
    }

    public final void A04(EnumC39933IxG enumC39933IxG) {
        if (enumC39933IxG != null) {
            this.A00.A04 = enumC39933IxG;
        }
    }

    public final void A05(Integer num) {
        if (num != null) {
            this.A00.A00 = AbstractC40401JCs.A00(num);
        }
    }

    public final void A06(boolean z) {
        this.A00.A09 = z;
    }
}
