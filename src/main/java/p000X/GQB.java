package p000X;

import java.util.Set;

/* loaded from: classes7.dex */
public final class GQB {
    public static int A02;
    public static Exception A03;
    public final EUC A00;
    public final InterfaceC90164Io A01;
    public static final C28051Cd A05 = C18O.A0K(C1DM.A2X, "group_failure_reliability_serialized");
    public static final Set A04 = C18N.A0y(AbstractC16250gj.A1H(Integer.valueOf(EnumC32527FOd.A03.errorCode), Integer.valueOf(EnumC32527FOd.A0A.errorCode), Integer.valueOf(EnumC32527FOd.A0B.errorCode), Integer.valueOf(EnumC32527FOd.A05.errorCode), Integer.valueOf(EnumC32527FOd.A06.errorCode)));

    public GQB() {
        EUC euc = new EUC();
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        this.A01 = interfaceC90164IoA08;
        boolean zA1X = C18N.A1X(interfaceC90164IoA08, 36311470292012260L);
        int iA00 = C1Vd.A00(AbstractC33627Fsm.A00, interfaceC90164IoA08, 500);
        int iA002 = C1Vd.A00(AbstractC33627Fsm.A02, interfaceC90164IoA08, 72);
        String strA00 = AbstractC93724aA.A00(1540);
        C104164u0 c104164u0 = new C104164u0();
        c104164u0.A00 = iA00;
        c104164u0.A01 = iA002;
        c104164u0.A03 = zA1X;
        c104164u0.A02 = strA00;
        this.A00 = euc;
        C28051Cd c28051Cd = A05;
        euc.A00 = c104164u0;
        euc.A01 = c28051Cd;
        euc.A02 = EUB.class;
    }

    public static final void A00(EUB eub, GQB gqb) {
        C2R7 c2r7A0H = ECF.A0H("messenger_group_creation_waterfall");
        c2r7A0H.A0E("entry_point", eub.A03);
        c2r7A0H.A0E("group_name", eub.A04);
        c2r7A0H.A0C("has_photo", eub.A06 ? 1 : 0);
        c2r7A0H.A0E("assoc_object_id", eub.A01);
        c2r7A0H.A0E("assoc_object_type", eub.A02);
        c2r7A0H.A0C(C18M.A00(1985), eub.A00);
        c2r7A0H.A0C("pending_montage", eub.A07 ? 1 : 0);
        c2r7A0H.A0G("create_optimistic", eub.A05);
        c2r7A0H.A0G(AbstractC76793hO.A00(97), eub.A08);
        gqb.A00.A04(c2r7A0H, eub);
    }

    public void A01(Exception exc, String str, String str2, int i, long j, boolean z) {
        A03 = exc;
        A02 = i;
        EUC euc = this.A00;
        EUB eub = (EUB) euc.A03(str, str2, i, j, z);
        if (eub == null || euc.A06()) {
            return;
        }
        if (((C34102G5i) eub).A05 <= C1Vd.A00(AbstractC33627Fsm.A01, this.A01, 10)) {
            A00(eub, this);
        }
    }
}
