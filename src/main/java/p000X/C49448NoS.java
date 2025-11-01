package p000X;

import com.facebook.account.recovery.common.protocol.AccountRecoveryValidateFlashCallMethod$Params;
import com.facebook.account.recovery.common.protocol.AccountRecoveryValidateFlashCallMethod$Result;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;

/* renamed from: X.NoS */
/* loaded from: classes9.dex */
public final class C49448NoS implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "AccountRecoveryValidateFlashCallMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        AccountRecoveryValidateFlashCallMethod$Params accountRecoveryValidateFlashCallMethod$Params = (AccountRecoveryValidateFlashCallMethod$Params) obj;
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("cuid", accountRecoveryValidateFlashCallMethod$Params.A01);
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) accountRecoveryValidateFlashCallMethod$Params.A02);
        JSONArray jSONArrayA12 = AbstractC44810L6p.A12();
        Iterator<E> it = immutableListCopyOf.iterator();
        while (it.hasNext()) {
            jSONArrayA12.put(it.next());
        }
        mapA0w.put("encrypted_phone_numbers", jSONArrayA12.toString());
        mapA0w.put("cli", accountRecoveryValidateFlashCallMethod$Params.A00);
        C864640t c864640tA0G = AbstractC44810L6p.A0G();
        ECF.A1P(c864640tA0G, C18M.A00(903));
        c864640tA0G.A0F = "auth/flashcall_account_recovery";
        c864640tA0G.A02();
        c864640tA0G.A07(mapA0w);
        c864640tA0G.A06 = C0RG.A0C;
        c864640tA0G.A0L = true;
        return c864640tA0G.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        return AbstractC44814L6t.A0e(c867842a).A1G(AccountRecoveryValidateFlashCallMethod$Result.class);
    }
}
