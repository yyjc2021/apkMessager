package p000X;

import android.content.res.Resources;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.BmF */
/* loaded from: classes6.dex */
public final class C24838BmF extends C1H4 {
    public long A00;
    public long A01;
    public C120855mo A02;
    public MigColorScheme A03;
    public MusicData A04;
    public InterfaceC30165EAz A05;
    public List A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        Resources resourcesA09 = AbstractC165607oQ.A09(c41681s6A0N);
        int dimensionPixelSize = (resourcesA09.getDisplayMetrics().widthPixels - resourcesA09.getDimensionPixelSize(C01882._name_removed__res_0x7f190025)) / 2;
        C1075453g c1075453gA00 = C5EN.A00(c479229a, C29522Dtz.A00);
        C1075453g c1075453gA002 = C5EN.A00(c479229a, C29521Dty.A00);
        C2JI.A00(c479229a, C22472AmC.A09(c1075453gA00, this, c1075453gA002, 33), AbstractC22352AkD.A1a());
        C2JI.A00(c479229a, C29679DwY.A00(this, c1075453gA002, 40), AbstractC93744aC.A1a(this.A08));
        C08R c08rA04 = AbstractC76923hg.A04(c479229a, new E54(this, 6));
        InterfaceC118555i8 interfaceC118555i8 = (InterfaceC118555i8) C2J4.A00(c479229a, C29681Dwa.A01(c1075453gA002, 41), new Object[]{c1075453gA002});
        C29Y c29y = C29X.A02;
        String strA08 = AbstractC480029j.A08(c479229a, 2132033231);
        Integer num = C0RG.A0N;
        C29X c29xA01 = C61692qy.A01(null, num, strA08, 0);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        C120855mo c120855mo = this.A02;
        double d = this.A04.A00;
        long j = this.A00;
        int iCeil = (int) Math.ceil(d * (36.0d / j));
        C41681s6 c41681s6 = c2h4A0V.A00;
        Resources resourcesA092 = AbstractC165607oQ.A09(c41681s6);
        int dimensionPixelSize2 = resourcesA092.getDimensionPixelSize(C01882._name_removed__res_0x7f190008) + resourcesA092.getDimensionPixelSize(2132344911);
        int iCeil2 = (int) Math.ceil(dimensionPixelSize / dimensionPixelSize2);
        long jA05 = AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f190043);
        Integer num2 = C0RG.A0C;
        C29X c29xA00 = C61682qx.A00(null, num2, 0, jA05);
        Integer num3 = C0RG.A00;
        C29X c29xA012 = C61692qy.A01(AbstractC165647oU.A0Q(c29xA00, num3, num, 100.0f, 0), num3, C28u.CENTER, 1);
        long jA052 = AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f19002c);
        long jA053 = AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f190079);
        Integer num4 = C0RG.A0A;
        C29X c29xA0Y = AbstractC22362AkN.A0Y(c29xA012, AbstractC165607oQ.A0s(num4, 0, jA052), 0, jA053);
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s6);
        if (iCeil2 >= 0) {
            int i = 0;
            while (true) {
                String strA0V = AbstractC10760Rg.A0V("fillerLeft", i);
                C29X c29xA002 = C61682qx.A00(null, num3, 0, dimensionPixelSize2 | 9221401712017801216L);
                C41681s6 c41681s62 = anonymousClass655A0Y.A00;
                AnonymousClass655.A00(C2H5.A0F(c41681s62, AbstractC165627oS.A0V(c41681s62), c29xA002), anonymousClass655A0Y, strA0V, false);
                if (i == iCeil2) {
                    break;
                }
                i++;
            }
        }
        if (iCeil >= 0) {
            int i2 = 0;
            while (true) {
                String strA0V2 = AbstractC10760Rg.A0V("waveFormLine", i2);
                C29X c29xA003 = C61672qw.A00(null, C0RG.A01, 100.0f, 0);
                C41681s6 c41681s63 = anonymousClass655A0Y.A00;
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s63);
                C41681s6 c41681s64 = c2h4A0V2.A00;
                C22594AoD c22594AoDA05 = C22593AoC.A05(c41681s64);
                c22594AoDA05.A2V(C01882._name_removed__res_0x7f190008);
                MigColorScheme migColorScheme = this.A03;
                C22594AoD.A07(c22594AoDA05, migColorScheme);
                c22594AoDA05.A2P();
                C29X c29xA0N = AbstractC22361AkM.A0N(C61682qx.A00(AbstractC165637oT.A0Q(null, num3, migColorScheme.AbE(), 2), C0RG.A09, 0, AbstractC480029j.A05(c2h4A0V2, 2132344911)), c2h4A0V2, num3, C01882._name_removed__res_0x7f190008, 0);
                int i3 = i2 % 2;
                int i4 = C01882._name_removed__res_0x7f190004;
                if (i3 == 0) {
                    i4 = C01882._name_removed__res_0x7f19001b;
                }
                AnonymousClass655.A00(AbstractC22355AkG.A0I(C22594AoD.A06(c22594AoDA05, C2H5.A0F(c41681s64, AbstractC165627oS.A0V(c41681s64), AbstractC22361AkM.A0N(c29xA0N, c2h4A0V2, num2, i4, 0))), c41681s63, c2h4A0V2, c29xA003), anonymousClass655A0Y, strA0V2, false);
                if (i2 == iCeil) {
                    break;
                }
                i2++;
            }
        }
        if (iCeil2 >= 0) {
            int i5 = 0;
            while (true) {
                String strA0V3 = AbstractC10760Rg.A0V("fillerRight", i5);
                C29X c29xA004 = C61682qx.A00(null, num3, 0, dimensionPixelSize2 | 9221401712017801216L);
                C41681s6 c41681s65 = anonymousClass655A0Y.A00;
                AnonymousClass655.A00(C2H5.A0F(c41681s65, AbstractC165627oS.A0V(c41681s65), c29xA004), anonymousClass655A0Y, strA0V3, false);
                if (i5 == iCeil2) {
                    break;
                }
                i5++;
            }
        }
        c2h4A0V.A00(new C120995n2(c4fk, null, null, null, null, c29xA0Y, interfaceC118555i8, AnonymousClass657.A08(c41681s6, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), z), anonymousClass655A0Y.A01, c120855mo, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, c08rA04, true, true, true, true, true, false, false));
        long j2 = dimensionPixelSize | 9221401712017801216L;
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num5 = C0RG.A0Y;
        C29X c29xA0N2 = AbstractC22361AkM.A0N(AbstractC22361AkM.A0N(C61692qy.A01(null, num5, c2gd, 1), c2h4A0V, num3, C01882._name_removed__res_0x7f190025, 0), c2h4A0V, num2, C01882._name_removed__res_0x7f190043, 0);
        long jA054 = AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f19002c);
        Integer num6 = C0RG.A0G;
        C29X c29xA005 = C61682qx.A00(C61682qx.A00(c29xA0N2, num6, 0, j2), num4, 0, jA054);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s6);
        boolean z2 = this.A0A;
        if (!z2 && !this.A07) {
            C29X c29xA0N3 = AbstractC22361AkM.A0N(AbstractC22361AkM.A0N(AbstractC22362AkN.A0f(C61692qy.A01(null, num5, c2gd, 1), num3, this.A03.AlQ(C0RG.A1G)), c2h4A0V3, num3, C01882._name_removed__res_0x7f190025, 0), c2h4A0V3, num2, C01882._name_removed__res_0x7f190043, 0);
            C41681s6 c41681s66 = c2h4A0V3.A00;
            AbstractC22353AkE.A1J(c41681s66, AbstractC165627oS.A0V(c41681s66), c2h4A0V3, c29xA0N3);
        }
        if (!z2) {
            boolean z3 = this.A07;
            if (!z3 && !this.A09 && !this.A0B) {
                MigColorScheme migColorScheme2 = this.A03;
                C24750yX.A0G(migColorScheme2, 1);
                C24150Bb9 c24150Bb9 = new C24150Bb9();
                c24150Bb9.A01 = migColorScheme2;
                c24150Bb9.A00 = j;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c2h4A0V3.A00(c24150Bb9);
            }
            if (!z3) {
                List list = this.A06;
                boolean z4 = this.A09;
                boolean z5 = this.A0B;
                MigColorScheme migColorScheme3 = this.A03;
                boolean z6 = this.A0C;
                C18O.A1N(list, 1, migColorScheme3);
                C24646Bj9 c24646Bj9 = new C24646Bj9();
                c24646Bj9.A02 = list;
                c24646Bj9.A00 = j;
                c24646Bj9.A03 = z4;
                c24646Bj9.A04 = z5;
                c24646Bj9.A01 = migColorScheme3;
                c24646Bj9.A05 = z6;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c2h4A0V3.A00(c24646Bj9);
            }
        }
        AbstractC22355AkG.A1J(c41681s6, c2h4A0V3, c2h4A0V, c29xA005);
        C22594AoD c22594AoDA052 = C22593AoC.A05(c41681s6);
        c22594AoDA052.A2V(C01882._name_removed__res_0x7f19001f);
        MigColorScheme migColorScheme4 = this.A03;
        c22594AoDA052.A2S(migColorScheme4.AlQ(C0RG.A1G));
        c22594AoDA052.A2P();
        C29X c29xA0N4 = AbstractC22361AkM.A0N(AbstractC22361AkM.A0N(C61692qy.A01(null, num5, c2gd, 1), c2h4A0V, num3, C01882._name_removed__res_0x7f190025, 0), c2h4A0V, num2, C01882._name_removed__res_0x7f190043, 0);
        C1287564u c1287564uA0K = AbstractC22356AkH.A0K(c41681s6, 0);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
        c1287564uA0K.A08(anonymousClass277, migColorScheme4.AwF());
        c1287564uA0K.A05(C01882._name_removed__res_0x7f19001f);
        c1287564uA0K.A0B(anonymousClass277, 2132344832);
        return AbstractC165607oQ.A0Y(C22594AoD.A06(c22594AoDA052, C2H5.A0Y(c41681s6, AbstractC165627oS.A0V(c41681s6), C61682qx.A00(C61682qx.A00(C61692qy.A01(c29xA0N4, C0RG.A01, c1287564uA0K.A01(), 1), num6, 0, j2), num4, 0, AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f19002c)))), c41681s6A0N, c2h4A0V, c29xA01);
    }
}
