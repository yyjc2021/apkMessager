package p000X;

import com.facebook.account.login.encryption.protocol.PasswordEncryptionKeyFetchMethod$Params;
import com.facebook.account.login.encryption.protocol.PasswordEncryptionKeyFetchResult;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.google.common.base.Preconditions;
import java.util.HashMap;

/* renamed from: X.Noz */
/* loaded from: classes9.dex */
public final class C49479Noz implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "PasswordEncryptionKeyFetchMethod";
    public final C0M4 A00 = AbstractC44811L6q.A0F();

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        PasswordEncryptionKeyFetchMethod$Params passwordEncryptionKeyFetchMethod$Params = (PasswordEncryptionKeyFetchMethod$Params) obj;
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("flow", passwordEncryptionKeyFetchMethod$Params.A01);
        mapA0w.put("device_id", AbstractC44812L6r.A12(this.A00));
        mapA0w.put(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, Integer.valueOf(passwordEncryptionKeyFetchMethod$Params.A00));
        C864640t c864640tA0G = AbstractC44810L6p.A0G();
        AbstractC44810L6p.A1F(c864640tA0G, "pwdKeyFetch");
        c864640tA0G.A0F = "/pwd_key_fetch";
        c864640tA0G.A07(mapA0w);
        return AbstractC44812L6r.A0U(c864640tA0G, C0RG.A0C);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        Object objA1G = c867842a.A00().A1G(PasswordEncryptionKeyFetchResult.class);
        Preconditions.checkNotNull(objA1G, AbstractC36434HSp.A00(215));
        return objA1G;
    }
}
