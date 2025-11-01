package p000X;

import com.facebook.payments.dcp.xapp.controller.coro.PurchaseHistoryControllerCoro;
import com.facebook.proxygen.TraceFieldType;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.4vM */
/* loaded from: classes4.dex */
public final class C104694vM extends AbstractC22714AqG {
    public InterfaceC162697jC A00;
    public final C104494uz A01;
    public final C104524v2 A02;
    public final C104684vL A03;
    public final EAO A04;
    public final PurchaseHistoryControllerCoro A05;

    public C104694vM(C104494uz c104494uz, C104524v2 c104524v2, PurchaseHistoryControllerCoro purchaseHistoryControllerCoro, C104684vL c104684vL, C104634vF c104634vF, EAO eao) {
        super(c104634vF);
        this.A01 = c104494uz;
        this.A02 = c104524v2;
        this.A04 = eao;
        this.A05 = purchaseHistoryControllerCoro;
        this.A03 = c104684vL;
    }

    public final void A06(MI9 mi9, List list, Map map) {
        C62112rg c62112rgA0A;
        int i;
        C104524v2 c104524v2 = this.A02;
        List list2 = (List) AbstractC156277Un.A00(list).get(MJX.A0B.value);
        if (list2 == null) {
            list2 = C17700kr.A00;
        }
        LinkedHashMap linkedHashMap = map != null ? new LinkedHashMap(map) : C18N.A10();
        EnumC56835SXy enumC56835SXyA00 = TIA.A00(AbstractC93764aE.A0d(linkedHashMap));
        String strA01 = C104524v2.A01(c104524v2);
        B2I b2i = new B2I();
        b2i.A07(TraceFieldType.RequestID, strA01);
        b2i.A08(AbstractC44809L6o.A00(119), list2);
        boolean z = mi9.isError;
        InterfaceC12540aG interfaceC12540aG = c104524v2.A03;
        if (z) {
            c62112rgA0A = C18O.A0A(interfaceC12540aG, C18M.A00(1098));
            i = 24;
        } else {
            c62112rgA0A = C18O.A0A(interfaceC12540aG, C18M.A00(1100));
            i = 25;
        }
        C56332fO c56332fO = new C56332fO(c62112rgA0A, i);
        if (C0JZ.A00(c56332fO)) {
            c56332fO.A0C("session_id", C104524v2.A01(c104524v2));
            C104524v2.A05(enumC56835SXyA00, b2i, c56332fO, c104524v2, linkedHashMap);
            c56332fO.Beo();
        }
        C104494uz c104494uz = this.A01;
        if (!c104494uz.A03()) {
            super.A00.A08.AW6().A02.A04("payments_dcp_sync_required", mi9.isError);
        }
        C104634vF c104634vF = super.A00;
        C194959Hk c194959Hk = c104634vF.A00;
        if (c194959Hk == null || !c194959Hk.A00) {
            return;
        }
        if (c104494uz.A03()) {
            c104634vF.A08.AW6().A02.A04("payments_dcp_sync_required", mi9.isError);
        }
        MI9 mi92 = mi9.isError ? MI9.A0Q : MI9.A0R;
        InterfaceC162697jC interfaceC162697jC = this.A00;
        if (interfaceC162697jC != null) {
            interfaceC162697jC.CU3(mi92);
        }
    }

    public final void A07(InterfaceC162697jC interfaceC162697jC) {
        this.A00 = interfaceC162697jC;
        if (A03() == null) {
            MI9 mi9 = MI9.A06;
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            linkedHashMapA10.put(MJX.A07.value, "Payments are not enabled, BillingClient is null");
            A06(mi9, null, linkedHashMapA10);
            return;
        }
        AbstractC26547CfV.A00(this.A02, C0RG.A00, C05A.A0E());
        PurchaseHistoryControllerCoro purchaseHistoryControllerCoro = this.A05;
        NGU nguA03 = A03();
        C29977E3s c29977E3s = new C29977E3s(this, 27);
        AbstractC42681u7.A02(null, null, new C29049DmB(c29977E3s, (InterfaceC09350Kg) null, purchaseHistoryControllerCoro, nguA03, 24), purchaseHistoryControllerCoro.A04, 3);
    }
}
