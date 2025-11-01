package p000X;

import android.graphics.Typeface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.stickers.model.Sticker;
import java.util.List;

/* renamed from: X.Bdh */
/* loaded from: classes6.dex */
public final class C24308Bdh extends C1H4 {
    public int A00;
    public C4H5 A01;
    public List A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c41681s6.A0C);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(C61682qx.A00(null, C0RG.A1O, 0, AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f19000a)), C0RG.A04, 0, AbstractC480029j.A01(c2h4A0V));
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        String strA0C = AbstractC480329m.A01(c2h4A0V2).A0C(2132033729);
        long jA05 = AbstractC480029j.A05(c2h4A0V2, C01882._name_removed__res_0x7f19002c);
        int i = this.A00;
        C29W c29w = C29W.A08;
        Typeface typeface = Typeface.DEFAULT;
        int i2 = 0;
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c2h4A0V2.A00, strA0C, 0, i);
        c2imA0Y.A2s(AbstractC165617oR.A02(c2h4A0V2, jA05));
        c2imA0Y.A2u(1);
        AbstractC165647oU.A0r(typeface, c2h4A0V2, c2imA0Y, jA04);
        c2imA0Y.A30(c29w);
        AbstractC165647oU.A18(c2imA0Y, false);
        AbstractC165647oU.A17(c2imA0Y, AbstractC165627oS.A07(c2h4A0V2, c2imA0Y, jA04), true, false);
        AbstractC165627oS.A1H(AbstractC165607oQ.A0i(null, c2imA0Y), c41681s62, c2h4A0V2, c2h4A0V, c29xA00);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(-1.0d);
        C29X c29xA0g = AbstractC22362AkN.A0g(null, C0RG.A0C, true);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        for (Object obj : this.A02) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            Sticker sticker = (Sticker) obj;
            BZS bzsA05 = C25482BxK.A05(c2h4A0V3.A00);
            bzsA05.A2Q(fbUserSessionA0G);
            bzsA05.A2R(sticker);
            bzsA05.A27(sticker);
            bzsA05.A01.A0G = true;
            C49332Fj c49332FjA00 = C22405Al5.A00(this, 35);
            C25482BxK c25482BxK = bzsA05.A01;
            c25482BxK.A08 = c49332FjA00;
            c25482BxK.A0C = COR.A0C;
            bzsA05.A2P(i2);
            bzsA05.A1A(C01882._name_removed__res_0x7f190084);
            AnonymousClass277 anonymousClass277 = AnonymousClass277.LEFT;
            int i4 = C01882._name_removed__res_0x7f19000d;
            if (i2 == 0) {
                i4 = C01882._name_removed__res_0x7f19001b;
            }
            bzsA05.A21(anonymousClass277, i4);
            c2h4A0V3.A00(bzsA05.A2N());
            i2 = i3;
        }
        return AbstractC165617oR.A0H(new BtZ(C2H5.A0Y(c41681s62, c2h4A0V3, c29xA0g), null, null, null, null, 1, jA04, jDoubleToRawLongBits, false, false), c41681s6, c2h4A0V);
    }
}
