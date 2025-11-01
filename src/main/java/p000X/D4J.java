package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes6.dex */
public final class D4J {
    public final C45761zk A00 = AbstractC93754aD.A0O();

    private final C93914aV A00(C41681s6 c41681s6, C27357CtL c27357CtL, MigColorScheme migColorScheme) {
        C93934aX c93934aXA05 = C93914aV.A05(c41681s6);
        c93934aXA05.A2c(c27357CtL.A08);
        c93934aXA05.A2T(migColorScheme);
        c93934aXA05.A2a(false);
        c93934aXA05.A2V(c27357CtL.A00);
        String str = c27357CtL.A05;
        if (str != null) {
            c93934aXA05.A2X(str);
        } else {
            c93934aXA05.A2S(c27357CtL.A02);
        }
        int i = c27357CtL.A01;
        if (i != 0) {
            int i2 = AbstractC93944aY.A00;
            DBA dba = new DBA(null);
            dba.A02 = migColorScheme;
            dba.A05 = c27357CtL.A07;
            dba.A03 = c41681s6.A0K(i);
            dba.A0A(c27357CtL.A04);
            DBA.A04(c93934aXA05, dba);
        }
        return c93934aXA05.A2N();
    }

    public final AbstractC63432tz A01(C41681s6 c41681s6, C27357CtL c27357CtL, MigColorScheme migColorScheme) {
        AbstractC93764aE.A13(c41681s6, migColorScheme, c27357CtL);
        AbstractC165637oT.A12(c41681s6.A0C);
        CUE cue = c27357CtL.A03;
        if (cue == null) {
            return A00(c41681s6, c27357CtL, migColorScheme);
        }
        C5BJ c5bjA00 = D12.A00(migColorScheme, "setting_component_key", "", cue.A03);
        C1083656w c1083656wA0W = AbstractC22355AkG.A0W(migColorScheme);
        c1083656wA0W.A04(EnumC1083756x.MEDIUM);
        AbstractC22743Aqr.A02(c1083656wA0W, cue.A01);
        AbstractC22355AkG.A1S(c1083656wA0W, c5bjA00);
        c1083656wA0W.A04 = cue.A00;
        c1083656wA0W.A08(cue.A02);
        C58H c58hA05 = C58G.A05(c41681s6);
        AbstractC22354AkF.A1Q(c58hA05, c1083656wA0W);
        c58hA05.A0K();
        EnumC45451zD enumC45451zD = EnumC45451zD.A07;
        AbstractC165617oR.A1G(c58hA05, enumC45451zD);
        C58G c58gA2N = c58hA05.A2N();
        C26u c26uA0V = AbstractC165607oQ.A0V(A00(c41681s6, c27357CtL, migColorScheme), c41681s6);
        c26uA0V.A0Z(0.0f);
        c26uA0V.A0Y(0.0f);
        AbstractC22353AkE.A1G(c26uA0V, migColorScheme);
        c26uA0V.A2P(c58gA2N);
        c26uA0V.A0l(AbstractC165607oQ.A02(enumC45451zD));
        AbstractC1283062i.A00(c26uA0V);
        return c26uA0V.A00;
    }
}
