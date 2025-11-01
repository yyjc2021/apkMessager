package p000X;

import android.content.Context;
import android.text.Html;
import android.text.SpannableString;
import android.text.Spanned;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.Constants;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.DKt */
/* loaded from: classes6.dex */
public final class C28074DKt implements EBL {
    public Long A00;
    public String A01;

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0074, code lost:
    
        if (r17 != false) goto L26;
     */
    @Override // p000X.EBL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C26T AK4(FbUserSession fbUserSession, C41681s6 c41681s6, C57162hE c57162hE, MigColorScheme migColorScheme, String str, boolean z, boolean z2, boolean z3) {
        int i;
        Context context;
        int i2;
        if (z) {
            if (!z2) {
                i = 2132025477;
            }
            i = 2132035677;
        } else {
            i = 2132019864;
        }
        if (z3) {
            context = c41681s6.A0C;
            i2 = 2132035678;
        } else {
            context = c41681s6.A0C;
            i2 = 2132025489;
        }
        String strA0v = AbstractC22353AkE.A0v(context, i2);
        C26u c26uA00 = C26D.A00(c41681s6);
        c26uA00.A0T();
        AbstractC165617oR.A1D(c26uA00, EnumC45451zD.A05);
        C24073BZu c24073BZuA06 = C24073BZu.A06(fbUserSession, c41681s6);
        AbstractC165617oR.A1H(c24073BZuA06, EnumC45451zD.A03);
        c24073BZuA06.A01.A02 = Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET;
        c24073BZuA06.A2X(migColorScheme);
        c24073BZuA06.A2Z(context.getResources().getString(i));
        c24073BZuA06.A2R(3);
        c24073BZuA06.A2Q(3);
        c24073BZuA06.A2W(EnumC25925CJx.A02);
        c24073BZuA06.A2b(true);
        C24073BZu.A09(c24073BZuA06, 200);
        c24073BZuA06.A2V(c41681s6.A0E(C25426BwQ.class, "ChannelEditingLayout", 185501895));
        c24073BZuA06.A2Y(str);
        c24073BZuA06.A01.A0K = strA0v;
        c24073BZuA06.A1m(c57162hE);
        return AbstractC165607oQ.A0X(c26uA00, c24073BZuA06.A2N());
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00aa  */
    @Override // p000X.EBL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C26T ALB(FbUserSession fbUserSession, C41681s6 c41681s6, C27437Cv5 c27437Cv5, MigColorScheme migColorScheme, String str, String str2, String str3, boolean z, boolean z2) {
        SpannableString spannableStringA00;
        Context contextA00 = C41681s6.A00(c41681s6);
        C273418w c273418wA01 = C273318u.A01(contextA00, 82399);
        C273418w c273418wA00 = AbstractC29061Hl.A00(contextA00, fbUserSession, 67855);
        Long l = this.A00;
        if (l != null) {
            if (!((C52712Wn) C273418w.A0D(c273418wA00)).A00(0, l.longValue())) {
                C273418w.A0G(c273418wA01);
                String str4 = this.A01;
                C273418w c273418wA0S = AbstractC22354AkF.A0S();
                String string = (!z2 || str3 == null) ? contextA00.getString(2132025491) : C18O.A0f(contextA00, str3, 2132025487);
                if (string == null) {
                    string = "";
                }
                Spanned spannedFromHtml = Html.fromHtml(string);
                C24750yX.A0C(spannedFromHtml);
                String strA0t = C18N.A0t(contextA00, 2132025490);
                C0DK c0dkA0H = AbstractC165637oT.A0H(contextA00);
                AbstractC165617oR.A15(c0dkA0H, spannedFromHtml, migColorScheme, 18);
                c0dkA0H.A06(new C23035Avo(l, c27437Cv5, c273418wA0S, str4, 0), "[[link]]", strA0t, 18);
                spannableStringA00 = c0dkA0H.A00();
            } else {
                spannableStringA00 = null;
            }
        }
        C26u c26uA0X = AbstractC22354AkF.A0X(c41681s6);
        AbstractC93744aC.A1E(c26uA0X, EnumC45451zD.A03);
        C89744Gn c89744GnA0E = c41681s6.A0E(C25426BwQ.class, "ChannelEditingLayout", 1620391348);
        int i = z ? 134217728 : 6;
        C24750yX.A0G(fbUserSession, 1);
        C25065Bpu c25065Bpu = new C25065Bpu();
        c25065Bpu.A01 = fbUserSession;
        c25065Bpu.A02 = c41681s6;
        c25065Bpu.A04 = migColorScheme;
        c25065Bpu.A03 = c89744GnA0E;
        c25065Bpu.A07 = str;
        c25065Bpu.A06 = str2;
        c25065Bpu.A00 = i;
        c25065Bpu.A05 = spannableStringA00;
        return AbstractC165617oR.A0G(c26uA0X, c25065Bpu);
    }
}
