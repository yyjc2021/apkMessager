package p000X;

import android.text.Layout;
import android.text.TextUtils;
import android.widget.ImageView;
import com.facebook.messaging.aibot.digest.model.MetaAiDigestAction;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BbX, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24174BbX extends C1H4 {
    public MetaAiDigestAction A00;
    public MigColorScheme A01;
    public Integer A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        Integer num;
        EnumC34131dQ enumC34131dQ;
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        int iIntValue = this.A02.intValue();
        if (iIntValue == 3) {
            num = 2132026400;
            enumC34131dQ = EnumC34131dQ.A7i;
        } else {
            if (iIntValue != 2) {
                throw AbstractC10760Rg.A04("Unsupported action type: ", this.A00.A00);
            }
            num = 2132026401;
            enumC34131dQ = EnumC34131dQ.A0J;
        }
        String strA08 = AbstractC480029j.A08(c2h4A0V, num.intValue());
        C29Y c29y = C29X.A02;
        C29X c29xA0M = AbstractC22362AkN.A0M(null, 32.0d, 0);
        long jA09 = AbstractC22357AkI.A09();
        MigColorScheme migColorScheme = this.A01;
        int iBCK = migColorScheme.BCK();
        long jA0H = AbstractC165627oS.A0H();
        C41681s6 c41681s6 = c2h4A0V.A00;
        C6G4 c6g4A0O = AbstractC22355AkG.A0O(c41681s6, true);
        AbstractC22361AkM.A1L(c2h4A0V, c6g4A0O, iBCK, jA09);
        AbstractC22360AkL.A1H(c2h4A0V, c6g4A0O, jA0H);
        c6g4A0O.A2X(0);
        c6g4A0O.A2c(0);
        c6g4A0O.A2b(0);
        AbstractC22361AkM.A1N(c6g4A0O, false);
        Integer num2 = C0RG.A01;
        C29X c29xA0O = AbstractC22361AkM.A0O(null, num2, 1);
        long jA0B = AbstractC165627oS.A0B();
        long jA0G = AbstractC165627oS.A0G();
        long jA0F = AbstractC165627oS.A0F();
        C29X c29xA00 = C61682qx.A00(c29xA0O, C0RG.A07, 0, jA0F);
        Integer num3 = C0RG.A1G;
        C29X c29xA01 = C61692qy.A01(AbstractC22362AkN.A0U(c29xA00, AbstractC165607oQ.A0s(num3, 0, jA0B), 0, jA0G), num3, C22403Al3.A02(this, c2h4A0V, 40), 2);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        long jA05 = AbstractC22356AkH.A05();
        C29X c29xA002 = C61682qx.A00(null, C0RG.A00, 0, jA05);
        Integer num4 = C0RG.A0C;
        C29X c29xA003 = C61682qx.A00(c29xA002, num4, 0, jA05);
        c2h4A0V2.A00(new C4A4(ImageView.ScaleType.CENTER_CROP, enumC34131dQ, EnumC45771zl.SIZE_32, c29xA003, EnumC45781zm.A0K, migColorScheme, num2));
        C29X c29xA0Y = AbstractC22362AkN.A0Y(AbstractC22360AkL.A0U(C61672qw.A00(null, num2, 1.0f, 1), num4, 1), AbstractC22354AkF.A0o(0, jA0H), 0, jA0F);
        C29W c29w = C29W.A04;
        C29T c29t = C29T.A03;
        C29V c29v = C29V.A0B;
        c2h4A0V.A00(AbstractC22359AkK.A0Q(AbstractC165607oQ.A0c(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, c29xA0Y, c29w, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false), c41681s6, c2h4A0V2, c29xA01), c29xA0M, c6g4A0O));
        return C2H5.A0U(c41681s6A0N, c2h4A0V);
    }
}
