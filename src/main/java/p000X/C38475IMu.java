package p000X;

import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import kotlin.jvm.functions.Function0;

/* renamed from: X.IMu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38475IMu extends C1H4 {
    public C29X A00;
    public ImagineVideoViewModel A01;
    public Function0 A02;
    public Function0 A03;
    public Function0 A04;

    /* JADX WARN: Removed duplicated region for block: B:15:0x00af  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        Function0 function0;
        boolean z;
        C24750yX.A0G(c479229a, 0);
        long jA0C = AbstractC36439HSu.A0C(c479229a, new C43364KeC(c479229a, 0, AbstractC165627oS.A0E()), new Object[0]);
        C42034JuE c42034JuE = (C42034JuE) AbstractC51082Nu.A00(c479229a, this.A01.A0Q);
        C29X c29x = this.A00;
        long jA07 = AbstractC22357AkI.A07();
        long jA08 = AbstractC22358AkJ.A08();
        C61682qx c61682qxA0r = AbstractC165607oQ.A0r(0, jA08);
        if (c29x == C29X.A02) {
            c29x = null;
        }
        C29X c29xA0W = AbstractC22362AkN.A0W(c29x, c61682qxA0r, 0, jA07);
        Integer num = C0RG.A03;
        C29X c29xA00 = C61682qx.A00(c29xA0W, num, 0, jA0C);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        CharSequence charSequence = c42034JuE.A09;
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0R;
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2Q;
        long jA0G = AbstractC165627oS.A0G();
        C29X c29xA002 = C61682qx.A00(null, num, 0, jA0G);
        EnumC65342xb enumC65342xb = EnumC65342xb.TEXT_START;
        C39687ItF c39687ItF = C39687ItF.A00;
        c2h4A0V.A00(new IQY(null, c29xA002, enumC65342xb, null, enumC40033Iyx, enumC40028Iys, c39687ItF, charSequence, null, null, null, 0, 0, false));
        CharSequence charSequence2 = c42034JuE.A08;
        EnumC40028Iys enumC40028Iys2 = EnumC40028Iys.A16;
        EnumC40033Iyx enumC40033Iyx2 = EnumC40033Iyx.A3u;
        EnumC65342xb enumC65342xb2 = EnumC65342xb.CENTER;
        Integer num2 = C0RG.A0D;
        c2h4A0V.A00(new IQY(null, C61682qx.A00(null, num2, 0, jA08), enumC65342xb2, null, enumC40033Iyx2, enumC40028Iys2, c39687ItF, charSequence2, null, null, null, 0, 0, false));
        CharSequence charSequence3 = c42034JuE.A07;
        Integer num3 = c42034JuE.A0B;
        int iIntValue = num3.intValue();
        if (iIntValue == 2) {
            function0 = this.A03;
        } else if (iIntValue == 1) {
            function0 = this.A04;
        } else {
            if (iIntValue != 0) {
                throw C18N.A16();
            }
            function0 = this.A02;
        }
        Integer num4 = C0RG.A00;
        C29X c29xA003 = C61682qx.A00(AbstractC165637oT.A0P(null, num4, 0), num2, 0, jA0G);
        if (num3 == C0RG.A01 || num3 == num4) {
            z = c42034JuE.A0O ? false : true;
        }
        return AbstractC36439HSu.A0R(new IPY(c29xA003, EnumC40029Iyt.A1V, charSequence3, function0, z), c41681s6, c2h4A0V, c29xA00);
    }
}
