package p000X;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.google.common.collect.ImmutableList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.IOz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38532IOz extends C1H4 {
    public static final CallerContext A03 = CallerContext.A0B("ThreadsSocialProofMontageComponent");
    public FbUserSession A00;
    public MZH A01;
    public String A02;

    /* JADX WARN: Removed duplicated region for block: B:100:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x015c A[PHI: r6
      0x015c: PHI (r6v1 java.lang.String) = (r6v0 java.lang.String), (r6v5 java.lang.String), (r6v5 java.lang.String) binds: [B:74:0x0158, B:20:0x006d, B:22:0x0073] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0040  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        I89 i89A0w;
        int intValue;
        String strA0t;
        String strA0t2;
        C03G c03gA0x;
        String strA0t3;
        String strA09;
        int i;
        int iA08;
        int iA082;
        EnumC40083Izx enumC40083Izx;
        I7A i7aA0w;
        I88 i88;
        I7A i7aA0w2;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43478Kg7.A00);
        C2JI.A00(c479229a, new C187348rc(1, c479229a, c2jgA00, this), AbstractC22352AkD.A1a());
        C194729Gm c194729Gm = (C194729Gm) c2jgA00.A00();
        if (c194729Gm != null) {
            i89A0w = c194729Gm.A0w();
            intValue = i89A0w != null ? i89A0w.getIntValue(-1577037612) : 0;
            boolean zA1X = C18N.A1X(C1CO.A03(), 72339923716148841L);
            if (intValue != 0) {
                return AbstractC22352AkD.A0P();
            }
            if (i89A0w == null || (i88 = (I88) AbstractC12100Xa.A0a(i89A0w.A0w(), 0)) == null || (i7aA0w2 = i88.A0w()) == null) {
                strA0t = null;
                if (i89A0w == null) {
                    strA0t2 = null;
                }
                c03gA0x = AbstractC22352AkD.A0x();
                strA0t3 = i89A0w == null ? i89A0w.A0t(-496654502) : null;
                c03gA0x.element = strA0t3;
                if (strA0t3 != null || strA0t3.length() == 0) {
                    if (strA0t != null || strA0t.length() == 0) {
                        strA09 = "";
                    } else {
                        boolean zA1X2 = C18N.A1X(C1CO.A03(), 72339923716279914L);
                        if (intValue == 1) {
                            i = 2132033248;
                            if (zA1X2) {
                                i = 2132033249;
                            }
                        } else if (intValue == 2 || strA0t2 == null) {
                            i = 2132033250;
                            if (zA1X2) {
                                i = 2132033251;
                            }
                        } else if (zA1X2) {
                            i = 2132033247;
                        } else {
                            strA09 = AbstractC22356AkH.A0t(c479229a, strA0t, strA0t2, 2132033246);
                        }
                        strA09 = AbstractC480029j.A09(c479229a, strA0t, i);
                    }
                    c03gA0x.element = strA09;
                }
                ImmutableList.Builder builder = ImmutableList.builder();
                if (i89A0w != null) {
                    List<C0BU> listA0p = AbstractC12100Xa.A0p(AbstractC12100Xa.A11(i89A0w.A0w()), zA1X ? 5 : 4);
                    if (listA0p != null) {
                        for (C0BU c0bu : listA0p) {
                            if (zA1X) {
                                int i2 = c0bu.A00;
                                enumC40083Izx = i2 <= 2 ? EnumC40083Izx.A0E : i2 == 3 ? EnumC40083Izx.A0D : EnumC40083Izx.A0C;
                            } else {
                                enumC40083Izx = EnumC40083Izx.A0D;
                            }
                            String strA0u = AbstractC36438HSt.A0u(((I88) c0bu.A01).A0w(), 1782139044);
                            String str = (String) c03gA0x.element;
                            EnumC39734Iu3 enumC39734Iu3 = EnumC39734Iu3.A02;
                            CallerContext callerContext = A03;
                            C24750yX.A0D(callerContext);
                            builder.add((Object) new IRB(null, callerContext, EnumC41571rt.A29, null, enumC40083Izx, enumC39734Iu3, null, null, strA0u, str, new C22394Aku(8, i89A0w, this, c03gA0x), false));
                        }
                    }
                }
                C28u c28u = C28u.CENTER;
                C29Y c29y = C29X.A02;
                long jA0G = AbstractC165627oS.A0G();
                C29X c29xA00 = C61682qx.A00(null, C0RG.A08, 0, jA0G);
                Integer num = C0RG.A00;
                C29X c29xA002 = C61672qw.A00(c29xA00, num, 100.0f, 0);
                C41681s6 c41681s6 = c479229a.A06;
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
                if (zA1X) {
                    long jA0F = AbstractC165627oS.A0F();
                    Integer num2 = C0RG.A06;
                    C29X c29xA003 = C61672qw.A00(AbstractC165637oT.A0L(null, AbstractC165607oQ.A0s(num2, 0, jA0G), 0, jA0F), num, 100.0f, 0);
                    C41681s6 c41681s62 = c2h4A0V.A00;
                    C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
                    C4GG c4ggA0e = C18N.A0e(builder.build());
                    while (c4ggA0e.hasNext()) {
                        C1GB c1gb = (C1GB) c4ggA0e.next();
                        C29X c29xA004 = C61682qx.A00(null, num2, 0, jA0F);
                        C41681s6 c41681s63 = c2h4A0V2.A00;
                        c2h4A0V2.A00(C2H5.A0a(c41681s63, AbstractC22360AkL.A0O(c1gb, c41681s63), c29xA004));
                    }
                    AbstractC22355AkG.A1J(c41681s62, c2h4A0V2, c2h4A0V, c29xA003);
                } else {
                    ImmutableList immutableListA01 = C1C4.A01(builder);
                    IK4 ik4 = new IK4();
                    ik4.A00 = immutableListA01;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c2h4A0V.A00(ik4);
                }
                EnumC39792Iuz enumC39792Iuz = EnumC39792Iuz.A04;
                String str2 = (String) c03gA0x.element;
                SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(str2);
                String str3 = strA0t;
                if (strA0t == null) {
                    str3 = "";
                }
                iA08 = AbstractC18130li.A08(str2, str3, 0, false);
                if (iA08 != -1) {
                    StyleSpan styleSpan = new StyleSpan(1);
                    if (strA0t == null) {
                        strA0t = "";
                    }
                    spannableStringBuilderA0A.setSpan(styleSpan, iA08, strA0t.length() + iA08, -16777216);
                }
                String str4 = strA0t2;
                if (strA0t2 == null) {
                    str4 = "";
                }
                iA082 = AbstractC18130li.A08(str2, str4, 0, false);
                if (iA082 != -1) {
                    spannableStringBuilderA0A.setSpan(new StyleSpan(1), iA082, (strA0t2 != null ? strA0t2 : "").length() + iA082, -16777216);
                }
                return AbstractC165607oQ.A0Z(new C38564IQf(Layout.Alignment.ALIGN_CENTER, EnumC41571rt.A1X, null, EnumC41571rt.A20, (HTO) HTO.A01(HTO.A00, AbstractC22352AkD.A0f(jA0G)).A0P(c28u), new JW1(spannableStringBuilderA0A, null), null, enumC39792Iuz, EnumC39824IvV.A07, null, null, null, null, false), c41681s6, c2h4A0V, c29xA002);
            }
            strA0t = i7aA0w2.A0t(1331805594);
            I88 i882 = (I88) AbstractC12100Xa.A0a(i89A0w.A0w(), 1);
            if (i882 != null && (i7aA0w = i882.A0w()) != null) {
                strA0t2 = i7aA0w.A0t(1331805594);
            }
            c03gA0x = AbstractC22352AkD.A0x();
            if (i89A0w == null) {
            }
            c03gA0x.element = strA0t3;
            if (strA0t3 != null) {
                if (strA0t != null) {
                    strA09 = "";
                    c03gA0x.element = strA09;
                }
            }
            ImmutableList.Builder builder2 = ImmutableList.builder();
            if (i89A0w != null) {
            }
            C28u c28u2 = C28u.CENTER;
            C29Y c29y2 = C29X.A02;
            long jA0G2 = AbstractC165627oS.A0G();
            C29X c29xA005 = C61682qx.A00(null, C0RG.A08, 0, jA0G2);
            Integer num3 = C0RG.A00;
            C29X c29xA0022 = C61672qw.A00(c29xA005, num3, 100.0f, 0);
            C41681s6 c41681s64 = c479229a.A06;
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s64);
            if (zA1X) {
            }
            EnumC39792Iuz enumC39792Iuz2 = EnumC39792Iuz.A04;
            String str22 = (String) c03gA0x.element;
            SpannableStringBuilder spannableStringBuilderA0A2 = AbstractC165607oQ.A0A(str22);
            String str32 = strA0t;
            if (strA0t == null) {
            }
            iA08 = AbstractC18130li.A08(str22, str32, 0, false);
            if (iA08 != -1) {
            }
            String str42 = strA0t2;
            if (strA0t2 == null) {
            }
            iA082 = AbstractC18130li.A08(str22, str42, 0, false);
            if (iA082 != -1) {
            }
            return AbstractC165607oQ.A0Z(new C38564IQf(Layout.Alignment.ALIGN_CENTER, EnumC41571rt.A1X, null, EnumC41571rt.A20, (HTO) HTO.A01(HTO.A00, AbstractC22352AkD.A0f(jA0G2)).A0P(c28u2), new JW1(spannableStringBuilderA0A2, null), null, enumC39792Iuz2, EnumC39824IvV.A07, null, null, null, null, false), c41681s64, c2h4A0V3, c29xA0022);
        }
        i89A0w = null;
        boolean zA1X3 = C18N.A1X(C1CO.A03(), 72339923716148841L);
        if (intValue != 0) {
        }
    }
}
