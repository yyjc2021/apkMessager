package p000X;

import android.graphics.drawable.GradientDrawable;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bew, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24385Bew extends C1H4 {
    public int A00;
    public int A01;
    public int A02;
    public MigColorScheme A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0D, 0, C18O.A05(EnumC45451zD.A08));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2HE c2heA05 = C2H9.A05(c41681s62, 0);
        AbstractC165607oQ.A1S(c2heA05, c2h4A0V, this.A02);
        c2heA05.A2T();
        c2heA05.A2b();
        c2heA05.A2g(1);
        MigColorScheme migColorScheme = this.A03;
        c2heA05.A2p(migColorScheme);
        c2heA05.A2Q();
        AbstractC93744aC.A1H(c2h4A0V, c2heA05);
        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
        C29X c29xA0P = AbstractC22362AkN.A0P(AbstractC22362AkN.A0L(null, AbstractC22352AkD.A00(enumC45451zD), 0), AbstractC22352AkD.A00(enumC45451zD), 0);
        float[] fArr = new float[8];
        int i = 0;
        do {
            fArr[i] = 48.0f;
            i++;
        } while (i < 8);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadii(fArr);
        gradientDrawable.setShape(0);
        MigColorScheme migColorScheme2 = this.A03;
        gradientDrawable.setColor(migColorScheme2.Abf());
        gradientDrawable.setColor(AbstractC43351vP.A06(migColorScheme2.Abf(), 100));
        C29X c29xA01 = C61692qy.A01(c29xA0P, C0RG.A00, gradientDrawable, 2);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        BuF buF = new BuF();
        BWk bWk = new BWk(buF, c41681s63, 0, 0);
        bWk.A03 = new String[]{"dotColor", "dotDiameter", "dotSelectedColor", "numberOfDots", "selectedIndex"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        bWk.A02 = bitSetA1D;
        bWk.A00 = buF;
        bWk.A01 = c41681s63;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        buF.A05 = this.A01;
        bitSetA1D.set(4);
        buF.A04 = this.A00;
        bitSetA1D.set(3);
        float fA02 = AbstractC165607oQ.A02(EnumC45451zD.A07);
        BuF buF2 = bWk.A00;
        C41731sB c41731sB = ((AbstractC88894Cm) bWk).A02;
        buF2.A03 = c41731sB.A01(fA02);
        float fA022 = AbstractC165607oQ.A02(enumC45451zD);
        bWk.A00.A01 = c41731sB.A01(fA022);
        bWk.A02.set(1);
        bWk.A00.A00 = AbstractC43351vP.A06(migColorScheme.AYk(), 77);
        bWk.A02.set(0);
        bWk.A00.A02 = migColorScheme.AYk();
        bWk.A02.set(2);
        bWk.A1o(c28u);
        AbstractC88894Cm.A05(bWk.A02, bWk.A03, 5);
        bWk.A0D();
        AbstractC165627oS.A1H(bWk.A00, c41681s62, c2h4A0V2, c2h4A0V, c29xA01);
        return C2H5.A0B(c41681s6, c2h4A0V, c29xA00);
    }
}
