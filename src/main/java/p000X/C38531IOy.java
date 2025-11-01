package p000X;

import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.IOy, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38531IOy extends C1H4 {
    public static final CallerContext A03 = CallerContext.A0B("ThreadsSocialProofComponent");
    public FbUserSession A00;
    public MZH A01;
    public String A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        I89 i89A0w;
        int intValue;
        int i;
        I7A i7aA0w;
        I7A i7aA0w2;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43477Kg6.A00);
        C2JI.A00(c479229a, new C187348rc(0, c479229a, c2jgA00, this), AbstractC22352AkD.A1a());
        C194729Gm c194729Gm = (C194729Gm) c2jgA00.A00();
        if (c194729Gm == null || (i89A0w = c194729Gm.A0w()) == null || (intValue = i89A0w.getIntValue(-1577037612)) == 0) {
            return AbstractC22352AkD.A0P();
        }
        I88 i88 = (I88) AbstractC12100Xa.A0a(i89A0w.A0w(), 0);
        String strA0t = (i88 == null || (i7aA0w2 = i88.A0w()) == null) ? null : i7aA0w2.A0t(1331805594);
        I88 i882 = (I88) AbstractC12100Xa.A0a(i89A0w.A0w(), 1);
        String strA0t2 = (i882 == null || (i7aA0w = i882.A0w()) == null) ? null : i7aA0w.A0t(1331805594);
        String strA0t3 = i89A0w.A0t(-496654502);
        if (strA0t3 == null || strA0t3.length() == 0) {
            boolean zA1X = C18N.A1X(C1CO.A03(), 72339923715886694L);
            if (strA0t == null || strA0t.length() == 0 || ((strA0t2 == null || strA0t2.length() == 0) && !zA1X)) {
                strA0t3 = "";
            } else {
                if (intValue != 1) {
                    if (intValue != 2) {
                        if (strA0t2 != null) {
                            strA0t3 = AbstractC22356AkH.A0t(c479229a, strA0t, strA0t2, 2132033246);
                        } else if (!zA1X) {
                            throw AnonymousClass001.A0O();
                        }
                    }
                    i = 2132033250;
                } else {
                    i = 2132033248;
                }
                strA0t3 = AbstractC480029j.A09(c479229a, strA0t, i);
            }
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG c4ggA0e = C18N.A0e(i89A0w.A0w());
        while (c4ggA0e.hasNext()) {
            String strA0u = AbstractC36438HSt.A0u(((I88) c4ggA0e.next()).A0w(), 1782139044);
            C40128J1s c40128J1s = new C40128J1s();
            c40128J1s.A00 = strA0u;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            builder.add((Object) c40128J1s);
        }
        int iA08 = C18N.A08(C1CO.A03(), 72621398692201049L);
        int iA082 = C18N.A08(C1CO.A03(), 72621398693053022L);
        int i2 = intValue;
        if (intValue > iA082) {
            i2 = iA082;
        }
        C29Y c29y = C29X.A02;
        C29X c29xA0P = AbstractC22362AkN.A0P(null, 12.0d, 0);
        Integer num = C0RG.A00;
        C29X c29xA0P2 = AbstractC165637oT.A0P(c29xA0P, num, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        Integer num2 = iA08 != 32 ? iA08 != 40 ? C0RG.A0C : C0RG.A0Y : C0RG.A0N;
        ImmutableList immutableListA01 = C1C4.A01(builder);
        CallerContext callerContext = A03;
        C24750yX.A0D(callerContext);
        SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(strA0t3);
        String str = strA0t;
        if (strA0t == null) {
            str = "";
        }
        int iA083 = AbstractC18130li.A08(strA0t3, str, 0, false);
        if (iA083 != -1) {
            StyleSpan styleSpan = new StyleSpan(1);
            if (strA0t == null) {
                strA0t = "";
            }
            spannableStringBuilderA0A.setSpan(styleSpan, iA083, strA0t.length() + iA083, -16777216);
        }
        String str2 = strA0t2;
        if (strA0t2 == null) {
            str2 = "";
        }
        int iA084 = AbstractC18130li.A08(strA0t3, str2, 0, false);
        if (iA084 != -1) {
            spannableStringBuilderA0A.setSpan(new StyleSpan(1), iA084, (strA0t2 != null ? strA0t2 : "").length() + iA084, -16777216);
        }
        JW1 jw1 = new JW1(spannableStringBuilderA0A, null);
        C40711JPe c40711JPe = new C40711JPe(strA0t3, new C22477AmH(37, this, i89A0w));
        EnumC41571rt enumC41571rt = EnumC41571rt.A29;
        K69 k69 = new K69();
        k69.A00 = enumC41571rt;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C18O.A1N(num2, 0, num);
        C38500INt c38500INt = new C38500INt();
        c38500INt.A07 = num2;
        c38500INt.A0A = immutableListA01;
        c38500INt.A0B = true;
        c38500INt.A00 = i2;
        c38500INt.A01 = intValue;
        c38500INt.A02 = callerContext;
        c38500INt.A08 = num;
        c38500INt.A05 = jw1;
        c38500INt.A06 = num;
        c38500INt.A09 = num;
        c38500INt.A04 = c40711JPe;
        c38500INt.A03 = k69;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC165607oQ.A0Z(c38500INt, c41681s6, c2h4A0V, c29xA0P2);
    }
}
