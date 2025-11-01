package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.channelimageediting.model.EmojiGradientModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.BmY, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24857BmY extends C1H4 {
    public int A00;
    public int A01;
    public FbUserSession A02;
    public InterfaceC30160EAu A03;
    public CJL A04;
    public E7M A05;
    public E6N A06;
    public C27109Cp0 A07;
    public C209289xI A08;
    public MigColorScheme A09;
    public InterfaceC36401HRb A0A;
    public InterfaceC78183kB A0B;
    public ImmutableList A0C;
    public ImmutableList A0D;
    public String A0E;
    public boolean A0F;
    public boolean A0G;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x01df  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        Integer num;
        C1GB c1gbA0g;
        int iAw9;
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        FbUserSession fbUserSession = this.A02;
        MigColorScheme migColorScheme = this.A09;
        C41681s6 c41681s6 = c2h4A0V.A00;
        Context context = c41681s6.A0C;
        boolean zA1P = AnonymousClass001.A1P(AbstractC22358AkJ.A04(context), 2);
        CJL cjl = this.A04;
        String str = this.A0E;
        ImmutableList immutableList = this.A0D;
        E6N e6n = this.A06;
        C26787CjY c26787CjY = new C26787CjY(this);
        InterfaceC78183kB interfaceC78183kB = this.A0B;
        C27109Cp0 c27109Cp0 = this.A07;
        EmojiGradientModel emojiGradientModel = c27109Cp0.A00;
        E7M e7m = this.A05;
        C24750yX.A0G(fbUserSession, 1);
        C18O.A1M(migColorScheme, 2, cjl);
        AbstractC22360AkL.A1P(immutableList, e6n);
        C24750yX.A0G(e7m, 11);
        C25232Bsj c25232Bsj = new C25232Bsj();
        c25232Bsj.A00 = fbUserSession;
        c25232Bsj.A06 = migColorScheme;
        c25232Bsj.A0A = zA1P;
        c25232Bsj.A02 = cjl;
        c25232Bsj.A09 = str;
        c25232Bsj.A08 = immutableList;
        c25232Bsj.A04 = e6n;
        c25232Bsj.A01 = c26787CjY;
        c25232Bsj.A07 = interfaceC78183kB;
        c25232Bsj.A05 = emojiGradientModel;
        c25232Bsj.A03 = e7m;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c25232Bsj);
        if (this.A0G) {
            C120685mW c120685mW = new C120685mW();
            c120685mW.A03(AbstractC480029j.A08(c2h4A0V, 2132019869));
            c120685mW.A03(AbstractC480029j.A08(c2h4A0V, 2132019867));
            ImmutableList immutableListA00 = c120685mW.A00();
            int i = this.A00;
            EnumC120715ma enumC120715ma = EnumC120715ma.A03;
            DST dst = new DST(this, 1);
            C29Y c29y = C29X.A02;
            num = C0RG.A0C;
            c2h4A0V.A00(new C120725mb(null, AbstractC22360AkL.A0U(null, num, 1), EnumC44251wz.A04, null, migColorScheme, enumC120715ma, dst, immutableListA00, i, true, false, false));
            if (i != 0) {
                if (i == 1) {
                    EnumC25949CKv enumC25949CKv = EnumC25949CKv.WRAP;
                    EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
                    C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
                    C4GG c4ggA0e = C18N.A0e(this.A0C);
                    while (c4ggA0e.hasNext()) {
                        ImmutableList immutableList2 = (ImmutableList) c4ggA0e.next();
                        C24750yX.A0F(immutableList2);
                        C29X c29xA0W = AbstractC22360AkL.A0W(AbstractC22362AkN.A0P(null, 15.0d, 0), new C29971E3m(27, immutableList2, this), 2);
                        Number number = (Number) immutableList2.get(0);
                        int iBHB = migColorScheme.BHB();
                        if (number == null || number.intValue() != iBHB) {
                            iAw9 = 0;
                        } else {
                            Number number2 = (Number) immutableList2.get(1);
                            int iBHB2 = migColorScheme.BHB();
                            if (number2 != null && number2.intValue() == iBHB2) {
                                iAw9 = migColorScheme.Aw9();
                            }
                        }
                        c2h4A0V2.A00(new C25043BpY(fbUserSession, c29xA0W, migColorScheme, immutableList2, null, 65.0f, iAw9));
                    }
                    c1gbA0g = C2H5.A0g(c41681s6, c2h4A0V2, null, null, null, null, enumC49622Gn, enumC25949CKv, false);
                }
                C26T c26tA03 = C2H5.A03(c41681s6A0N, c2h4A0V);
                C29X c29xA0Q = AbstractC165637oT.A0Q(null, C0RG.A00, migColorScheme.BHB(), 2);
                C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s6A0N);
                C41681s6 c41681s62 = c2h4A0V3.A00;
                C93934aX c93934aXA0X = AbstractC22355AkG.A0X(c41681s62, false);
                c93934aXA0X.A2T(migColorScheme);
                c93934aXA0X.A2S(this.A01);
                c93934aXA0X.A2P();
                DBA dbaA00 = DBA.A00();
                DBA.A06(dbaA00, c2h4A0V3, 2132019873);
                dbaA00.A05 = this.A0F;
                dbaA00.A02 = migColorScheme;
                DBA.A05(c93934aXA0X, dbaA00, this, 36);
                AbstractC22361AkM.A1I(c2h4A0V3, c93934aXA0X, this.A0A, false);
                C29X c29xA0R = AbstractC165637oT.A0R(AbstractC22361AkM.A0I(null), num, 2, true);
                C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s62);
                C22826AsK c22826AsKA05 = C22827AsL.A05(c2h4A0V4.A00);
                c22826AsKA05.A2S(true);
                c22826AsKA05.A2R(c26tA03);
                AbstractC165627oS.A1I(c22826AsKA05.A2N(), c41681s62, c2h4A0V4, c2h4A0V3, c29xA0R);
                return C2H5.A0F(c41681s6A0N, c2h4A0V3, c29xA0Q);
            }
            C24066BZn c24066BZnA05 = C25481BxJ.A05(c41681s6);
            c24066BZnA05.A2O(fbUserSession);
            c24066BZnA05.A2Q(migColorScheme);
            c24066BZnA05.A0J();
            c24066BZnA05.A0E();
            ((AbstractC88894Cm) c24066BZnA05).A00.A0J().A0B(20.0f);
            c24066BZnA05.A01.A0F = AbstractC93754aD.A1U(AbstractC22358AkJ.A04(context), 2);
            c24066BZnA05.A2R(this.A08.A00(fbUserSession, C18N.A0c()));
            c24066BZnA05.A2P(new DMA(this, 0));
            c1gbA0g = C24066BZn.A06(c24066BZnA05);
            C24750yX.A0C(c1gbA0g);
        } else {
            EnumC25949CKv enumC25949CKv2 = EnumC25949CKv.WRAP;
            EnumC49622Gn enumC49622Gn2 = EnumC49622Gn.CENTER;
            C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s6);
            int iA04 = AbstractC93754aD.A0O().A04(EnumC34131dQ.A35);
            C41681s6 c41681s63 = c2h4A0V5.A00;
            C49312Fh c49312FhA05 = C49302Fg.A05(c41681s63, 0);
            c49312FhA05.A2R(iA04);
            c49312FhA05.A0k(2.0f);
            c49312FhA05.A0R();
            c49312FhA05.A0G();
            C49302Fg c49302FgA2N = c49312FhA05.A2N();
            ImmutableList immutableListM412of = ImmutableList.m412of((Object) (-1118482), (Object) (-1118482));
            C24750yX.A0C(immutableListM412of);
            C29Y c29y2 = C29X.A02;
            long jA03 = AbstractC22363AkO.A03();
            Integer num2 = C0RG.A08;
            C25043BpY c25043BpY = new C25043BpY(fbUserSession, C61682qx.A00(null, num2, 0, jA03), migColorScheme, immutableListM412of, null, 65.0f, 0);
            num = C0RG.A0C;
            C29X c29xA0d = AbstractC22362AkN.A0d(C61672qw.A00(null, num, 0.0f, 1), c2h4A0V5, 2132019868, 0);
            C29961E3c c29961E3cA00 = C29961E3c.A00(this, 31);
            Integer num3 = C0RG.A1G;
            C29X c29xA01 = C61692qy.A01(c29xA0d, num3, c29961E3cA00, 2);
            C2H4 c2h4A0O = AbstractC22360AkL.A0O(c25043BpY, c41681s63);
            c2h4A0O.A00(c49302FgA2N);
            c2h4A0V5.A00(C2H5.A0g(c41681s63, c2h4A0O, c29xA01, null, null, null, enumC49622Gn2, enumC25949CKv2, false));
            ImmutableList immutableList3 = c27109Cp0.A01;
            ArrayList<EmojiGradientModel> arrayListA0t = AnonymousClass001.A0t();
            Iterator<E> it = immutableList3.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof EmojiGradientModel) {
                    arrayListA0t.add(next);
                }
            }
            for (EmojiGradientModel emojiGradientModel2 : arrayListA0t) {
                c2h4A0V5.A00(new C25043BpY(fbUserSession, C61692qy.A01(C61682qx.A00(null, num2, 0, jA03), num3, new C29971E3m(28, emojiGradientModel2, this), 2), migColorScheme, emojiGradientModel2.integerGradientColors, emojiGradientModel2.emoji, 65.0f, 0));
            }
            c1gbA0g = C2H5.A0g(c41681s6, c2h4A0V5, null, null, null, null, enumC49622Gn2, enumC25949CKv2, false);
        }
        c2h4A0V.A00(c1gbA0g);
        C26T c26tA032 = C2H5.A03(c41681s6A0N, c2h4A0V);
        C29X c29xA0Q2 = AbstractC165637oT.A0Q(null, C0RG.A00, migColorScheme.BHB(), 2);
        C2H4 c2h4A0V32 = AbstractC165627oS.A0V(c41681s6A0N);
        C41681s6 c41681s622 = c2h4A0V32.A00;
        C93934aX c93934aXA0X2 = AbstractC22355AkG.A0X(c41681s622, false);
        c93934aXA0X2.A2T(migColorScheme);
        c93934aXA0X2.A2S(this.A01);
        c93934aXA0X2.A2P();
        DBA dbaA002 = DBA.A00();
        DBA.A06(dbaA002, c2h4A0V32, 2132019873);
        dbaA002.A05 = this.A0F;
        dbaA002.A02 = migColorScheme;
        DBA.A05(c93934aXA0X2, dbaA002, this, 36);
        AbstractC22361AkM.A1I(c2h4A0V32, c93934aXA0X2, this.A0A, false);
        C29X c29xA0R2 = AbstractC165637oT.A0R(AbstractC22361AkM.A0I(null), num, 2, true);
        C2H4 c2h4A0V42 = AbstractC165627oS.A0V(c41681s622);
        C22826AsK c22826AsKA052 = C22827AsL.A05(c2h4A0V42.A00);
        c22826AsKA052.A2S(true);
        c22826AsKA052.A2R(c26tA032);
        AbstractC165627oS.A1I(c22826AsKA052.A2N(), c41681s622, c2h4A0V42, c2h4A0V32, c29xA0R2);
        return C2H5.A0F(c41681s6A0N, c2h4A0V32, c29xA0Q2);
    }
}
