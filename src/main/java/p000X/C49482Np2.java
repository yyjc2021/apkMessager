package p000X;

import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.Np2 */
/* loaded from: classes9.dex */
public final class C49482Np2 implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "AuthMessengerOnlyMigrateAccountMethod";
    public final C0M4 A00 = AbstractC44811L6q.A0F();

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        C46791MPx c46791MPx = (C46791MPx) obj;
        ArrayList arrayListA0u = AnonymousClass001.A0u(2);
        String str = c46791MPx.A01;
        if (str != null) {
            arrayListA0u.add(new BasicNameValuePair("target_user_id", str));
        }
        String str2 = c46791MPx.A00;
        if (str2 != null) {
            arrayListA0u.add(new BasicNameValuePair("target_session_token", str2));
        }
        C864640t c864640tA0M = ECK.A0M(new BasicNameValuePair("device_id", AbstractC44812L6r.A12(this.A00)), arrayListA0u);
        ECF.A1P(c864640tA0M, "messenger_only_migrate_account");
        return AbstractC44813L6s.A0E(c864640tA0M, "/me/messenger_only_account_migrations", arrayListA0u);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        AbstractC38141kx abstractC38141kxA0h = ECG.A0h(c867842a);
        C0FA.A0L(abstractC38141kxA0h.A0G("logout_success"), false);
        C0FA.A0L(abstractC38141kxA0h.A0G("migration_pending"), false);
        return new MMQ();
    }
}
