package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.BsF */
/* loaded from: classes6.dex */
public final class C25203BsF extends C1H4 {
    public FbUserSession A00;
    public C22456Alw A01;
    public AbstractC27651CzM A02;
    public AiBotCreationViewModel A03;
    public MigColorScheme A04;
    public Function0 A05;
    public Function1 A06;
    public Function1 A07;
    public Function1 A08;
    public Function1 A09;
    public Function2 A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;

    private final AnonymousClass271 A05(FbUserSession fbUserSession, InterfaceC881248q interfaceC881248q, InterfaceC165347no interfaceC165347no, String str, String str2, Function0 function0) {
        C29Y c29y = C29X.A02;
        C29X c29xA0W = AbstractC22360AkL.A0W(AbstractC165637oT.A0V(C0RG.A01, true, 2), C29967E3i.A00(function0, 12), 2);
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        C41681s6 c41681s6 = c2h4A0V.A00;
        C27650CzL c27650CzL = new C27650CzL();
        c27650CzL.A03(this.A04);
        c27650CzL.A06(str);
        c27650CzL.A05(str2);
        c27650CzL.A07 = CKD.DEFAULT;
        c27650CzL.A02(interfaceC165347no);
        return AbstractC165617oR.A0J(C24063BZk.A06(fbUserSession, c41681s6, new C1087058r(c27650CzL), 0), c41681s6AgU, c2h4A0V, c29xA0W);
    }

