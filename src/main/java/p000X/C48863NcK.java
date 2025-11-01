package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.NcK, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48863NcK implements C0L8 {
    public static final C48863NcK A00 = new C48863NcK();

    @Override // p000X.C0L8
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        InterfaceC50768Ody interfaceC50768OdyAoE;
        InterfaceC50767Odx interfaceC50767OdxB53;
        InterfaceC50824Oes interfaceC50824OesAAF;
        C46718MMy c46718MMy;
        InterfaceC50806Oea interfaceC50806OeaA9d;
        InterfaceC50806Oea interfaceC50806OeaA9d2;
        InterfaceC50769Odz interfaceC50769Odz = (InterfaceC50769Odz) obj;
        if (interfaceC50769Odz == null || (interfaceC50768OdyAoE = interfaceC50769Odz.AoE()) == null || (interfaceC50767OdxB53 = interfaceC50768OdyAoE.B53()) == null || (interfaceC50824OesAAF = interfaceC50767OdxB53.AAF()) == null) {
            return null;
        }
        int iAmb = interfaceC50824OesAAF.Amb();
        String strAml = interfaceC50824OesAAF.Aml();
        if (strAml == null) {
            strAml = "";
        }
        String strAmc = interfaceC50824OesAAF.Amc();
        if (strAmc == null) {
            strAmc = "";
        }
        InterfaceC50756Odm interfaceC50756OdmB7O = interfaceC50824OesAAF.B7O();
        if (interfaceC50756OdmB7O != null && (interfaceC50806OeaA9d2 = interfaceC50756OdmB7O.A9d()) != null) {
            interfaceC50806OeaA9d2.AvG();
            interfaceC50806OeaA9d2.BLX();
            interfaceC50806OeaA9d2.AwB();
        }
        C46718MMy c46718MMy2 = new C46718MMy();
        InterfaceC50757Odn interfaceC50757OdnBCM = interfaceC50824OesAAF.BCM();
        if (interfaceC50757OdnBCM == null || (interfaceC50806OeaA9d = interfaceC50757OdnBCM.A9d()) == null) {
            c46718MMy = null;
        } else {
            interfaceC50806OeaA9d.AvG();
            interfaceC50806OeaA9d.BLX();
            interfaceC50806OeaA9d.AwB();
            c46718MMy = new C46718MMy();
        }
        EnumC46625MIh enumC46625MIhAmd = interfaceC50824OesAAF.Amd();
        String strAnb = interfaceC50824OesAAF.Anb();
        M7M m7m = new M7M(iAmb, strAml, strAmc);
        m7m.paymentErrorCode = iAmb;
        m7m.paymentErrorTitle = strAml;
        m7m.paymentErrorDescription = strAmc;
        m7m.primaryCta = c46718MMy2;
        m7m.secondaryCta = c46718MMy;
        m7m.errorFormFieldId = enumC46625MIhAmd;
        m7m.extraData = strAnb;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return m7m;
    }
}
