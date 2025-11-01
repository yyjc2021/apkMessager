package p000X;

import com.facebook.account.recovery.common.protocol.AccountRecoveryNewEmailsMethod$Params;
import com.facebook.account.recovery.common.protocol.AccountRecoveryNewEmailsMethodResult;
import java.util.HashMap;

/* renamed from: X.NpB */
/* loaded from: classes9.dex */
public final class C49489NpB implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "AccountRecoveryNewEmailsMethod";
    public final C0M4 A01 = AbstractC44811L6q.A0F();
    public final C0M4 A00 = C271818c.A00(67732);

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        AccountRecoveryNewEmailsMethod$Params accountRecoveryNewEmailsMethod$Params = (AccountRecoveryNewEmailsMethod$Params) obj;
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("device_id", AbstractC44812L6r.A12(this.A01));
        mapA0w.put("machine_id", AbstractC44812L6r.A11(this.A00));
        mapA0w.put("email", accountRecoveryNewEmailsMethod$Params.A00);
        mapA0w.put("email_confirm", accountRecoveryNewEmailsMethod$Params.A01);
        C864640t c864640tA0G = AbstractC44810L6p.A0G();
        c864640tA0G.A0D = C18M.A00(900);
        c864640tA0G.A02();
        c864640tA0G.A07(mapA0w);
        c864640tA0G.A0F = AbstractC10760Rg.A0Z(accountRecoveryNewEmailsMethod$Params.A02, "/new_emails");
        c864640tA0G.A06 = C0RG.A0C;
        c864640tA0G.A0E = "POST";
        return c864640tA0G.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        return AbstractC44814L6t.A0e(c867842a).A1G(AccountRecoveryNewEmailsMethodResult.class);
    }
}
