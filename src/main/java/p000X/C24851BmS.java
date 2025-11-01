package p000X;

import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapMedia;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.BmS, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24851BmS extends C1H4 {
    public float A00;
    public int A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public BSi A06;
    public CRT A07;
    public C27844D9j A08;
    public C26989Cmr A09;
    public MigColorScheme A0A;
    public String A0B;
    public Function1 A0C;
    public Function1 A0D;
    public boolean A0E;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C123295rH c123295rH;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29436Dsb.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, C29435Dsa.A00);
        boolean zA1Y = AbstractC165627oS.A1Y(c2jgA00);
        if (this.A0E && zA1Y && this.A07.A00.A00 == this.A01) {
            BSi bSi = this.A06;
            C27844D9j c27844D9j = this.A08;
            long j = this.A05;
            long jA0A = AbstractC22360AkL.A0A(((MsgrQuicksnapMedia) bSi.A01).A02);
            C24750yX.A0G(this.A0B, 3);
            CNa cNa = CNa.QUICKSNAP_VIEWER;
            EnumC26021CNv enumC26021CNv = EnumC26021CNv.QUICKSNAP_VIEWER;
            EnumC26015CNp enumC26015CNp = EnumC26015CNp.QUICKSNAP;
            C56332fO c56332fO = new C56332fO(C18O.A0A(C273418w.A03(c27844D9j.A00), C18M.A00(1741)), 117);
            if (C0JZ.A00(c56332fO)) {
                C23301B1h c23301B1h = new C23301B1h();
                AbstractC22352AkD.A1A(enumC26015CNp, c23301B1h);
                C18O.A10(new C23303B1j(), c23301B1h, Long.valueOf(j));
                C23302B1i c23302B1i = new C23302B1i();
                c23302B1i.A06("story_id", Long.valueOf(jA0A));
                c23301B1h.A02(c23302B1i, "story");
                C23300B1g c23300B1g = new C23300B1g();
                AbstractC22358AkJ.A15(cNa, enumC26021CNv, c23300B1g);
                C23299B1f c23299B1f = new C23299B1f();
                c23299B1f.A02(null, "client_viewer_session");
                c56332fO.A08(CNM.ONE_PX_IMPRESSION, "event_type");
                c56332fO.A09(c23300B1g, "surface");
                c56332fO.A09(c23299B1f, "action_context");
                c56332fO.A09(c23301B1h, "target");
                c56332fO.Beo();
            }
        }
        C1GB c1gb = (C1GB) C2J4.A00(c479229a, C29672DwR.A00(this, 26), new Object[0]);
        C1GB c1gb2 = (C1GB) C2J4.A00(c479229a, new C22687Apn(1, c2jgA00, this, c2jgA002, c479229a), new Object[0]);
        C1GB c1gb3 = (C1GB) C2J4.A00(c479229a, C29672DwR.A00(c479229a, 25), new Object[0]);
        C2JG c2jgA003 = C2JB.A00(c479229a, C29434DsZ.A00);
        TNG tng = (TNG) C2J4.A00(c479229a, C22472AmC.A09(c479229a, this, c2jgA003, 15), new Object[0]);
        long j2 = this.A02;
        float fA01 = AbstractC22358AkJ.A01(c479229a, j2);
        float f = fA01 * 0.5f;
        C41681s6 c41681s6 = c479229a.A06;
        float f2 = AbstractC22358AkJ.A0J(c41681s6).widthPixels;
        BSi bSi2 = this.A06;
        boolean zA1W = C18O.A1W(bSi2.A02, CJ2.A02);
        if (AbstractC165627oS.A1Y(c2jgA003)) {
            String str = bSi2.A03;
            String strA0Z = AbstractC10760Rg.A0Z("quicksnap_card_transition_", str);
            EnumC51922Rv enumC51922Rv = AbstractC51872Rq.A04;
            C51932Rw c51932RwA00 = AbstractC51872Rq.A00(enumC51922Rv, strA0Z);
            AbstractC165607oQ.A1R(c51932RwA00, 250);
            c51932RwA00.A03(C2IU.A07);
            c51932RwA00.A02(zA1W ? -f : f2 - f);
            C51932Rw c51932RwA002 = AbstractC51872Rq.A00(enumC51922Rv, AbstractC10760Rg.A0Z("quicksnap_card_transition_", str));
            AbstractC165607oQ.A1R(c51932RwA002, 250);
            c51932RwA002.A03(C2IU.A08);
            c51932RwA002.A02(0.0f - fA01);
            C51932Rw c51932RwA003 = AbstractC51872Rq.A00(enumC51922Rv, AbstractC10760Rg.A0Z("quicksnap_card_transition_", str));
            AbstractC165607oQ.A1R(c51932RwA003, 250);
            c51932RwA003.A03(C2IU.A02);
            c51932RwA003.A02(zA1W ? -30.0f : 30.0f);
            C51932Rw c51932RwA004 = AbstractC51872Rq.A00(enumC51922Rv, AbstractC10760Rg.A0Z("quicksnap_card_transition_", str));
            AbstractC165607oQ.A1R(c51932RwA004, 250);
            c51932RwA004.A03(C2IU.A03);
            c51932RwA004.A02(0.5f);
            c51932RwA004.A05 = new C28311DUf(this, 0);
            c123295rH = new C123295rH(c51932RwA00, c51932RwA002, c51932RwA003, c51932RwA004);
        } else {
            c123295rH = null;
        }
        C2S1.A00(c479229a, c123295rH);
        C10700Qz c10700Qz = new C10700Qz();
        C273418w c273418wA0P = AbstractC165607oQ.A0P();
        if (AbstractC165627oS.A1Y(c2jgA003)) {
            return null;
        }
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA00 = C61682qx.A00(null, num, 0, j2);
        Integer num2 = C0RG.A0C;
        C29X c29xA002 = C61682qx.A00(c29xA00, num2, 0, j2);
        float f3 = this.A00;
        Integer num3 = C0RG.A01;
        C29X c29xA003 = C61672qw.A00(c29xA002, num3, f3, 2);
        C28u c28u = C28u.CENTER;
        C29X c29xA01 = C61692qy.A01(c29xA003, num, c28u, 1);
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num4 = C0RG.A0Y;
        C29X c29xA012 = C61692qy.A01(AbstractC165637oT.A0N(C61682qx.A00(C61682qx.A00(C61692qy.A01(c29xA01, num4, c2gd, 1), num2, 1, this.A03), C0RG.A0N, 1, this.A04), new C123305rI(c41681s6, EnumC51922Rv.LOCAL, AbstractC10760Rg.A0Z("quicksnap_card_transition_", bSi2.A03)), num2, false, 2), C0RG.A04, new C22419AlJ(27, this, c273418wA0P, c2jgA00, c10700Qz, tng), 2);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        c2h4A0V.A00(new C25274Btb(JFU.A00(AbstractC165617oR.A02(c2h4A0V, j2)), c1gb2, C61682qx.A00(C61682qx.A00(null, num, 0, j2), num2, 0, j2)));
        boolean z = this.A0E;
        if (z && !AbstractC165627oS.A1Y(c2jgA00) && !AbstractC165627oS.A1Y(c2jgA002)) {
            C29X c29xA013 = C61692qy.A01(C61692qy.A01(AbstractC165647oU.A0Q(null, num, num3, 100.0f, 0), num2, false, 2), num4, c2gd, 1);
            C41681s6 c41681s62 = c2h4A0V.A00;
            c2h4A0V.A00(C2H5.A0C(c41681s62, AbstractC22360AkL.A0O(c1gb, c41681s62), c29xA013));
        }
        C29X c29xA014 = C61692qy.A01(C61692qy.A01(AbstractC165647oU.A0Q(null, num, num3, 100.0f, 0), num2, false, 2), num4, c2gd, 1);
        C41681s6 c41681s63 = c2h4A0V.A00;
        c2h4A0V.A00(C2H5.A0C(c41681s63, AbstractC22360AkL.A0O(c1gb3, c41681s63), c29xA014));
        if (z && AbstractC165627oS.A1Y(c2jgA00)) {
            C26989Cmr c26989Cmr = this.A09;
            C24750yX.A0G(c26989Cmr, 1);
            C24750yX.A0G(tng, 2);
            C25249Bt2 c25249Bt2 = new C25249Bt2();
            c25249Bt2.A01 = c26989Cmr;
            c25249Bt2.A00 = tng;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (this.A07.A00.A00 == this.A01) {
                tng.A01();
            } else {
                tng.A02();
            }
            C29X c29xA0N = AbstractC165637oT.A0N(C61692qy.A01(C61692qy.A01(AbstractC165647oU.A0Q(null, num, num3, 100.0f, 0), num2, false, 2), num, c28u, 1), new C50192Ix(C0RG.A0j, C22690Apq.A01(tng, 18)), num4, c2gd, 1);
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s63);
            C29X c29xA015 = C61692qy.A01(C61692qy.A01(AbstractC165647oU.A0Q(null, num, num3, 100.0f, 0), num2, false, 2), num4, c2gd, 1);
            C41681s6 c41681s64 = c2h4A0V2.A00;
            c2h4A0V.A00(AbstractC22355AkG.A0I(C2H5.A0C(c41681s64, AbstractC22360AkL.A0O(c25249Bt2, c41681s64), c29xA015), c41681s63, c2h4A0V2, c29xA0N));
        }
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA012);
    }
}
