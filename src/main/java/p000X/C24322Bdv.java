package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bdv, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24322Bdv extends C1H4 {
    public MigColorScheme A00;
    public Integer A01;
    public Function0 A02;
    public Function0 A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        String strA08;
        String strA082;
        EnumC34141dR enumC34141dR;
        Function0 function0;
        C27464CvY c27464CvY = (C27464CvY) C2J4.A00(c479229a, C29197Doi.A00, AbstractC22352AkD.A1b(c479229a));
        C29X c29xA0E = AbstractC22362AkN.A0E();
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(60.0d);
        Integer num = C0RG.A0C;
        C29X c29xA00 = C61682qx.A00(c29xA0E, num, 0, jDoubleToRawLongBits);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        int iIntValue = this.A01.intValue();
        if (iIntValue == 0) {
            strA08 = AbstractC480029j.A08(c2h4A0V, 2132034307);
            strA082 = AbstractC480029j.A08(c2h4A0V, 2132018387);
            enumC34141dR = EnumC34141dR.A3B;
            function0 = this.A03;
        } else {
            if (iIntValue != 1) {
                throw C18N.A16();
            }
            strA08 = AbstractC480029j.A08(c2h4A0V, 2132034306);
            enumC34141dR = EnumC34141dR.A2f;
            function0 = this.A02;
            strA082 = null;
        }
        C41681s6 c41681s62 = c2h4A0V.A00;
        MigColorScheme migColorScheme = this.A00;
        DBB dbbA00 = c27464CvY.A00(c41681s62, migColorScheme);
        C27858DAo c27858DAoA00 = C27858DAo.A00();
        C24750yX.A0G(migColorScheme, 0);
        c27858DAoA00.A00 = AbstractC26536CfK.A00(enumC34141dR, EnumC84673wg.A0B, EnumC45781zm.A0J, migColorScheme, num, 2);
        if (strA082 != null) {
            c27858DAoA00.A05 = strA082;
        }
        c27858DAoA00.A09(strA08);
        c27858DAoA00.A03 = AbstractC22601AoK.A01(EnumC45771zl.SIZE_24, migColorScheme, "");
        C27858DAo.A02(dbbA00, c27858DAoA00, function0, 13);
        return DBB.A00(c41681s6, c2h4A0V, c29xA00, dbbA00);
    }
}
