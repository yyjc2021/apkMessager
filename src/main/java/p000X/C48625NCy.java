package p000X;

/* renamed from: X.NCy */
/* loaded from: classes9.dex */
public final class C48625NCy {
    public InterfaceC50566OZa A00;
    public final C273418w A01 = AbstractC93734aB.A0X();

    public static final void A00(EnumC46650MKc enumC46650MKc, C48625NCy c48625NCy) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c48625NCy.A01), "ufix_ixt_trigger");
        InterfaceC50566OZa interfaceC50566OZa = c48625NCy.A00;
        if (interfaceC50566OZa == null || !c62112rgA0A.isSampled()) {
            return;
        }
        C45104LOv c45104LOv = new C45104LOv();
        C24750yX.A0F(interfaceC50566OZa);
        c45104LOv.A07("session_id", interfaceC50566OZa.BLA());
        c45104LOv.A01(enumC46650MKc, "event_step");
        c45104LOv.A01(EnumC32511FNn.IXT, AbstractC93724aA.A00(149));
        InterfaceC50566OZa interfaceC50566OZa2 = c48625NCy.A00;
        C24750yX.A0F(interfaceC50566OZa2);
        c45104LOv.A07("entity_id", interfaceC50566OZa2.AgJ());
        C45105LOw c45105LOw = new C45105LOw();
        InterfaceC50566OZa interfaceC50566OZa3 = c48625NCy.A00;
        C24750yX.A0F(interfaceC50566OZa3);
        c45105LOw.A09("input", AbstractC47236Mej.A00(interfaceC50566OZa3));
        InterfaceC50566OZa interfaceC50566OZa4 = c48625NCy.A00;
        C24750yX.A0F(interfaceC50566OZa4);
        c45105LOw.A07("type", interfaceC50566OZa4.BL9());
        c62112rgA0A.A7h(c45104LOv, "core");
        c62112rgA0A.A7h(c45105LOw, "ixt_trigger");
        c62112rgA0A.Beo();
    }
}
