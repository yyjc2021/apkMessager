package p000X;

import android.content.Context;
import android.net.Uri;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.9Nc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196339Nc extends C1H4 {
    public static final CallerContext A08 = CallerContext.A0B("ThreadViewContextBannerLayout");
    public View.OnClickListener A00;
    public View.OnClickListener A01;
    public FbUserSession A02;
    public MigColorScheme A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0116  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        C26T c26tA0Y;
        C2H1 c2h1;
        C2H1 c2h12;
        String str;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A08, zA1b ? 1 : 0, C18O.A05(EnumC45451zD.A05));
        int iAb7 = this.A03.Ab7();
        Integer num = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(c29xA00, num, AbstractC165607oQ.A0f(iAb7), 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C28u c28u = C28u.CENTER;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        String str2 = this.A05;
        if (str2 == null || str2.length() == 0) {
            c26tA0Y = null;
        } else {
            Uri uriA0F = AbstractC93734aB.A0F(str2);
            C29X c29xA012 = C61692qy.A01(C61672qw.A00(null, C0RG.A0C, 0.0f, 1), num, C28u.FLEX_START, 1);
            C41681s6 c41681s63 = c2h4A0V2.A00;
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
            C53E c53eA06 = C53C.A06(c2h4A0V3.A00);
            C53G c53gA0P = AbstractC165627oS.A0P();
            AbstractC165607oQ.A1J(c53gA0P, AbstractC81593qX.A04(C18N.A0F(r2.A0C), AbstractC165607oQ.A02(r15)));
            AbstractC165617oR.A18(c53eA06, c53gA0P);
            c53eA06.A2S(C5LL.A01(uriA0F, null));
            c53eA06.A2T(A08);
            AbstractC165617oR.A1E(c53eA06, EnumC45451zD.A04);
            c53eA06.A0p(48.0f);
            c53eA06.A0a(48.0f);
            c53eA06.A0D();
            c26tA0Y = AbstractC165607oQ.A0Y(c53eA06.A00, c41681s63, c2h4A0V3, c29xA012);
        }
        c2h4A0V2.A00(c26tA0Y);
        C29X c29xA0N = AbstractC165637oT.A0N(null, AbstractC165607oQ.A0q(C0RG.A01, 1.0f, 1), num, c28u, 1);
        C41681s6 c41681s64 = c2h4A0V2.A00;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s64);
        String str3 = this.A07;
        if (str3 == null || str3.length() == 0) {
            c2h1 = null;
        } else {
            c2h1 = new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, null, EnumC49722Gy.A04, C29V.A09, null, C29T.A0C, this.A03, null, str3, null, null, 1.0f, Float.MAX_VALUE, 1, true, zA1b, true, zA1b, zA1b, true, zA1b);
        }
        c2h4A0V4.A00(c2h1);
        String str4 = this.A04;
        String str5 = this.A06;
        View.OnClickListener onClickListener = this.A01;
        if ((str4 == null || str4.length() == 0) && (str5 == null || str5.length() == 0)) {
            c2h12 = null;
        } else {
            EFW efw = (EFW) AbstractC272018e.A05(101105);
            Context context = c2h4A0V4.A00.A0C;
            C24750yX.A0C(context);
            AbstractC30254EFd abstractC30254EFdA01 = efw.A01(context, A8B.A00(onClickListener, 65), this.A03, num);
            if (str4 == null) {
                str4 = "";
            }
            SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(str4);
            SpannableStringBuilder spannableStringBuilderA0A2 = AbstractC165607oQ.A0A(str5 != null ? str5 : "");
            if (str5 != null && str5.length() != 0) {
                AbstractC165607oQ.A1H(spannableStringBuilderA0A2, abstractC30254EFdA01, zA1b ? 1 : 0, AbstractC165627oS.A06(spannableStringBuilderA0A2, new StyleSpan(1), zA1b ? 1 : 0));
                spannableStringBuilderA0A.append((CharSequence) "\u00a0").append((CharSequence) spannableStringBuilderA0A2);
            }
            if (spannableStringBuilderA0A.length() != 0) {
                C29T c29t = C29T.A02;
                C29V c29v = C29V.A0B;
                MigColorScheme migColorScheme = this.A03;
                if (str5 == null || str5.length() == 0) {
                    str = "...";
                } else {
                    EFW efw2 = (EFW) AbstractC272018e.A05(101105);
                    C24750yX.A0C(context);
                    AbstractC30254EFd abstractC30254EFdA012 = efw2.A01(context, A8B.A00(onClickListener, 66), this.A03, num);
                    SpannableStringBuilder spannableStringBuilderA0A3 = AbstractC165607oQ.A0A(AbstractC10760Rg.A0Z("... ", str5));
                    spannableStringBuilderA0A3.setSpan(new StyleSpan(1), 4, spannableStringBuilderA0A3.length(), 33);
                    AbstractC165607oQ.A1H(spannableStringBuilderA0A3, abstractC30254EFdA012, 4, 33);
                    str = spannableStringBuilderA0A3;
                }
                c2h12 = new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, C61682qx.A00(null, C0RG.A0A, zA1b ? 1 : 0, AbstractC165627oS.A0H()), null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, spannableStringBuilderA0A, str, null, 1.0f, Float.MAX_VALUE, 1, true, zA1b, true, zA1b, zA1b, zA1b, zA1b);
            }
        }
        AbstractC165627oS.A1I(c2h12, c41681s64, c2h4A0V4, c2h4A0V2, c29xA0N);
        c2h4A0V2.A00(new C9NO(null, C61692qy.A01(C61672qw.A00(C61692qy.A01(C61682qx.A00(null, C0RG.A09, zA1b ? 1 : 0, C18O.A05(EnumC45451zD.A03)), num, C28u.FLEX_START, 1), C0RG.A0C, 0.0f, 1), C0RG.A1G, new C22439Ald(this.A00, 12), 2), C9YR.A04, this.A03, null, true));
        return AbstractC165607oQ.A0Y(C2H5.A0k(c41681s62, c2h4A0V2, null, c28u, c28u, null), c41681s6, c2h4A0V, c29xA01);
    }
}
