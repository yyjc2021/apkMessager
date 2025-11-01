package p000X;

import com.facebook.account.recovery.common.protocol.AccountRecoveryLaraEndpointMethod$Params;
import com.facebook.account.recovery.common.protocol.AccountRecoveryLaraEndpointMethod$Result;
import java.util.HashMap;

/* renamed from: X.NpR */
/* loaded from: classes9.dex */
public final class C49498NpR implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "AccountRecoveryLaraEndpointMethod";
    public final C0M4 A01 = AbstractC44811L6q.A0F();
    public final C0M4 A02 = C271818c.A00(49240);
    public final C0M4 A00 = C271818c.A00(49161);

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        AccountRecoveryLaraEndpointMethod$Params accountRecoveryLaraEndpointMethod$Params = (AccountRecoveryLaraEndpointMethod$Params) obj;
        HashMap mapA0w = AnonymousClass001.A0w();
        String str = accountRecoveryLaraEndpointMethod$Params.A00;
        mapA0w.put("cuid", str);
        mapA0w.put("device_id", AbstractC44812L6r.A12(this.A01));
        mapA0w.put("sfdid", accountRecoveryLaraEndpointMethod$Params.A03);
        mapA0w.put("fdid", accountRecoveryLaraEndpointMethod$Params.A01);
        mapA0w.put("open_id_email", accountRecoveryLaraEndpointMethod$Params.A02);
        C57261Sjt c57261SjtA08 = AbstractC36435HSq.A13(this.A02).A08(C1BN.A06(C18Q.A09()), "account_recovery_search");
        if (C97454hG.A00((C97454hG) this.A00.get())) {
            mapA0w.put("encrypted_msisdn", c57261SjtA08 != null ? c57261SjtA08.A02 : "");
        }
        C864640t c864640tA0G = AbstractC44810L6p.A0G();
        ECF.A1P(c864640tA0G, C18M.A00(899));
        c864640tA0G.A0F = AbstractC10760Rg.A0Z(str, "/lara");
        c864640tA0G.A02();
        c864640tA0G.A07(mapA0w);
        c864640tA0G.A06 = C0RG.A0C;
        c864640tA0G.A0L = true;
        return c864640tA0G.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        return AbstractC44814L6t.A0e(c867842a).A1G(AccountRecoveryLaraEndpointMethod$Result.class);
    }
}
