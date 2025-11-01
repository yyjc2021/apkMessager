package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.presence.note.music.musicpicker.model.MusicData;

/* renamed from: X.BqY */
/* loaded from: classes6.dex */
public final class C25105BqY extends C1H4 {
    public long A00;
    public FbUserSession A01;
    public EnumC44601xd A02;
    public C29V A03;
    public MigColorScheme A04;
    public MusicData A05;
    public C27547CxE A06;
    public InterfaceC30165EAz A07;
    public Integer A08;
    public boolean A09;

    private final C26T A05(InterfaceC881248q interfaceC881248q, long j) {
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        float dimensionPixelSize = AbstractC165607oQ.A09(c41681s6AgU).getDimensionPixelSize(C01882._name_removed__res_0x7f19000c) / 2.0f;
        C27547CxE c27547CxE = this.A06;
        float f = (j * c27547CxE.A04) - dimensionPixelSize;
        float fA00 = C18N.A00(c27547CxE.A05.A00);
        float f2 = c27547CxE.A04;
        boolean z = ((float) Math.abs(((long) ((float) Math.rint((double) (fA00 / f2)))) - j)) * f2 <= dimensionPixelSize;
        C29Y c29y = C29X.A02;
        C29X c29xA0V = AbstractC165637oT.A0V(C0RG.A0Y, C2GD.ABSOLUTE, 1);
        long jA07 = AbstractC165617oR.A07((int) f);
        Integer num = C0RG.A0C;
        C29X c29xA0N = AbstractC22361AkM.A0N(C61682qx.A00(C61692qy.A01(C61682qx.A00(c29xA0V, num, 1, jA07), C0RG.A0N, AbstractC480029j.A08(interfaceC881248q, 2132033227), 0), C0RG.A00, 0, AbstractC480029j.A05(interfaceC881248q, C01882._name_removed__res_0x7f19000c)), interfaceC881248q, num, C01882._name_removed__res_0x7f19000c, 0);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        C78993ln c78993lnA05 = C78983lm.A05(c2h4A0V.A00);
        MigColorScheme migColorScheme = this.A04;
        c78993lnA05.A2R(z ? migColorScheme.AwF() : migColorScheme.B7S());
        c78993lnA05.A2T(C01882._name_removed__res_0x7f19000c);
        return AbstractC165607oQ.A0Y(c78993lnA05.A2O(), c41681s6AgU, c2h4A0V, c29xA0N);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22355AkG.A0f(num, zA1b ? 1 : 0));
        Integer num2 = C0RG.A0C;
        C29X c29xA01 = C61692qy.A01(c29xA0d, num2, Boolean.valueOf(zA1b), 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String strValueOf = String.valueOf((int) Math.rint(this.A00 / 1000.0f));
        C29X c29xA0N = AbstractC22361AkM.A0N(AbstractC22361AkM.A0N(null, c2h4A0V, num, C01882._name_removed__res_0x7f190015, zA1b ? 1 : 0), c2h4A0V, num2, C01882._name_removed__res_0x7f190015, zA1b ? 1 : 0);
        MigColorScheme migColorScheme = this.A04;
        C29X c29xA012 = C61692qy.A01(c29xA0N, num, AbstractC50172Iv.A01(this.A02, migColorScheme, AbstractC22358AkJ.A01(c2h4A0V, AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f190015)) / 2.0f), 2);
        String strA09 = AbstractC480029j.A09(c2h4A0V, strValueOf, 2132028878);
        Integer num3 = C0RG.A0N;
        C29X c29xA013 = C61692qy.A01(c29xA012, num3, strA09, zA1b ? 1 : 0);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        long jA05 = C18O.A05(enumC45451zD);
        Integer num4 = C0RG.A0I;
        C29X c29xA00 = C61682qx.A00(c29xA013, num4, zA1b ? 1 : 0, jA05);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C29V c29v = (this.A08 == num2 || AbstractC22361AkM.A1T()) ? C29V.A0B : this.A03;
        C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V2, zA1b ? 1 : 0);
        c2heA0p.A2q(strValueOf);
        AbstractC22352AkD.A1O(c2heA0p);
        c2heA0p.A2n(c29v);
        c2heA0p.A2p(migColorScheme);
        c2heA0p.A1B(EnumC49692Gu.A04.asInt);
        c2heA0p.A2M(zA1b);
        AbstractC93744aC.A1H(c2h4A0V2, c2heA0p);
        AbstractC22355AkG.A1J(c41681s62, c2h4A0V2, c2h4A0V, c29xA00);
        C29X c29xA014 = C61692qy.A01(C61692qy.A01(AbstractC22363AkO.A0I(AbstractC22361AkM.A0N(AbstractC22361AkM.A0N(null, c2h4A0V, num, C01882._name_removed__res_0x7f190071, zA1b ? 1 : 0), c2h4A0V, num2, C01882._name_removed__res_0x7f190015, zA1b ? 1 : 0), enumC45451zD, zA1b ? 1 : 0), num3, AbstractC480029j.A08(c2h4A0V, 2132033230), zA1b ? 1 : 0), C0RG.A04, new C29977E3s(this, 45), 2);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V3.A00;
        C22594AoD c22594AoDA05 = C22593AoC.A05(c41681s63);
        c22594AoDA05.A2V(C01882._name_removed__res_0x7f190168);
        MigColorScheme migColorScheme2 = this.A04;
        C22594AoD.A07(c22594AoDA05, migColorScheme2);
        c22594AoDA05.A2P();
        C29X c29xA0N2 = AbstractC22361AkM.A0N(AbstractC22361AkM.A0N(AbstractC165637oT.A0Q(null, num, migColorScheme2.BCk(), 2), c2h4A0V3, num, C01882._name_removed__res_0x7f190071, zA1b ? 1 : 0), c2h4A0V3, num2, C01882._name_removed__res_0x7f190167, zA1b ? 1 : 0);
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
        C41681s6 c41681s64 = c2h4A0V4.A00;
        C22594AoD c22594AoDA052 = C22593AoC.A05(c41681s64);
        c22594AoDA052.A2V(C01882._name_removed__res_0x7f190168);
        MigColorScheme migColorScheme3 = this.A04;
        C22594AoD.A07(c22594AoDA052, migColorScheme3);
        c22594AoDA052.A2P();
        C29X c29xA0S = AbstractC165637oT.A0S(null, C0RG.A0Y, C2GD.ABSOLUTE);
        C27547CxE c27547CxE = this.A06;
        c2h4A0V3.A00(C22594AoD.A06(c22594AoDA05, AbstractC165607oQ.A0Y(C22594AoD.A06(c22594AoDA052, C2H5.A0F(c41681s64, AbstractC165627oS.A0V(c41681s64), AbstractC165637oT.A0Q(AbstractC22361AkM.A0N(C61682qx.A00(AbstractC22359AkK.A0O(c27547CxE.A05, c29xA0S, C0RG.A02), num, zA1b ? 1 : 0, AbstractC165617oR.A07((int) c27547CxE.A02)), c2h4A0V4, num2, C01882._name_removed__res_0x7f190167, zA1b ? 1 : 0), num, migColorScheme3.B7S(), 2))), c41681s63, c2h4A0V4, c29xA0N2)));
        MusicData musicData = this.A05;
        Long l = musicData.A02;
        if (l != null) {
            c2h4A0V3.A00(A05(c2h4A0V3, l.longValue()));
        }
        Long l2 = musicData.A03;
        if (l2 != null) {
            c2h4A0V3.A00(A05(c2h4A0V3, l2.longValue()));
        }
        Long l3 = musicData.A04;
        if (l3 != null) {
            c2h4A0V3.A00(A05(c2h4A0V3, l3.longValue()));
        }
        c2h4A0V.A00(C2H5.A0C(c41681s62, c2h4A0V3, c29xA014));
        C29X c29xA0N3 = AbstractC22361AkM.A0N(AbstractC22361AkM.A0N(null, c2h4A0V, num, C01882._name_removed__res_0x7f190015, zA1b ? 1 : 0), c2h4A0V, num2, C01882._name_removed__res_0x7f190015, zA1b ? 1 : 0);
        MigColorScheme migColorScheme4 = this.A04;
        C29X c29xA0c = AbstractC22362AkN.A0c(C61692qy.A01(c29xA0N3, num, AbstractC50172Iv.A01(this.A02, migColorScheme4, AbstractC22358AkJ.A01(c2h4A0V, AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f190015)) / 2.0f), 2), enumC45451zD, num4, zA1b ? 1 : 0);
        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s62);
        C79063lu c79063luA05 = C79053lt.A05(c2h4A0V5.A00);
        c79063luA05.A2R(this.A01);
        boolean z = this.A09;
        c79063luA05.A2S(z ? EnumC34141dR.A2m : EnumC34141dR.A3S);
        AbstractC22353AkE.A1P(c79063luA05, c2h4A0V5, z ? 2132028869 : 2132028884);
        AbstractC165607oQ.A1M(c79063luA05);
        c79063luA05.A2P();
        c79063luA05.A2Y(migColorScheme4);
        AbstractC22356AkH.A1L(c79063luA05, new C29977E3s(this, 44));
        AbstractC22358AkJ.A1B(c79063luA05.A2O(), c41681s62, c2h4A0V5, c2h4A0V, c29xA0c);
        return C2H5.A0Z(c41681s6, c2h4A0V, c29xA01);
    }
}