    private final AnonymousClass271 A06(InterfaceC881248q interfaceC881248q) {
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0S = AbstractC165637oT.A0S(AbstractC93754aD.A0S(num, 100.0f, 0), num, C28u.CENTER);
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        C24064BZl c24064BZlA05 = C25372BvY.A05(c2h4A0V.A00);
        LightColorScheme.A00();
        C24064BZl.A06(c2h4A0V, c24064BZlA05, this.A04);
        return C2H5.A0Y(c41681s6AgU, c2h4A0V, c29xA0S);
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x018e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0142  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        C93954aZ c93954aZA09;
        C26T c26tA0F;
        C1GB c1gbA03;
        int i;
        String strA0w;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        MigColorScheme migColorScheme = this.A04;
        int iBHB = migColorScheme.BHB();
        Integer num = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, AbstractC165607oQ.A0f(iBHB), 2)), num, 100.0f, zA1b ? 1 : 0);
        Integer num2 = C0RG.A01;
        C29X c29xA002 = C61672qw.A00(c29xA00, num2, 100.0f, zA1b ? 1 : 0);
        long jA04 = AbstractC165617oR.A04();
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        if (this.A0G) {
            int i2 = AbstractC93944aY.A00;
            DBA dbaA01 = DBA.A01(c2h4A0V, 2132018423);
            dbaA01.A02 = migColorScheme;
            DBA.A07(dbaA01, this, 6);
            dbaA01.A05 = this.A02.A0M();
            c93954aZA09 = dbaA01.A09();
        } else {
            c93954aZA09 = null;
        }
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA0f = AbstractC22360AkL.A0f(c41681s62, migColorScheme, zA1b);
        AbstractC22354AkF.A1W(c93934aXA0f, c2h4A0V, 2132018766);
        c93934aXA0f.A2Z(zA1b);
        C28261DSh.A03(c93934aXA0f, this, 6);
        AbstractC22359AkK.A1M(c2h4A0V, c93934aXA0f, c93954aZA09);
        C22456Alw c22456Alw = this.A01;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s63, migColorScheme, zA1b ? 1 : 0);
        AbstractC165607oQ.A1S(c2heA0n, c2h4A0V2, 2132035545);
        c2heA0n.A2b();
        C29V c29v = C29V.A0B;
        c2heA0n.A2n(c29v);
        c2heA0n.A2g(2);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        c2heA0n.A2i(truncateAt);
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        AbstractC165617oR.A1G(c2heA0n, enumC45451zD);
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A03;
        AbstractC165617oR.A1H(c2heA0n, enumC45451zD2);
        C2H4 c2h4A0P = AbstractC22360AkL.A0P(c2heA0n.A2N(), c41681s63, c2h4A0V2);
        C22454Alu c22454Alu = c22456Alw.A04;
        Iterator itA12 = AnonymousClass001.A12((Map) c22454Alu.A00);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            String str = (String) entryA13.getKey();
            EnumC25983CMd enumC25983CMd = (EnumC25983CMd) entryA13.getValue();
            C41681s6 c41681s64 = c2h4A0P.A00;
            int iOrdinal = enumC25983CMd.ordinal();
            if (iOrdinal == 7) {
                i = 2132018764;
                if (this.A0B) {
                    i = 2132018765;
                }
            } else if (iOrdinal != 3) {
                strA0w = "";
                boolean zAreEqual = C24750yX.areEqual(c22454Alu.A06, str);
                C22410AlA c22410AlA = new C22410AlA(str, this, 3);
                C5BP c5bpA00 = AbstractC156247Uk.A00(DFG.A00(c22410AlA, 8), migColorScheme, "", zAreEqual);
                C29X c29xA0W = AbstractC22360AkL.A0W(AbstractC165637oT.A0R(null, num2, 2, true), C29967E3i.A00(c22410AlA, 11), 2);
                C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s64);
                C41681s6 c41681s65 = c2h4A0V3.A00;
                C27650CzL c27650CzL = new C27650CzL();
                c27650CzL.A06(str);
                c27650CzL.A03(migColorScheme);
                c27650CzL.A07 = CKD.DEFAULT;
                c27650CzL.A02(c5bpA00);
                c2h4A0V3.A00(C24063BZk.A06(fbUserSession, c41681s65, new C1087058r(c27650CzL), zA1b ? 1 : 0));
                if (strA0w.length() <= 0) {
                    c2h4A0V3.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, truncateAt, AbstractC43861wL.A03, null, AbstractC165637oT.A0L(null, AbstractC165607oQ.A0r(zA1b ? 1 : 0, AbstractC165617oR.A06()), zA1b ? 1 : 0, AbstractC165627oS.A0B()), null, EnumC49722Gy.A04, c29v, null, C29T.A04, migColorScheme, null, strA0w, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
                }
                AbstractC22354AkF.A1J(c41681s64, c2h4A0V3, c2h4A0P, c29xA0W);
            } else {
                i = 2132018763;
            }
            strA0w = AbstractC22353AkE.A0w(c41681s64, i);
            boolean zAreEqual2 = C24750yX.areEqual(c22454Alu.A06, str);
            C22410AlA c22410AlA2 = new C22410AlA(str, this, 3);
            C5BP c5bpA002 = AbstractC156247Uk.A00(DFG.A00(c22410AlA2, 8), migColorScheme, "", zAreEqual2);
            C29X c29xA0W2 = AbstractC22360AkL.A0W(AbstractC165637oT.A0R(null, num2, 2, true), C29967E3i.A00(c22410AlA2, 11), 2);
            C2H4 c2h4A0V32 = AbstractC165627oS.A0V(c41681s64);
            C41681s6 c41681s652 = c2h4A0V32.A00;
            C27650CzL c27650CzL2 = new C27650CzL();
            c27650CzL2.A06(str);
            c27650CzL2.A03(migColorScheme);
            c27650CzL2.A07 = CKD.DEFAULT;
            c27650CzL2.A02(c5bpA002);
            c2h4A0V32.A00(C24063BZk.A06(fbUserSession, c41681s652, new C1087058r(c27650CzL2), zA1b ? 1 : 0));
            if (strA0w.length() <= 0) {
            }
            AbstractC22354AkF.A1J(c41681s64, c2h4A0V32, c2h4A0P, c29xA0W2);
        }
        AbstractC165627oS.A1G(C2H5.A03(c41681s63, c2h4A0P), c41681s62, c2h4A0V2, c2h4A0V);
        C22454Alu c22454Alu2 = c22456Alw.A04;
        if (C24750yX.areEqual(c22454Alu2.A06, AiBotCreationViewModel.A04(EnumC25983CMd.PUBLIC, (Map) c22454Alu2.A00))) {
            c2h4A0V.A00(A06(c2h4A0V));
            boolean z = this.A0D;
            if (z || this.A0C) {
                C29X c29xA0K = AbstractC22363AkO.A0K(null, EnumC45451zD.A08, zA1b ? 1 : 0);
                C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s62);
                C41681s6 c41681s66 = c2h4A0V4.A00;
                C2HE c2heA0n2 = AbstractC165607oQ.A0n(c41681s66, migColorScheme, zA1b ? 1 : 0);
                AbstractC165607oQ.A1S(c2heA0n2, c2h4A0V4, 2132018291);
                c2heA0n2.A2b();
                c2heA0n2.A2n(c29v);
                c2heA0n2.A2g(2);
                c2heA0n2.A2i(truncateAt);
                AbstractC165617oR.A1G(c2heA0n2, enumC45451zD);
                AbstractC165617oR.A1H(c2heA0n2, enumC45451zD2);
                AbstractC93744aC.A1H(c2h4A0V4, c2heA0n2);
                if (this.A0C) {
                    c2h4A0V4.A00(A05(fbUserSession, c2h4A0V4, D12.A01(migColorScheme, "ai_creator_label", "switch accessory", this.A0B, true), AbstractC480029j.A08(c2h4A0V4, 2132018593), "", C29693Dwm.A02(C29693Dwm.A02(this, 9), 11)));
                    String strA08 = AbstractC480029j.A08(c2h4A0V4, 2132018592);
                    C2HE c2heA0X = AbstractC22364AkP.A0X(c2h4A0V4);
                    c2heA0X.A2p(this.A04);
                    c2heA0X.A2V();
                    c2heA0X.A2q(strA08);
                    c2heA0X.A2W();
                    c2heA0X.A2O(Layout.Alignment.ALIGN_NORMAL);
                    AbstractC165617oR.A1H(c2heA0X, enumC45451zD2);
                    AbstractC165617oR.A1G(c2heA0X, enumC45451zD);
                    c2h4A0V4.A00(c2heA0X.A2N());
                }
                if (z) {
                    String strA082 = AbstractC480029j.A08(c2h4A0V4, 2132030070);
                    boolean z2 = this.A0E;
                    boolean z3 = this.A0F;
                    c2h4A0V4.A00(A05(fbUserSession, c2h4A0V4, D12.A01(migColorScheme, "parody_ai", "switch accessory", z2, !z3), strA082, "", C29693Dwm.A02(C29693Dwm.A02(this, 10), 11)));
                    if (z3) {
                        String strA083 = AbstractC480029j.A08(c2h4A0V4, 2132030074);
                        C2HE c2heA0X2 = AbstractC22364AkP.A0X(c2h4A0V4);
                        c2heA0X2.A2p(this.A04);
                        c2heA0X2.A2V();
                        c2heA0X2.A2q(strA083);
                        c2heA0X2.A2W();
                        c2heA0X2.A2O(Layout.Alignment.ALIGN_NORMAL);
                        AbstractC165617oR.A1H(c2heA0X2, enumC45451zD2);
                        AbstractC165617oR.A1G(c2heA0X2, enumC45451zD);
                        c1gbA03 = c2heA0X2.A2N();
                    } else {
                        String strA084 = AbstractC480029j.A08(c2h4A0V4, 2132030075);
                        String strA085 = AbstractC480029j.A08(c2h4A0V4, 2132030076);
                        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s66);
                        C41681s6 c41681s67 = c2h4A0V5.A00;
                        C2HE c2heA0n3 = AbstractC165607oQ.A0n(c41681s67, migColorScheme, zA1b ? 1 : 0);
                        c2heA0n3.A2n(c29v);
                        c2heA0n3.A2q(strA084);
                        c2heA0n3.A2W();
                        AbstractC165617oR.A1H(c2heA0n3, enumC45451zD2);
                        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                        c2heA0n3.A2O(alignment);
                        C2HE c2heA0Y = AbstractC22361AkM.A0Y(c41681s67, c2h4A0V5, migColorScheme, c2heA0n3, zA1b ? 1 : 0);
                        AbstractC165617oR.A1D(c2heA0Y, enumC45451zD2);
                        c2heA0Y.A2n(c29v);
                        c2heA0Y.A2q(strA085);
                        c2heA0Y.A2W();
                        c2heA0Y.A2O(alignment);
                        AbstractC165617oR.A1H(c2heA0Y, enumC45451zD2);
                        AbstractC165617oR.A1G(c2heA0Y, enumC45451zD);
                        AbstractC93744aC.A1H(c2h4A0V5, c2heA0Y);
                        c1gbA03 = C2H5.A03(c41681s66, c2h4A0V5);
                    }
                    c2h4A0V4.A00(c1gbA03);
                }
                c26tA0F = C2H5.A0F(c41681s62, c2h4A0V4, c29xA0K);
            } else {
                c26tA0F = null;
            }
            c2h4A0V.A00(c26tA0F);
            c2h4A0V.A00(A06(c2h4A0V));
            List<C23949BSm> list = (List) c22454Alu2.A02;
            C29X c29xA0K2 = AbstractC22363AkO.A0K(null, EnumC45451zD.A08, zA1b ? 1 : 0);
            C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s62);
            C41681s6 c41681s68 = c2h4A0V6.A00;
            C2HE c2heA0n4 = AbstractC165607oQ.A0n(c41681s68, migColorScheme, zA1b ? 1 : 0);
            AbstractC165607oQ.A1S(c2heA0n4, c2h4A0V6, 2132035542);
            c2heA0n4.A2b();
            c2heA0n4.A2n(c29v);
            c2heA0n4.A2g(2);
            c2heA0n4.A2i(truncateAt);
            AbstractC165617oR.A1G(c2heA0n4, enumC45451zD);
            AbstractC165617oR.A1H(c2heA0n4, enumC45451zD2);
            C2HE c2heA0Y2 = AbstractC22361AkM.A0Y(c41681s68, c2h4A0V6, migColorScheme, c2heA0n4, zA1b ? 1 : 0);
            AbstractC165607oQ.A1S(c2heA0Y2, c2h4A0V6, 2132035329);
            c2heA0Y2.A2W();
            c2heA0Y2.A2n(c29v);
            c2heA0Y2.A2g(5);
            c2heA0Y2.A2i(truncateAt);
            AbstractC165617oR.A1G(c2heA0Y2, EnumC45451zD.A05);
            AbstractC165617oR.A1H(c2heA0Y2, enumC45451zD2);
            C2H4 c2h4A0P2 = AbstractC22360AkL.A0P(c2heA0Y2.A2N(), c41681s68, c2h4A0V6);
            c2h4A0P2.A00(A05(fbUserSession, c2h4A0P2, null, AbstractC480029j.A08(c2h4A0P2, 2132026099), AbstractC480029j.A08(c2h4A0P2, 2132026100), C29156Do3.A00));
            for (C23949BSm c23949BSm : list) {
                String str2 = c23949BSm.A01;
                String str3 = c23949BSm.A02;
                if (str3 == null) {
                    str3 = "";
                }
                c2h4A0P2.A00(A05(fbUserSession, c2h4A0P2, D12.A01(migColorScheme, str2, "switch accessory", c23949BSm.A03, true), str2, str3, new C22532AnB(42, c23949BSm, this)));
            }
            AbstractC165627oS.A1I(C2H5.A03(c41681s68, c2h4A0P2), c41681s62, c2h4A0V6, c2h4A0V, c29xA0K2);
        }
        return new C22828AsM(C2H5.A03(c41681s6, c2h4A0V), c29xA002, null, null, null, null, jA04, jA04, zA1b, zA1b, zA1b, zA1b, true, true);
    }
}
