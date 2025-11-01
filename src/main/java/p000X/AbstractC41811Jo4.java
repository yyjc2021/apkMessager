package p000X;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbui.widget.slidingviewgroup.SlidingViewGroup;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.resources.p103ui.FbLinearLayout;
import com.facebook.widget.RoundedCornersFrameLayout;

/* renamed from: X.Jo4 */
/* loaded from: classes8.dex */
public abstract class AbstractC41811Jo4 {
    public static final JYR A00(C41681s6 c41681s6) {
        C24750yX.A0G(c41681s6, 0);
        return new JYR(C41966Jsb.A02(c41681s6), c41681s6);
    }

    /* JADX WARN: Code restructure failed: missing block: B:115:0x00e6, code lost:
    
        if (r5 != null) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0069, code lost:
    
        if (r5 != null) goto L92;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final RoundedCornersFrameLayout A01(DialogC39082Ift dialogC39082Ift, C40244J6h c40244J6h) {
        C1GB c1gbA0R;
        AnonymousClass271 anonymousClass271;
        LifecycleOwner lifecycleOwner;
        Paint paint;
        int i;
        C40119J1i c40119J1i;
        AbstractC37931I1b abstractC37931I1b;
        CallerContext callerContext = c40244J6h.A04;
        if (callerContext == null) {
            callerContext = CallerContext.A08;
            C24750yX.A0D(callerContext);
        }
        I0d i0d = c40244J6h.A0E;
        if (i0d == null) {
            c1gbA0R = c40244J6h.A0H;
        } else {
            i0d.A03 = new KR3(dialogC39082Ift);
            c1gbA0R = i0d.A0R(callerContext);
        }
        C40600JKr c40600JKr = c40244J6h.A0D;
        C1GB c1gbA0T = c40244J6h.A0I;
        C1071551n c1071551n = null;
        if (c1gbA0T == null && (c40600JKr == null || (c1gbA0T = c40600JKr.A00.A0T(callerContext)) == null)) {
            c1gbA0T = null;
        }
        C41681s6 c41681s6 = c40244J6h.A0J;
        C40118J1h c40118J1h = c40244J6h.A0C;
        if (c40118J1h == null || (abstractC37931I1b = c40118J1h.A00) == null) {
            anonymousClass271 = null;
        } else {
            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A01.A0z(12.0f);
            AbstractC42040JuP.A0D(callerContext, abstractC37931I1b, anonymousClass273A01);
            anonymousClass271 = anonymousClass273A01.A00;
        }
        C41681s6 c41681s62 = c40244J6h.A0J;
        Context contextA00 = C41681s6.A00(c41681s62);
        FbLinearLayout fbLinearLayout = new FbLinearLayout(contextA00);
        fbLinearLayout.setOrientation(1);
        if (!c40244J6h.A0P && ((c40119J1i = c40244J6h.A0F) == null || !c40119J1i.A00)) {
            C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(new HV6(dialogC39082Ift, 7));
            Context contextA002 = C41681s6.A00(c41681s62);
            C62O c62oA0T = AbstractC22353AkE.A0T();
            c62oA0T.setShape(0);
            c62oA0T.setColor(JCW.A00(EnumC41571rt.A0H, c41681s62));
            c62oA0T.setSize(JCC.A00(contextA002, 40.0f), JCC.A00(contextA002, 4.0f));
            c62oA0T.setCornerRadius(JCC.A00(contextA002, 2.0f));
            C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(c62oA0T, c41681s62, 0);
            c49312FhA0g.A0y(8.0f);
            c49312FhA0g.A0L();
            c49312FhA0g.A2L(c41681s62.A0P(2132021596));
            AbstractC165607oQ.A1M(c49312FhA0g);
            c49312FhA0g.A1a(c49332FjA0b);
            fbLinearLayout.addView(LithoView.A03(c49312FhA0g.A2N(), c41681s62));
        }
        if (c1gbA0T != null) {
            fbLinearLayout.addView(LithoView.A03(c1gbA0T, c41681s62), -1, -2);
        }
        View viewA04 = c40244J6h.A03;
        if (viewA04 == null) {
            if (c1gbA0R != null) {
                ComponentCallbacks2 componentCallbacks2A00 = AbstractC460220k.A00(contextA00);
                AnonymousClass209 anonymousClass209A01 = ComponentTree.A01(c1gbA0R, c41681s62);
                boolean z = componentCallbacks2A00 instanceof LifecycleOwner;
                if (z && (lifecycleOwner = (LifecycleOwner) componentCallbacks2A00) != null) {
                    c1071551n = new C1071551n(lifecycleOwner);
                }
                anonymousClass209A01.A05 = c1071551n;
                anonymousClass209A01.A02 = z ? (LifecycleOwner) componentCallbacks2A00 : null;
                viewA04 = LithoView.A04(c41681s62, anonymousClass209A01.A00());
                if (anonymousClass271 == null) {
                    fbLinearLayout.addView(viewA04);
                }
            }
            RoundedCornersFrameLayout roundedCornersFrameLayout = new RoundedCornersFrameLayout(contextA00);
            EnumC41571rt enumC41571rt = c40244J6h.A0B.usageColor;
            C24750yX.A0G(enumC41571rt, 0);
            int iA00 = JCW.A00(enumC41571rt, c40244J6h.A0J);
            float fA02 = AbstractC36435HSq.A02(contextA00, C41989JtK.A00(EnumC40026Iyq.A06, c40244J6h.A0G.A01));
            roundedCornersFrameLayout.A0U(fA02, fA02, 0.0f, 0.0f);
            paint = roundedCornersFrameLayout.A01;
            if (paint != null) {
                paint.setColor(iA00);
            }
            roundedCornersFrameLayout.A00 = iA00;
            i = c40244J6h.A01;
            if (i == 0) {
                i = -1;
            }
            roundedCornersFrameLayout.addView(fbLinearLayout, new ViewGroup.LayoutParams(-1, i));
            return roundedCornersFrameLayout;
        }
        AbstractC165647oU.A0w(viewA04);
        fbLinearLayout.addView(viewA04, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        viewA04 = LithoView.A03(anonymousClass271, c41681s62);
        fbLinearLayout.addView(viewA04, -1, -2);
        RoundedCornersFrameLayout roundedCornersFrameLayout2 = new RoundedCornersFrameLayout(contextA00);
        EnumC41571rt enumC41571rt2 = c40244J6h.A0B.usageColor;
        C24750yX.A0G(enumC41571rt2, 0);
        int iA002 = JCW.A00(enumC41571rt2, c40244J6h.A0J);
        float fA022 = AbstractC36435HSq.A02(contextA00, C41989JtK.A00(EnumC40026Iyq.A06, c40244J6h.A0G.A01));
        roundedCornersFrameLayout2.A0U(fA022, fA022, 0.0f, 0.0f);
        paint = roundedCornersFrameLayout2.A01;
        if (paint != null) {
        }
        roundedCornersFrameLayout2.A00 = iA002;
        i = c40244J6h.A01;
        if (i == 0) {
        }
        roundedCornersFrameLayout2.addView(fbLinearLayout, new ViewGroup.LayoutParams(-1, i));
        return roundedCornersFrameLayout2;
    }

    public static final void A02(Context context, DialogC39082Ift dialogC39082Ift, C40244J6h c40244J6h) {
        dialogC39082Ift.setContentView(A01(dialogC39082Ift, c40244J6h), new ViewGroup.LayoutParams(-1, -1));
        boolean z = c40244J6h.A0Q;
        EnumC41571rt enumC41571rt = c40244J6h.A0B.usageColor;
        C24750yX.A0G(enumC41571rt, 0);
        dialogC39082Ift.A0E(z, JCW.A00(enumC41571rt, c40244J6h.A0J));
        dialogC39082Ift.A06(JCC.A00(context, 44.0f));
        if (!dialogC39082Ift.isShowing()) {
            dialogC39082Ift.A09(c40244J6h.A09);
            dialogC39082Ift.A08(c40244J6h.A0A);
        }
        SlidingViewGroup slidingViewGroup = dialogC39082Ift.A0C;
        if (slidingViewGroup == null) {
            C24750yX.A0O("slidingViewGroup");
            throw C0RU.createAndThrow();
        }
        slidingViewGroup.A0D = true;
        dialogC39082Ift.A06 = c40244J6h.A05;
        dialogC39082Ift.A07 = c40244J6h.A06;
        dialogC39082Ift.setOnShowListener(c40244J6h.A02);
        dialogC39082Ift.A08 = c40244J6h.A07;
        InterfaceC44423KwR c42375K5d = c40244J6h.A08;
        if (c42375K5d == null) {
            c42375K5d = new C42375K5d(context);
        }
        dialogC39082Ift.A07(c42375K5d);
        dialogC39082Ift.A0H = c40244J6h.A0L;
        dialogC39082Ift.A0I = c40244J6h.A0M;
        dialogC39082Ift.A00 = JCW.A00(EnumC41571rt.A18, c40244J6h.A0J);
        dialogC39082Ift.A0L = c40244J6h.A0R;
        if (c40244J6h.A0F != null) {
            dialogC39082Ift.A0B(true);
            dialogC39082Ift.setCanceledOnTouchOutside(true);
        }
        Window window = dialogC39082Ift.getWindow();
        if (window != null) {
            window.setSoftInputMode(c40244J6h.A00);
            String str = c40244J6h.A0K;
            if (str != null) {
                window.setTitle(str);
            }
        }
        if (c40244J6h.A0N) {
            dialogC39082Ift.A05(0.0f);
            return;
        }
        dialogC39082Ift.A05(0.4f);
        if (dialogC39082Ift.A0M) {
            dialogC39082Ift.A0M = false;
        }
        dialogC39082Ift.A0C(false);
    }
}
