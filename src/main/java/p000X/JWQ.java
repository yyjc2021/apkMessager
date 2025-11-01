package p000X;

import android.content.Context;
import android.graphics.Paint;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.LithoView;
import com.facebook.widget.RoundedCornersFrameLayout;

/* loaded from: classes8.dex */
public final class JWQ {
    public static final CallerContext A02 = CallerContext.A0B("MarketplaceBannerBottomSheet");
    public Context A00;
    public DialogC39082Ift A01;

    public void A00(C1GB c1gb, int i) {
        Context context = this.A00;
        AbstractC93744aC.A17(context);
        Context context2 = this.A00;
        LithoView lithoView = new LithoView(context2);
        C41681s6 c41681s6 = lithoView.A0A;
        C62O c62oA0T = AbstractC22353AkE.A0T();
        c62oA0T.setShape(0);
        Context context3 = this.A00;
        EnumC41571rt enumC41571rt = EnumC41571rt.A08;
        C41611rx c41611rx = C41601rw.A02;
        AbstractC36436HSr.A0x(context3, c62oA0T, enumC41571rt, c41611rx);
        c62oA0T.setSize(JCC.A00(context3, 40.0f), JCC.A00(context3, 4.0f));
        c62oA0T.setCornerRadius(JCC.A00(context3, 2.0f));
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        I14 i14A0q = AbstractC42040JuP.A08(c41681s6, 0).A0q(i);
        i14A0q.A04 = EnumC40022Iym.A0G;
        i14A0q.A0o(true);
        C41921Jrm c41921JrmA00 = C41921Jrm.A00();
        c41921JrmA00.A03();
        c41921JrmA00.A01 = 1;
        c41921JrmA00.A05(TextUtils.TruncateAt.END);
        AbstractC42040JuP.A0O(i14A0q, c41921JrmA00);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.VERTICAL;
        EnumC40031Iyv enumC40031Iyv = EnumC40031Iyv.A0v;
        i14A0q.A0s(anonymousClass277, AbstractC41930Jrv.A02(enumC40031Iyv, c41681s6));
        AbstractC42040JuP.A0B(A02, i14A0q, c26uA01);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.HORIZONTAL;
        c26uA01.A1t(anonymousClass2772, 32.0f);
        c26uA01.A1s(anonymousClass2772, AbstractC41930Jrv.A02(enumC40031Iyv, c41681s6));
        c26uA01.A2U();
        C1287564u c1287564uA0K = AbstractC22356AkH.A0K(c41681s6, 0);
        AnonymousClass277 anonymousClass2773 = AnonymousClass277.BOTTOM;
        c1287564uA0K.A08(anonymousClass2773, c41611rx.A03(this.A00, EnumC41571rt.A0f));
        c1287564uA0K.A07(anonymousClass2773, 0.5f);
        c26uA01.A1U(c1287564uA0K.A01());
        C26T c26t = c26uA01.A00;
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(c62oA0T, c41681s6, 0);
        c49312FhA0g.A0y(8.0f);
        c49312FhA0g.A0Z(0.0f);
        c26uA012.A2P(c49312FhA0g.A2N());
        c26uA012.A2P(c26t);
        C26T c26tA0X = AbstractC165607oQ.A0X(c26uA012, c1gb);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -2);
        lithoView.setLayoutParams(layoutParams);
        lithoView.A10(c26tA0X);
        AbstractC165617oR.A11(lithoView, c41611rx.A00(context2));
        RoundedCornersFrameLayout roundedCornersFrameLayout = new RoundedCornersFrameLayout(context2);
        float fA00 = JCC.A00(context2, 16.0f);
        roundedCornersFrameLayout.A0U(fA00, fA00, 0.0f, 0.0f);
        int iA00 = c41611rx.A00(context2);
        Paint paint = roundedCornersFrameLayout.A01;
        if (paint != null) {
            paint.setColor(iA00);
        }
        roundedCornersFrameLayout.addView(lithoView, layoutParams);
        DialogC39082Ift dialogC39082Ift = new DialogC39082Ift(context);
        this.A01 = dialogC39082Ift;
        dialogC39082Ift.setContentView(roundedCornersFrameLayout, new ViewGroup.LayoutParams(-1, -2));
        this.A01.show();
    }
}
