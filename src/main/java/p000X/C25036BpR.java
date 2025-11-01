package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BpR */
/* loaded from: classes6.dex */
public final class C25036BpR extends C1H4 {
    public static final long A06 = AbstractC165627oS.A0H();
    public FbUserSession A00;
    public C45761zk A01;
    public C22485AmP A02;
    public C22711AqC A03;
    public HighlightsFeedContent A04;
    public MigColorScheme A05;

    /* JADX WARN: Removed duplicated region for block: B:101:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0109 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0199 A[PHI: r2
      0x0199: PHI (r2v14 java.lang.String) = (r2v1 java.lang.String), (r2v4 java.lang.String), (r2v21 java.lang.String) binds: [B:151:0x0197, B:149:0x0193, B:128:0x013b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0223  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        C2H9 c2h9A2N;
        String strA0y;
        int i;
        CharSequence charSequenceA00;
        int i2;
        int iA0A;
        C2H9 c2h9A2N2;
        C27404CuR c27404CuR;
        HighlightsFeedContent highlightsFeedContent;
        C2H9 c2h9A2N3;
        C2H4 c2h4A0O;
        EnumC34131dQ enumC34131dQ;
        Long l;
        long j;
        int i3;
        int i4;
        String strA0f;
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        AbstractC272018e.A05(131354);
        FbUserSession fbUserSession = this.A00;
        Context context = c41681s6A0N.A0C;
        int iA04 = AbstractC93754aD.A04(fbUserSession, context, 1);
        HighlightsFeedContent highlightsFeedContent2 = this.A04;
        C2GF c2gfA0E = null;
        if (!AbstractC12100Xa.A15(AbstractC26644ChD.A00, AbstractC27691D0a.A01(Integer.valueOf(highlightsFeedContent2.A01))) || (l = highlightsFeedContent2.A0E) == null) {
            c2h9A2N = null;
        } else {
            long jNow = ((InterfaceC17960lN) C272118f.A01(131160)).now() - l.longValue();
            long j2 = jNow / 86400000;
            if (j2 < 10) {
                if (jNow < 60000) {
                    i4 = 2132034556;
                } else {
                    if (jNow < 3600000) {
                        j = jNow / 60000;
                        i3 = 2132034555;
                    } else if (jNow < 86400000) {
                        j = jNow / 3600000;
                        i3 = 2132034554;
                    } else if (jNow < 172800000) {
                        i4 = 2132034583;
                    } else {
                        j = j2;
                        i3 = 2132034553;
                    }
                    strA0f = C18O.A0f(context, Long.valueOf(j), i3);
                    if (strA0f == null) {
                        C2HE c2heA05 = C2H9.A05(c41681s6A0N, 0);
                        c2heA05.A0L();
                        c2heA05.A2g(1);
                        c2heA05.A2p(this.A05);
                        c2heA05.A2l(C29W.A08);
                        c2heA05.A01.A0E = AbstractC43861wL.A03;
                        c2heA05.A2W();
                        c2heA05.A2q(strA0f);
                        c2heA05.A2V();
                        c2heA05.A2H(true);
                        c2heA05.A2L(strA0f);
                        c2h9A2N = c2heA05.A2N();
                    }
                }
                strA0f = context.getString(i4);
                if (strA0f == null) {
                }
            }
        }
        CLU cluA00 = AbstractC27691D0a.A00(this.A04);
        if (cluA00 != null) {
            switch (cluA00.ordinal()) {
                case 0:
                case 1:
                case 7:
                    enumC34131dQ = EnumC34131dQ.A0J;
                    break;
                case 2:
                    enumC34131dQ = EnumC34131dQ.A1S;
                    break;
                case 5:
                    enumC34131dQ = EnumC34131dQ.A7J;
                    break;
                case 6:
                    enumC34131dQ = EnumC34131dQ.A1J;
                    break;
            }
            C2GG c2ggA05 = C2GF.A05(c41681s6A0N);
            AbstractC165617oR.A16(c2ggA05, enumC34131dQ, this.A01);
            AbstractC22354AkF.A1D(c2ggA05, this.A05);
            c2ggA05.A0h(18.0f);
            c2ggA05.A0g(18.0f);
            c2ggA05.A0e(18.0f);
            c2ggA05.A0c(18.0f);
            c2ggA05.A0t(2.0f);
            c2ggA05.A0L();
            c2gfA0E = AbstractC22352AkD.A0E(c2ggA05);
        }
        FbUserSession fbUserSession2 = this.A00;
        HighlightsFeedContent highlightsFeedContent3 = this.A04;
        int i5 = highlightsFeedContent3.A01;
        CLU cluA01 = AbstractC27691D0a.A01(Integer.valueOf(i5));
        switch (cluA01 == null ? -1 : cluA01.ordinal()) {
            case 0:
            case 1:
                strA0y = "Facebook";
                c27404CuR = AbstractC26642ChB.A00;
                highlightsFeedContent = this.A04;
                charSequenceA00 = strA0y;
                if (c27404CuR.A00(highlightsFeedContent)) {
                    charSequenceA00 = strA0y;
                    if (AbstractC27691D0a.A00(highlightsFeedContent) != CLU.A0N) {
                        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
                        Resources resourcesA0E = AbstractC93754aD.A0E();
                        C0DK c0dkA0H = AbstractC165637oT.A0H(AbstractC480329m.A00(c479229a));
                        c0dkA0H.A03(AbstractC18140lj.A0Y(strA0y.toString(), " ", "\u00a0"));
                        c0dkA0H.A03("\u2060");
                        int iApplyDimension = (int) TypedValue.applyDimension(1, 15.0f, resourcesA0E.getDisplayMetrics());
                        Drawable drawableA0A = c45761zkA0O.A0A(EnumC34131dQ.A0x, this.A05.BMz());
                        drawableA0A.setBounds(0, 0, iApplyDimension, iApplyDimension);
                        AbstractC165617oR.A15(c0dkA0H, "\u00a0", new C36587HZx(drawableA0A, 0), 33);
                        charSequenceA00 = c0dkA0H.A00();
                    }
                }
                C2HE c2heA052 = C2H9.A05(c41681s6A0N, 0);
                c2heA052.A2g(1);
                c2heA052.A2p(this.A05);
                c2heA052.A2R();
                c2heA052.A2l(C29W.A08);
                c2heA052.A01.A0E = AbstractC43861wL.A03;
                c2heA052.A2W();
                c2heA052.A2q(charSequenceA00);
                c2heA052.A2V();
                c2heA052.A2L(charSequenceA00);
                if (i5 == CLU.A0A.value) {
                    AbstractC165617oR.A1S(c2heA052, new C22549AnT(12, fbUserSession2, c479229a, this));
                }
                c2h9A2N2 = c2heA052.A2N();
                C2HE c2heA053 = C2H9.A05(c41681s6A0N, 0);
                c2heA053.A0Z(0.0f);
                c2heA053.A2g(1);
                c2heA053.A2p(this.A05);
                c2heA053.A2R();
                c2heA053.A2l(C29W.A08);
                c2heA053.A01.A0E = AbstractC43861wL.A03;
                c2heA053.A2W();
                c2heA053.A2q(" \u00b7 ");
                c2heA053.A2V();
                c2heA053.A2H(true);
                c2heA053.A2L("");
                c2h9A2N3 = c2heA053.A2N();
                C29Y c29y = C29X.A02;
                C29X c29xA00 = C61682qx.A00(null, C0RG.A0A, 0, A06);
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
                C29X c29xA002 = C61672qw.A00(null, C0RG.A01, 0.0f, 1);
                C41681s6 c41681s6 = c2h4A0V.A00;
                c2h4A0O = AbstractC22360AkL.A0O(c2h9A2N, c41681s6);
                if (c2h9A2N != null && c2gfA0E != null) {
                    c2h4A0O.A00(c2h9A2N3);
                }
                C29X c29xA0W = AbstractC22360AkL.A0W(null, C22383Akj.A0B(c2h4A0O, this, 11), iA04);
                C41681s6 c41681s62 = c2h4A0O.A00;
                AbstractC165627oS.A1H(c2h9A2N2, c41681s62, AbstractC22360AkL.A0O(c2gfA0E, c41681s62), c2h4A0O, c29xA0W);
                return AbstractC165617oR.A0J(C2H5.A0W(c41681s6, c2h4A0O, c29xA002), c41681s6A0N, c2h4A0V, c29xA00);
            case 2:
                int iA0A2 = C18P.A0A(highlightsFeedContent3.A0o);
                if (iA04 <= iA0A2) {
                    if (iA0A2 < 366) {
                        i2 = 2132019197;
                        iA0A = C18P.A0A(highlightsFeedContent3.A0o);
                        strA0y = AbstractC22355AkG.A0t(c479229a, iA0A, i2);
                    }
                    strA0y = highlightsFeedContent3.A0M;
                } else {
                    if (iA0A2 == 1) {
                        i = 2132019200;
                    } else if (iA0A2 == 0) {
                        i = 2132019198;
                    } else if (iA0A2 == -1) {
                        i = 2132019199;
                    } else {
                        if (-365 <= iA0A2) {
                            i2 = 2132019196;
                            iA0A = -C18P.A0A(highlightsFeedContent3.A0o);
                            strA0y = AbstractC22355AkG.A0t(c479229a, iA0A, i2);
                        }
                        strA0y = highlightsFeedContent3.A0M;
                    }
                    strA0y = AbstractC480029j.A08(c479229a, i);
                }
                if (strA0y == null) {
                    charSequenceA00 = null;
                } else {
                    c27404CuR = AbstractC26642ChB.A00;
                    highlightsFeedContent = this.A04;
                    charSequenceA00 = strA0y;
                    if (c27404CuR.A00(highlightsFeedContent)) {
                    }
                }
                C2HE c2heA0522 = C2H9.A05(c41681s6A0N, 0);
                c2heA0522.A2g(1);
                c2heA0522.A2p(this.A05);
                c2heA0522.A2R();
                c2heA0522.A2l(C29W.A08);
                c2heA0522.A01.A0E = AbstractC43861wL.A03;
                c2heA0522.A2W();
                c2heA0522.A2q(charSequenceA00);
                c2heA0522.A2V();
                c2heA0522.A2L(charSequenceA00);
                if (i5 == CLU.A0A.value) {
                }
                c2h9A2N2 = c2heA0522.A2N();
                C2HE c2heA0532 = C2H9.A05(c41681s6A0N, 0);
                c2heA0532.A0Z(0.0f);
                c2heA0532.A2g(1);
                c2heA0532.A2p(this.A05);
                c2heA0532.A2R();
                c2heA0532.A2l(C29W.A08);
                c2heA0532.A01.A0E = AbstractC43861wL.A03;
                c2heA0532.A2W();
                c2heA0532.A2q(" \u00b7 ");
                c2heA0532.A2V();
                c2heA0532.A2H(true);
                c2heA0532.A2L("");
                c2h9A2N3 = c2heA0532.A2N();
                C29Y c29y2 = C29X.A02;
                C29X c29xA003 = C61682qx.A00(null, C0RG.A0A, 0, A06);
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6A0N);
                C29X c29xA0022 = C61672qw.A00(null, C0RG.A01, 0.0f, 1);
                C41681s6 c41681s63 = c2h4A0V2.A00;
                c2h4A0O = AbstractC22360AkL.A0O(c2h9A2N, c41681s63);
                if (c2h9A2N != null) {
                    c2h4A0O.A00(c2h9A2N3);
                }
                C29X c29xA0W2 = AbstractC22360AkL.A0W(null, C22383Akj.A0B(c2h4A0O, this, 11), iA04);
                C41681s6 c41681s622 = c2h4A0O.A00;
                AbstractC165627oS.A1H(c2h9A2N2, c41681s622, AbstractC22360AkL.A0O(c2gfA0E, c41681s622), c2h4A0O, c29xA0W2);
                return AbstractC165617oR.A0J(C2H5.A0W(c41681s63, c2h4A0O, c29xA0022), c41681s6A0N, c2h4A0V2, c29xA003);
            case 3:
            case 4:
            default:
                c2h9A2N2 = null;
                C2HE c2heA05322 = C2H9.A05(c41681s6A0N, 0);
                c2heA05322.A0Z(0.0f);
                c2heA05322.A2g(1);
                c2heA05322.A2p(this.A05);
                c2heA05322.A2R();
                c2heA05322.A2l(C29W.A08);
                c2heA05322.A01.A0E = AbstractC43861wL.A03;
                c2heA05322.A2W();
                c2heA05322.A2q(" \u00b7 ");
                c2heA05322.A2V();
                c2heA05322.A2H(true);
                c2heA05322.A2L("");
                c2h9A2N3 = c2heA05322.A2N();
                C29Y c29y22 = C29X.A02;
                C29X c29xA0032 = C61682qx.A00(null, C0RG.A0A, 0, A06);
                C2H4 c2h4A0V22 = AbstractC165627oS.A0V(c41681s6A0N);
                C29X c29xA00222 = C61672qw.A00(null, C0RG.A01, 0.0f, 1);
                C41681s6 c41681s632 = c2h4A0V22.A00;
                c2h4A0O = AbstractC22360AkL.A0O(c2h9A2N, c41681s632);
                if (c2h9A2N != null) {
                }
                C29X c29xA0W22 = AbstractC22360AkL.A0W(null, C22383Akj.A0B(c2h4A0O, this, 11), iA04);
                C41681s6 c41681s6222 = c2h4A0O.A00;
                AbstractC165627oS.A1H(c2h9A2N2, c41681s6222, AbstractC22360AkL.A0O(c2gfA0E, c41681s6222), c2h4A0O, c29xA0W22);
                return AbstractC165617oR.A0J(C2H5.A0W(c41681s632, c2h4A0O, c29xA00222), c41681s6A0N, c2h4A0V22, c29xA0032);
            case 5:
                AbstractC272018e.A05(131354);
                C24750yX.A0G(this.A00, 1);
                C24750yX.A0G(context, iA04);
                Long l2 = this.A04.A0E;
                if (l2 == null) {
                    throw AnonymousClass001.A0O();
                }
                strA0y = AbstractC22354AkF.A0y(AbstractC22358AkJ.A0O(), C0RG.A0l, l2.longValue());
                c27404CuR = AbstractC26642ChB.A00;
                highlightsFeedContent = this.A04;
                charSequenceA00 = strA0y;
                if (c27404CuR.A00(highlightsFeedContent)) {
                }
                C2HE c2heA05222 = C2H9.A05(c41681s6A0N, 0);
                c2heA05222.A2g(1);
                c2heA05222.A2p(this.A05);
                c2heA05222.A2R();
                c2heA05222.A2l(C29W.A08);
                c2heA05222.A01.A0E = AbstractC43861wL.A03;
                c2heA05222.A2W();
                c2heA05222.A2q(charSequenceA00);
                c2heA05222.A2V();
                c2heA05222.A2L(charSequenceA00);
                if (i5 == CLU.A0A.value) {
                }
                c2h9A2N2 = c2heA05222.A2N();
                C2HE c2heA053222 = C2H9.A05(c41681s6A0N, 0);
                c2heA053222.A0Z(0.0f);
                c2heA053222.A2g(1);
                c2heA053222.A2p(this.A05);
                c2heA053222.A2R();
                c2heA053222.A2l(C29W.A08);
                c2heA053222.A01.A0E = AbstractC43861wL.A03;
                c2heA053222.A2W();
                c2heA053222.A2q(" \u00b7 ");
                c2heA053222.A2V();
                c2heA053222.A2H(true);
                c2heA053222.A2L("");
                c2h9A2N3 = c2heA053222.A2N();
                C29Y c29y222 = C29X.A02;
                C29X c29xA00322 = C61682qx.A00(null, C0RG.A0A, 0, A06);
                C2H4 c2h4A0V222 = AbstractC165627oS.A0V(c41681s6A0N);
                C29X c29xA002222 = C61672qw.A00(null, C0RG.A01, 0.0f, 1);
                C41681s6 c41681s6322 = c2h4A0V222.A00;
                c2h4A0O = AbstractC22360AkL.A0O(c2h9A2N, c41681s6322);
                if (c2h9A2N != null) {
                }
                C29X c29xA0W222 = AbstractC22360AkL.A0W(null, C22383Akj.A0B(c2h4A0O, this, 11), iA04);
                C41681s6 c41681s62222 = c2h4A0O.A00;
                AbstractC165627oS.A1H(c2h9A2N2, c41681s62222, AbstractC22360AkL.A0O(c2gfA0E, c41681s62222), c2h4A0O, c29xA0W222);
                return AbstractC165617oR.A0J(C2H5.A0W(c41681s6322, c2h4A0O, c29xA002222), c41681s6A0N, c2h4A0V222, c29xA00322);
            case 6:
                i = 2132019084;
                strA0y = AbstractC480029j.A08(c479229a, i);
                if (strA0y == null) {
                }
                C2HE c2heA052222 = C2H9.A05(c41681s6A0N, 0);
                c2heA052222.A2g(1);
                c2heA052222.A2p(this.A05);
                c2heA052222.A2R();
                c2heA052222.A2l(C29W.A08);
                c2heA052222.A01.A0E = AbstractC43861wL.A03;
                c2heA052222.A2W();
                c2heA052222.A2q(charSequenceA00);
                c2heA052222.A2V();
                c2heA052222.A2L(charSequenceA00);
                if (i5 == CLU.A0A.value) {
                }
                c2h9A2N2 = c2heA052222.A2N();
                C2HE c2heA0532222 = C2H9.A05(c41681s6A0N, 0);
                c2heA0532222.A0Z(0.0f);
                c2heA0532222.A2g(1);
                c2heA0532222.A2p(this.A05);
                c2heA0532222.A2R();
                c2heA0532222.A2l(C29W.A08);
                c2heA0532222.A01.A0E = AbstractC43861wL.A03;
                c2heA0532222.A2W();
                c2heA0532222.A2q(" \u00b7 ");
                c2heA0532222.A2V();
                c2heA0532222.A2H(true);
                c2heA0532222.A2L("");
                c2h9A2N3 = c2heA0532222.A2N();
                C29Y c29y2222 = C29X.A02;
                C29X c29xA003222 = C61682qx.A00(null, C0RG.A0A, 0, A06);
                C2H4 c2h4A0V2222 = AbstractC165627oS.A0V(c41681s6A0N);
                C29X c29xA0022222 = C61672qw.A00(null, C0RG.A01, 0.0f, 1);
                C41681s6 c41681s63222 = c2h4A0V2222.A00;
                c2h4A0O = AbstractC22360AkL.A0O(c2h9A2N, c41681s63222);
                if (c2h9A2N != null) {
                }
                C29X c29xA0W2222 = AbstractC22360AkL.A0W(null, C22383Akj.A0B(c2h4A0O, this, 11), iA04);
                C41681s6 c41681s622222 = c2h4A0O.A00;
                AbstractC165627oS.A1H(c2h9A2N2, c41681s622222, AbstractC22360AkL.A0O(c2gfA0E, c41681s622222), c2h4A0O, c29xA0W2222);
                return AbstractC165617oR.A0J(C2H5.A0W(c41681s63222, c2h4A0O, c29xA0022222), c41681s6A0N, c2h4A0V2222, c29xA003222);
            case 7:
                strA0y = highlightsFeedContent3.A0d;
                if (strA0y == null) {
                }
                C2HE c2heA0522222 = C2H9.A05(c41681s6A0N, 0);
                c2heA0522222.A2g(1);
                c2heA0522222.A2p(this.A05);
                c2heA0522222.A2R();
                c2heA0522222.A2l(C29W.A08);
                c2heA0522222.A01.A0E = AbstractC43861wL.A03;
                c2heA0522222.A2W();
                c2heA0522222.A2q(charSequenceA00);
                c2heA0522222.A2V();
                c2heA0522222.A2L(charSequenceA00);
                if (i5 == CLU.A0A.value) {
                }
                c2h9A2N2 = c2heA0522222.A2N();
                C2HE c2heA05322222 = C2H9.A05(c41681s6A0N, 0);
                c2heA05322222.A0Z(0.0f);
                c2heA05322222.A2g(1);
                c2heA05322222.A2p(this.A05);
                c2heA05322222.A2R();
                c2heA05322222.A2l(C29W.A08);
                c2heA05322222.A01.A0E = AbstractC43861wL.A03;
                c2heA05322222.A2W();
                c2heA05322222.A2q(" \u00b7 ");
                c2heA05322222.A2V();
                c2heA05322222.A2H(true);
                c2heA05322222.A2L("");
                c2h9A2N3 = c2heA05322222.A2N();
                C29Y c29y22222 = C29X.A02;
                C29X c29xA0032222 = C61682qx.A00(null, C0RG.A0A, 0, A06);
                C2H4 c2h4A0V22222 = AbstractC165627oS.A0V(c41681s6A0N);
                C29X c29xA00222222 = C61672qw.A00(null, C0RG.A01, 0.0f, 1);
                C41681s6 c41681s632222 = c2h4A0V22222.A00;
                c2h4A0O = AbstractC22360AkL.A0O(c2h9A2N, c41681s632222);
                if (c2h9A2N != null) {
                }
                C29X c29xA0W22222 = AbstractC22360AkL.A0W(null, C22383Akj.A0B(c2h4A0O, this, 11), iA04);
                C41681s6 c41681s6222222 = c2h4A0O.A00;
                AbstractC165627oS.A1H(c2h9A2N2, c41681s6222222, AbstractC22360AkL.A0O(c2gfA0E, c41681s6222222), c2h4A0O, c29xA0W22222);
                return AbstractC165617oR.A0J(C2H5.A0W(c41681s632222, c2h4A0O, c29xA00222222), c41681s6A0N, c2h4A0V22222, c29xA0032222);
        }
    }
}
