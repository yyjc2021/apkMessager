package p000X;

import android.text.SpannableString;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.BpE, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25023BpE extends C1H4 {
    public FbUserSession A00;
    public ThreadKey A01;
    public C118315hS A02;
    public InterfaceC30126E9m A03;
    public MigColorScheme A04;
    public boolean A05;

    private final AnonymousClass271 A05(EnumC34131dQ enumC34131dQ, InterfaceC881248q interfaceC881248q, String str, String str2) {
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A01;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 1.0f, 1));
        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
        C29X c29xA00 = C61682qx.A00(c29xA0d, C0RG.A0H, 0, C18O.A05(enumC45451zD));
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        MigColorScheme migColorScheme = this.A04;
        EnumC45771zl enumC45771zl = EnumC45771zl.SIZE_32;
        EnumC45781zm enumC45781zm = EnumC45781zm.A0I;
        C29X c29xA01 = C61692qy.A01(null, C0RG.A00, C28u.CENTER, 1);
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A06;
        c2h4A0V.A00(new C4A4(ImageView.ScaleType.CENTER_INSIDE, enumC34131dQ, enumC45771zl, AbstractC22362AkN.A0Q(c29xA01, AbstractC22352AkD.A00(enumC45451zD2), 0), enumC45781zm, migColorScheme, num));
        C29X c29xA0O = AbstractC22362AkN.A0O(null, AbstractC22352AkD.A00(enumC45451zD2), 0);
        C41681s6 c41681s6 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V2.A00;
        C2HE c2heA0h = AbstractC22359AkK.A0h(c41681s62, migColorScheme, str, 0);
        c2heA0h.A2U();
        AbstractC165617oR.A1G(c2heA0h, enumC45451zD);
        c2heA0h.A2X();
        c2heA0h.A2D(true);
        c2heA0h.A2I(true);
        C2HE c2heA0Y = AbstractC22361AkM.A0Y(c41681s62, c2h4A0V2, migColorScheme, c2heA0h, 0);
        c2heA0Y.A2q(str2);
        c2heA0Y.A2V();
        c2heA0Y.A2Z();
        AbstractC165617oR.A1G(c2heA0Y, EnumC45451zD.A04);
        AbstractC165617oR.A1E(c2heA0Y, enumC45451zD2);
        c2heA0Y.A2D(true);
        c2heA0Y.A2I(true);
        AbstractC22361AkM.A1E(c41681s6, c2h4A0V2, c2h4A0V, c29xA0O, c2heA0Y);
        return C2H5.A0Y(c41681s6AgU, c2h4A0V, c29xA00);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C2H4 c2h4;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29418DsJ.A00);
        long jA04 = AbstractC165617oR.A04();
        C29Y c29y = C29X.A02;
        int iBHB = this.A04.BHB();
        Integer num = C0RG.A00;
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, AbstractC165607oQ.A0f(iBHB), 2)), num, C22404Al4.A0B(this, 18));
        Integer num2 = C0RG.A01;
        C29X c29xA0O = AbstractC22361AkM.A0O(AbstractC165637oT.A0R(c29xA0Y, num2, 2, true), num2, 1);
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        C29X c29xA0K = AbstractC22363AkO.A0K(c29xA0O, enumC45451zD, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A04;
        CAZ cazA00 = CAZ.A00(COA.A0P, null);
        boolean zA1X = C18N.A1X(AbstractC165637oT.A0d(), 36318990787885912L);
        int i = 0;
        EnumC25968CLo[] enumC25968CLoArrValues = EnumC25968CLo.values();
        ArrayList<EnumC25968CLo> arrayListA0t = AnonymousClass001.A0t();
        int length = enumC25968CLoArrValues.length;
        if (zA1X) {
            while (i < length) {
                EnumC25968CLo enumC25968CLo = enumC25968CLoArrValues[i];
                if (enumC25968CLo != EnumC25968CLo.A02) {
                    arrayListA0t.add(enumC25968CLo);
                }
                i++;
            }
        } else {
            while (i < length) {
                EnumC25968CLo enumC25968CLo2 = enumC25968CLoArrValues[i];
                if (enumC25968CLo2 != EnumC25968CLo.A03) {
                    arrayListA0t.add(enumC25968CLo2);
                }
                i++;
            }
        }
        C29X c29xA0Q = AbstractC22362AkN.A0Q(null, AbstractC22352AkD.A00(enumC45451zD), 0);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        C41681s6 c41681s64 = c2h4A0V3.A00;
        C2HE c2heA05 = C2H9.A05(c41681s64, 0);
        MigColorScheme migColorScheme2 = this.A04;
        c2heA05.A2p(migColorScheme2);
        AbstractC165607oQ.A1S(c2heA05, c2h4A0V3, 2132019119);
        c2heA05.A2U();
        c2heA05.A2a();
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A06;
        AbstractC165617oR.A1H(c2heA05, enumC45451zD2);
        AbstractC165617oR.A1G(c2heA05, enumC45451zD);
        c2heA05.A2D(true);
        c2heA05.A2I(true);
        C2HE c2heA0Y = AbstractC22361AkM.A0Y(c41681s64, c2h4A0V3, migColorScheme2, c2heA05, 0);
        AbstractC165607oQ.A1S(c2heA0Y, c2h4A0V3, 2132019118);
        c2heA0Y.A2V();
        c2heA0Y.A2c();
        AbstractC165617oR.A1I(c2heA0Y, enumC45451zD2);
        c2heA0Y.A0t(AbstractC165607oQ.A02(EnumC45451zD.A08) + AbstractC165607oQ.A02(enumC45451zD));
        c2heA0Y.A2D(true);
        c2heA0Y.A2I(true);
        AbstractC165627oS.A1G(c2heA0Y.A2N(), c41681s63, c2h4A0V3, c2h4A0V2);
        C29X c29xA0W = AbstractC22360AkL.A0W(null, C22404Al4.A0B(c2jgA00, 17), 2);
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
        C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V4, 0);
        MigColorScheme migColorScheme3 = this.A04;
        c2heA0p.A2p(migColorScheme3);
        AbstractC165607oQ.A1S(c2heA0p, c2h4A0V4, 2132024631);
        c2heA0p.A2U();
        c2heA0p.A2X();
        AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
        AbstractC165617oR.A1J(c2heA0p, enumC45451zD2, anonymousClass277);
        c2heA0p.A2D(true);
        c2heA0p.A2I(true);
        c2heA0p.A1o(C28u.SPACE_BETWEEN);
        AbstractC93744aC.A1H(c2h4A0V4, c2heA0p);
        EnumC34131dQ enumC34131dQ = AbstractC165627oS.A1Y(c2jgA00) ? EnumC34131dQ.A1w : EnumC34131dQ.A1r;
        c2h4A0V4.A00(new C4A4(ImageView.ScaleType.CENTER_INSIDE, enumC34131dQ, EnumC45771zl.SIZE_32, AbstractC22362AkN.A0O(null, AbstractC22352AkD.A00(enumC45451zD2), 0), EnumC45781zm.A0I, migColorScheme3, num2));
        c2h4A0V2.A00(C2H5.A0b(c41681s63, c2h4A0V4, c29xA0W));
        boolean zA1Y = AbstractC165627oS.A1Y(c2jgA00);
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        if (zA1Y) {
            c2h4 = new C2H4(c41681s63, arrayListA0t2);
            c2h4.A00(A05(EnumC34131dQ.A1J, c2h4, AbstractC480029j.A08(c2h4, 2132031382), AbstractC480029j.A08(c2h4, 2132031381)));
            c2h4.A00(A05(EnumC34131dQ.A4S, c2h4, AbstractC480029j.A08(c2h4, 2132021660), AbstractC480029j.A08(c2h4, 2132021659)));
            c2h4.A00(A05(EnumC34131dQ.A3A, c2h4, AbstractC480029j.A08(c2h4, 2132021484), AbstractC480029j.A08(c2h4, 2132021483)));
        } else {
            c2h4 = new C2H4(c41681s63, arrayListA0t2);
        }
        AbstractC22353AkE.A1I(c41681s63, c2h4, c2h4A0V2);
        C0DK c0dkA0H = AbstractC165637oT.A0H(c41681s63.A0C);
        AbstractC22354AkF.A1A(c0dkA0H, c2h4A0V2, 2132021713);
        String strA08 = AbstractC480029j.A08(c2h4A0V2, 2132021726);
        C99o c99o = new C99o("https://www.facebook.com/communitystandards");
        c99o.A02 = false;
        c99o.A03 = false;
        MigColorScheme migColorScheme4 = this.A04;
        SpannableString spannableStringA08 = AbstractC22364AkP.A08(c0dkA0H, migColorScheme4, c99o, strA08);
        C29X c29xA0I = AbstractC22363AkO.A0I(null, enumC45451zD, 0);
        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s63);
        C2HE c2heA0h = AbstractC22359AkK.A0h(c2h4A0V5.A00, migColorScheme4, spannableStringA08, 0);
        c2heA0h.A2V();
        c2heA0h.A2W();
        c2heA0h.A2S();
        AbstractC165617oR.A1J(c2heA0h, enumC45451zD2, anonymousClass277);
        AbstractC165627oS.A1H(c2heA0h.A2N(), c41681s63, c2h4A0V5, c2h4A0V2, c29xA0I);
        for (EnumC25968CLo enumC25968CLo3 : arrayListA0t) {
            MigColorScheme migColorScheme5 = this.A04;
            InterfaceC30126E9m interfaceC30126E9m = this.A03;
            ThreadKey threadKey = this.A01;
            C118315hS c118315hS = this.A02;
            boolean z = this.A05;
            C24750yX.A0G(fbUserSession, 1);
            C24750yX.A0G(migColorScheme5, 2);
            AbstractC22363AkO.A0u(3, enumC25968CLo3, interfaceC30126E9m, threadKey, c118315hS);
            C24689Bjq c24689Bjq = new C24689Bjq();
            c24689Bjq.A00 = fbUserSession;
            c24689Bjq.A05 = migColorScheme5;
            c24689Bjq.A02 = enumC25968CLo3;
            c24689Bjq.A04 = interfaceC30126E9m;
            c24689Bjq.A01 = threadKey;
            c24689Bjq.A03 = c118315hS;
            c24689Bjq.A06 = z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V2.A00(c24689Bjq);
        }
        return new C22828AsM(AbstractC165607oQ.A0Y(new C25014Bp5(null, CJ9.A02, null, new BW6(C2H5.A0F(c41681s62, c2h4A0V2, c29xA0Q), null, null, cazA00, null, null, null, null, 0, null, true, true), migColorScheme, false), c41681s6, c2h4A0V, c29xA0K), null, null, null, null, null, jA04, jA04, false, false, false, false, true, true);
    }
}
