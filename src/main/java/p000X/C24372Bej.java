package p000X;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.TypefaceSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.messaging.highlightstab.model.HighlightsMemberContent;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bej, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24372Bej extends C1H4 {
    public FbUserSession A00;
    public C22485AmP A01;
    public HighlightsFeedContent A02;
    public MigColorScheme A03;

    /* JADX WARN: Removed duplicated region for block: B:37:0x020e A[PHI: r0
      0x020e: PHI (r0v28 java.lang.String) = (r0v27 java.lang.String), (r0v33 java.lang.String) binds: [B:34:0x0207, B:36:0x020c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        String strA09;
        int i;
        Object[] objArr;
        String strA0V;
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H1 c2h1 = null;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        FbUserSession fbUserSession = this.A00;
        HighlightsFeedContent highlightsFeedContent = this.A02;
        int iA0A = (int) (AbstractC93754aD.A0A(highlightsFeedContent.A0E) / 31449600000L);
        C41681s6 c41681s6 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(null, num, 0.0f, 1);
        Integer num2 = C0RG.A0C;
        C29X c29xA002 = C61672qw.A00(c29xA00, num2, 0.0f, 1);
        long jA07 = AbstractC22358AkJ.A07();
        Integer num3 = C0RG.A00;
        C29X c29xA003 = C61682qx.A00(C61682qx.A00(c29xA002, num3, 0, jA07), num2, 0, jA07);
        long jA0G = AbstractC165627oS.A0G();
        C29X c29xA004 = C61682qx.A00(c29xA003, C0RG.A0B, 0, jA0G);
        C41681s6 c41681s62 = c2h4A0V2.A00;
        C2GO c2goA00 = C2GL.A00(c41681s62);
        C79063lu c79063luA0f = AbstractC22354AkF.A0f(fbUserSession, c41681s62);
        C29X c29xA0Q = AbstractC165647oU.A0Q(null, num, num2, 0.0f, 1);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{Color.parseColor("#AA00FF"), Color.parseColor("#0070F6")});
        gradientDrawable.setShape(1);
        C29X c29xA01 = C61692qy.A01(c29xA0Q, num3, gradientDrawable, 2);
        long jA0A = AbstractC22357AkI.A0A();
        AbstractC49322Fi.A00(c79063luA0f, C61682qx.A00(C61682qx.A00(c29xA01, num2, 0, jA0A), num3, 0, jA0A));
        c79063luA0f.A2E(false);
        c79063luA0f.A2L("");
        c79063luA0f.A2S(EnumC34141dR.A3V);
        c79063luA0f.A2Q();
        MigColorScheme migColorScheme = this.A03;
        c79063luA0f.A2Y(migColorScheme);
        c79063luA0f.A2V(EnumC45781zm.A04);
        c2h4A0V2.A00(AbstractC22358AkJ.A0U(c79063luA0f.A2O(), c29xA004, c2goA00));
        String strA0r = AbstractC22360AkL.A0r(AbstractC165607oQ.A09(c41681s62), iA0A, R.plurals._name_removed__res_0x7f12003a);
        C29V c29v = C29V.A09;
        C29T c29t = C29T.A08;
        C29W c29w = C29W.A08;
        C29X c29xA005 = C61672qw.A00(null, num, 1.0f, 1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V2.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA005, c29w, enumC49722Gy, c29v, null, c29t, migColorScheme, null, strA0r, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false));
        C29X c29xA006 = C61682qx.A00(AbstractC165647oU.A0Q(null, num, num2, 0.0f, 1), C0RG.A09, 0, jA0G);
        C2GO c2goA002 = C2GL.A00(c41681s62);
        C22485AmP c22485AmP = this.A01;
        C23916BQt c23916BQt = C23916BQt.A01;
        AbstractC22363AkO.A1U(fbUserSession, migColorScheme, highlightsFeedContent, c22485AmP);
        C24750yX.A0G(c23916BQt, 5);
        C24501Bgo c24501Bgo = new C24501Bgo();
        c24501Bgo.A00 = fbUserSession;
        c24501Bgo.A04 = migColorScheme;
        c24501Bgo.A02 = highlightsFeedContent;
        c24501Bgo.A01 = c22485AmP;
        c24501Bgo.A03 = c23916BQt;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC22359AkK.A1I(AbstractC22358AkJ.A0U(c24501Bgo, c29xA006, c2goA002), c41681s6, c2h4A0V2, c2h4A0V);
        HighlightsFeedContent highlightsFeedContent2 = this.A02;
        String str = highlightsFeedContent2.A0d;
        List list = highlightsFeedContent2.A0k;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if ((str != null && !AbstractC18130li.A0Q(str)) || !list.isEmpty()) {
            int size = list.size();
            int i2 = 0;
            if (size != 1) {
                if (size != 2) {
                    i = 2132022943;
                    objArr = new Object[3];
                    objArr[0] = AbstractC12100Xa.A0b(", ", "", "", AbstractC066207a.A09(0, AbstractC22353AkE.A05(list, 1)), C29873Dzs.A00, -1);
                    objArr[1] = AbstractC480029j.A08(c2h4A0V, 2132022949);
                    strA0V = AbstractC10760Rg.A0V("FPM_MEMBER_", AbstractC22353AkE.A05(list, 1));
                } else {
                    i = 2132022945;
                    objArr = new Object[3];
                    objArr[0] = "FPM_MEMBER_0";
                    objArr[1] = AbstractC480029j.A08(c2h4A0V, 2132022949);
                    strA0V = "FPM_MEMBER_1";
                }
                objArr[2] = strA0V;
                strA09 = AbstractC480029j.A0A(c2h4A0V, objArr, i);
            } else {
                strA09 = AbstractC480029j.A09(c2h4A0V, "FPM_MEMBER_0", 2132022944);
            }
            spannableStringBuilder.append((CharSequence) ((str == null || AbstractC18130li.A0Q(str)) ? AbstractC480029j.A09(c2h4A0V, strA09, 2132022946) : list.isEmpty() ? AbstractC480029j.A09(c2h4A0V, str, 2132022948) : AbstractC22356AkH.A0t(c2h4A0V, strA09, str, 2132022947)));
            ArrayList arrayListA1R = AnonymousClass177.A1R(list);
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    AbstractC16250gj.A1L();
                    throw C0RU.createAndThrow();
                }
                HighlightsMemberContent highlightsMemberContent = (HighlightsMemberContent) obj;
                Integer num4 = highlightsMemberContent.A02;
                if (num4 == null || num4.intValue() != 1) {
                    Typeface typeface = AbstractC26643ChC.A00;
                    Context contextA00 = AbstractC480329m.A00(c2h4A0V);
                    String strA0V2 = AbstractC10760Rg.A0V("FPM_MEMBER_", i2);
                    String str2 = highlightsMemberContent.A08;
                    String str3 = (str2 == null && (str2 = highlightsMemberContent.A05) == null) ? "" : str2;
                    C24750yX.A0G(strA0V2, 2);
                    new C0DK(C18N.A0F(contextA00), spannableStringBuilder).A07(strA0V2, str3);
                } else {
                    Typeface typeface2 = AbstractC26643ChC.A00;
                    Context contextA002 = AbstractC480329m.A00(c2h4A0V);
                    int iB7S = this.A03.B7S();
                    String strA0V3 = AbstractC10760Rg.A0V("FPM_MEMBER_", i2);
                    String str4 = highlightsMemberContent.A08;
                    if (str4 == null) {
                        str4 = highlightsMemberContent.A05;
                        String str5 = str4 != null ? str4 : "";
                        C29678DwX c29678DwX = new C29678DwX(47, this, highlightsMemberContent);
                        C24750yX.A0G(strA0V3, 3);
                        SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(str5);
                        spannableStringBuilderA0A.setSpan(new TypefaceSpan(AbstractC26643ChC.A00), 0, spannableStringBuilderA0A.length(), 33);
                        AbstractC165607oQ.A1H(spannableStringBuilderA0A, new ForegroundColorSpan(iB7S), 0, 33);
                        C23026Avf c23026Avf = new C23026Avf();
                        c23026Avf.A00 = iB7S;
                        c23026Avf.A01 = c29678DwX;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC165607oQ.A1H(spannableStringBuilderA0A, c23026Avf, 0, 33);
                        new C0DK(C18N.A0F(contextA002), spannableStringBuilder).A04(spannableStringBuilderA0A, strA0V3, new Object[0], 33);
                    }
                }
                AbstractC22352AkD.A1X(arrayListA1R);
                i2 = i3;
            }
            c2h1 = new C2H1(alignment, truncateAt, interfaceC90634Ku, null, AbstractC22362AkN.A0K(null, 8.0d, 0), c29w, enumC49722Gy, C29V.A0B, null, C29T.A04, this.A03, null, spannableStringBuilder, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false);
        }
        return AbstractC165617oR.A0H(c2h1, c41681s6A0N, c2h4A0V);
    }
}
