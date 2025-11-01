package p000X;

import android.graphics.Typeface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.stickers.model.Sticker;
import java.util.BitSet;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bsa */
/* loaded from: classes6.dex */
public final class C25223Bsa extends C1H4 {
    public static final long A0E = AbstractC165617oR.A06();
    public int A00;
    public int A01;
    public C4If A02;
    public C120855mo A03;
    public InterfaceC22548AnS A04;
    public InterfaceC30112E8y A05;
    public C27070CoN A06;
    public String A07;
    public List A08;
    public List A09;
    public Function0 A0A;
    public Function2 A0B;
    public boolean A0C;
    public boolean A0D;

    public static final AnonymousClass271 A05(C479229a c479229a, C25223Bsa c25223Bsa) {
        C41681s6 c41681s6 = c479229a.A06;
        int i = ((AbstractC22358AkJ.A0J(c41681s6).widthPixels - 32) - 20) / 2;
        C29Y c29y = C29X.A02;
        long jA07 = AbstractC165617oR.A07(i);
        C29X c29xA0Q = AbstractC22361AkM.A0Q(C0RG.A00, 0, jA07);
        Integer num = C0RG.A0C;
        C29X c29xA00 = C61682qx.A00(c29xA0Q, num, 0, jA07);
        long j = A0E;
        C29X c29xA002 = C61682qx.A00(c29xA00, C0RG.A07, 0, j);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        float fA05 = AbstractC165637oT.A05(c2h4A0V, 8.0d);
        InterfaceC22548AnS interfaceC22548AnS = c25223Bsa.A04;
        C64X c64x = new C64X(fA05, interfaceC22548AnS.CsH(num));
        int iA02 = i - AbstractC165617oR.A02(c2h4A0V, j);
        int iCsH = interfaceC22548AnS.CsH(C0RG.A0Q);
        C24448Bfx c24448Bfx = new C24448Bfx();
        c24448Bfx.A02 = iA02;
        c24448Bfx.A03 = c64x;
        c24448Bfx.A00 = 24.0f;
        c24448Bfx.A01 = iCsH;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC165617oR.A0J(c24448Bfx, c41681s6, c2h4A0V, c29xA002);
    }

