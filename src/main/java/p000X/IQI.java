package p000X;

import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public final class IQI extends C1H4 {
    public String A00;
    public String A01;
    public String A02;
    public Function0 A03;
    public Function0 A04;
    public Function0 A05;
    public Function0 A06;
    public Function0 A07;
    public Function0 A08;

    public static final IQN A05(InterfaceC881248q interfaceC881248q, EnumC40032Iyw enumC40032Iyw, String str) {
        return new IQN(null, enumC40032Iyw, null, null, AbstractC42038JuL.A0B(interfaceC881248q, EnumC40033Iyx.A2O, null), str, null, 12, true);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        int iA03 = AbstractC42038JuL.A03(c479229a, AbstractC41565Jjh.A0C, null);
        Object objA00 = C2J4.A00(c479229a, C43765Kkn.A03(c479229a, 16), new Object[0]);
        C29Y c29y = C29X.A02;
        long j = AbstractC41565Jjh.A07;
        Integer num = C0RG.A00;
        C29X c29xA00 = C61682qx.A00(null, num, 0, j);
        long j2 = AbstractC41565Jjh.A01;
        long j3 = AbstractC41565Jjh.A06;
        Integer num2 = C0RG.A06;
        C29X c29xA002 = C61682qx.A00(c29xA00, num2, 0, j3);
        Integer num3 = C0RG.A07;
        C29X c29xA003 = C61672qw.A00(C61682qx.A00(c29xA002, num3, 0, j2), C0RG.A0C, 0.0f, 1);
        C29X c29xA01 = C61692qy.A01(C61682qx.A00(C61692qy.A01(AbstractC36439HSu.A0U(null, C0RG.A05, objA00), num, AbstractC41565Jjh.A00(c479229a, null, 12.0f, iA03), 2), C0RG.A0I, 0, AbstractC41565Jjh.A02), num, C28u.FLEX_START, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        Function0 function0 = this.A03;
        if (function0 != null) {
            c2h4A0V.A00(new IPZ(null, A05(c2h4A0V, EnumC40032Iyw.A15, AbstractC480029j.A08(c2h4A0V, 2132026454)), c29xA003, AbstractC480029j.A08(c2h4A0V, 2132026417), function0));
        }
        Function0 function02 = this.A08;
        if (function02 != null) {
            c2h4A0V.A00(new IPZ(null, A05(c2h4A0V, EnumC40032Iyw.A14, AbstractC480029j.A08(c2h4A0V, 2132026461)), c29xA003, AbstractC480029j.A08(c2h4A0V, 2132026707), function02));
        }
        String strA08 = this.A01;
        if (strA08 == null) {
            strA08 = AbstractC480029j.A08(c2h4A0V, 2132026466);
        }
        c2h4A0V.A00(new IPZ(null, A05(c2h4A0V, EnumC40032Iyw.A1M, strA08), c29xA003, strA08, this.A07));
        String strA082 = this.A00;
        if (strA082 == null) {
            strA082 = AbstractC480029j.A08(c2h4A0V, 2132026371);
        }
        c2h4A0V.A00(new IPZ(null, A05(c2h4A0V, EnumC40032Iyw.A1K, strA082), c29xA003, strA082, this.A06));
        Function0 function03 = this.A04;
        if (function03 != null) {
            c2h4A0V.A00(new IPZ(null, A05(c2h4A0V, EnumC40032Iyw.A0G, AbstractC480029j.A08(c2h4A0V, 2132026418)), c29xA003, AbstractC480029j.A08(c2h4A0V, 2132026419), function03));
        }
        Function0 function04 = this.A05;
        if (function04 != null) {
            c2h4A0V.A00(new IPZ(null, A05(c2h4A0V, EnumC40032Iyw.A2V, AbstractC480029j.A08(c2h4A0V, 2132026457)), c29xA003, AbstractC480029j.A08(c2h4A0V, 2132026599), function04));
        }
        String str = this.A02;
        if (str != null) {
            EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2w;
            EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0f;
            long j4 = AbstractC41565Jjh.A04;
            c2h4A0V.A00(new IQY(null, C61682qx.A00(C61682qx.A00(C61682qx.A00(null, num2, 0, j4), num3, 0, AbstractC41565Jjh.A05), num, 0, j), EnumC65342xb.TEXT_START, null, enumC40033Iyx, enumC40028Iys, C39687ItF.A00, str, null, null, null, 0, 0, false));
        }
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA01);
    }
}