    public static final C2Q6 A06(FbUserSession fbUserSession, C479229a c479229a, Sticker sticker, C25223Bsa c25223Bsa, int i) {
        C2Q5 c2q5A0X = AbstractC22352AkD.A0X();
        BZS bzsA05 = C25482BxK.A05(c479229a.A06);
        bzsA05.A2Q(fbUserSession);
        bzsA05.A2P(i);
        bzsA05.A2R(sticker);
        bzsA05.A27(sticker);
        bzsA05.A01.A0G = true;
        C29Y c29y = C29X.A02;
        AbstractC22360AkL.A1D(bzsA05, C61692qy.A01(C61692qy.A01(AbstractC22361AkM.A0Q(C0RG.A0C, 0, Double.doubleToRawLongBits(c25223Bsa.A0D ? AbstractC480329m.A01(c479229a).A00(((AbstractC22358AkJ.A0J(r7).widthPixels - 32) - 20) / 2) : 140.0d)), C0RG.A1G, new C22393Akt(47, sticker, c25223Bsa), 2), C0RG.A03, new C22563Ani(i, 23, c25223Bsa, sticker), 2), C0RG.A0Y, new C22563Ani(i, 24, c25223Bsa, sticker));
        bzsA05.A10(0.0f);
        bzsA05.A11(0.0f);
        bzsA05.A01.A0C = COR.A0G;
        return AbstractC22354AkF.A0d(bzsA05.A2N(), c2q5A0X);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c120995n2;
        int i;
        C29X c29xA0W;
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c41681s6.A0C);
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A01, 1.0f, 1));
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (this.A0D) {
            C120855mo c120855mo = this.A03;
            C2H6 c2h6A0f = AbstractC22352AkD.A0f(AbstractC165617oR.A06());
            long jA04 = AbstractC165617oR.A04();
            C4FK c4fk = C120885mr.A0S;
            C41681s6 c41681s62 = c2h4A0V.A00;
            AnonymousClass050 anonymousClass050 = c41681s62.A03.A01;
            C77983jn c77983jn = anonymousClass050.A02;
            boolean z = anonymousClass050.A0Y;
            C120895ms c120895ms = new C120895ms(c41681s62);
            C120895ms.A04(c120895ms, AbstractC12100Xa.A11(this.A09), E31.A00, new C22608AoS(37, c479229a, this, fbUserSessionA0G));
            c120995n2 = new C120995n2(c4fk, null, null, null, null, null, null, AnonymousClass657.A02(c41681s62, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), z), c120895ms.A01, c120855mo, null, c2h6A0f, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
        } else {
            long jA06 = AbstractC165617oR.A06();
            C29X c29xA00 = C61682qx.A00(C61682qx.A00(AbstractC165637oT.A0K(null, AbstractC22353AkE.A0l(0, AbstractC22356AkH.A05()), 0, AbstractC165627oS.A0G()), C0RG.A04, 0, jA06), C0RG.A05, 0, jA06);
            C41681s6 c41681s63 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s63);
            String strA08 = AbstractC480029j.A08(c2h4A0V2, 2132023125);
            long jA0C = AbstractC165627oS.A0C();
            if (this.A0C) {
                i = this.A00;
                c29xA0W = null;
            } else {
                i = this.A01;
                c29xA0W = AbstractC22360AkL.A0W(null, new C187238rR(this, 39), 2);
            }
            Typeface typeface = Typeface.DEFAULT;
            long jA042 = AbstractC165617oR.A04();
            C2IM c2imA0Y = AbstractC165637oT.A0Y(c2h4A0V2.A00, strA08, 0, i);
            AbstractC165637oT.A1D(c2h4A0V2, c2imA0Y, 1, jA0C);
            AbstractC165647oU.A0r(typeface, c2h4A0V2, c2imA0Y, jA042);
            AbstractC165637oT.A1G(c2imA0Y, null, false);
            c2imA0Y.A2T();
            c2imA0Y.A33(null);
            AbstractC22361AkM.A1M(c2h4A0V2, c2imA0Y, jA042);
            c2imA0Y.A2Z(0.0f);
            AbstractC165637oT.A1I(c2imA0Y, false);
            AbstractC165637oT.A14(null, c2h4A0V2, c29xA0W, c2imA0Y);
            c2h4A0V.A00(C2H5.A0e(c41681s63, c2h4A0V2, c29xA00));
            BZ0 bz0A05 = C25485BxN.A05(c41681s63);
            C25485BxN c25485BxN = bz0A05.A01;
            c25485BxN.A05 = fbUserSessionA0G;
            BitSet bitSet = bz0A05.A02;
            bitSet.set(1);
            InterfaceC30112E8y interfaceC30112E8y = this.A05;
            c25485BxN.A0H = interfaceC30112E8y;
            bitSet.set(0);
            c25485BxN.A0I = null;
            bitSet.set(2);
            c25485BxN.A0J = this.A07;
            bitSet.set(3);
            bz0A05.A2O(C01882._name_removed__res_0x7f1900d7);
            bz0A05.A01.A01 = C01882._name_removed__res_0x7f190019;
            bz0A05.A01.A0A = AbstractC22358AkJ.A0T(this, 71);
            bz0A05.A01.A09 = AbstractC22358AkJ.A0T(this, 72);
            bz0A05.A01.A0D = AbstractC165607oQ.A0b(new C22394Aku(30, fbUserSessionA0G, this, c479229a));
            bz0A05.A02.set(5);
            InterfaceC22548AnS interfaceC22548AnS = this.A04;
            int iCsH = interfaceC22548AnS.CsH(C0RG.A0C);
            int iCsH2 = interfaceC22548AnS.CsH(C0RG.A0Q);
            C24750yX.A0K(interfaceC30112E8y, "null cannot be cast to non-null type com.facebook.xapp.messaging.sticker.search.msys.MsysStickerSearchLoader");
            C24964BoH c24964BoH = new C24964BoH(iCsH, iCsH2, 2, ((C71L) interfaceC30112E8y).A05.size() / 2);
            bz0A05.A01.A08 = c24964BoH.makeShallowCopy();
            C24093BaE c24093BaE = new C24093BaE();
            c24093BaE.A00 = interfaceC22548AnS;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            bz0A05.A01.A07 = c24093BaE.makeShallowCopy();
            C24093BaE c24093BaE2 = new C24093BaE();
            c24093BaE2.A00 = interfaceC22548AnS;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            bz0A05.A01.A06 = c24093BaE2.makeShallowCopy();
            C59F c59f = new C59F();
            c59f.A01 = 2;
            c59f.A02 = 1;
            c59f.A0A = false;
            C59H c59hACS = c59f.ACS();
            C25485BxN c25485BxN2 = bz0A05.A01;
            c25485BxN2.A0F = c59hACS;
            C23185Ayd c23185Ayd = new C23185Ayd();
            c23185Ayd.A00 = 10;
            c23185Ayd.A01 = true;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c25485BxN2.A04 = c23185Ayd;
            bz0A05.A10(0.0f);
            C25485BxN c25485BxN3 = bz0A05.A01;
            c25485BxN3.A0O = true;
            c25485BxN3.A0M = true;
            c25485BxN3.A0P = true;
            c25485BxN3.A0E = this.A02;
            AbstractC165617oR.A1K(bz0A05, bz0A05.A02, bz0A05.A03);
            c120995n2 = bz0A05.A01;
        }
        return AbstractC165607oQ.A0Y(c120995n2, c41681s6, c2h4A0V, c29xA0d);
    }
}
