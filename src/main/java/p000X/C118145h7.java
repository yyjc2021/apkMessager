package p000X;

import android.os.Bundle;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.papaya.client.type.PapayaRestrictions;
import com.facebook.papaya.p085fb.client.executor.analytics.mldwfalco.AnalyticsMldwFalcoExecutorFactory;
import com.facebook.storage.cask.fbapps.FBCask;

/* renamed from: X.5h7 */
/* loaded from: classes4.dex */
public final class C118145h7 implements InterfaceC164607mT {
    @Override // p000X.InterfaceC164607mT
    public Bundle AnD() {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("mldw_store_path", AbstractC10760Rg.A0Z(((FBCask) C272118f.A01(131131)).A01(C1BN.A02(), 866422773).getCanonicalPath(), "/falco.db"));
        bundleA0G.putBoolean("enforce_secure_aggregation", C18N.A1X(C1CO.A08(), 36316890544942975L));
        bundleA0G.putBoolean("validate_enclave_binary_identifiers", C18N.A1X(C1CO.A08(), 36316890544615294L));
        bundleA0G.putInt("min_kanon_threshold", C18N.A08(C1CO.A08(), 36598365521580572L));
        bundleA0G.putFloat("max_epsilon", (float) ((MobileConfigUnsafeContext) C1CO.A08()).AkJ(37161315474932194L));
        return bundleA0G;
    }

    @Override // p000X.InterfaceC164607mT
    public Class AnE() {
        return AnalyticsMldwFalcoExecutorFactory.class;
    }

    @Override // p000X.InterfaceC164607mT
    public PapayaRestrictions AnG() {
        C1BN.A0A();
        boolean zA1X = C18N.A1X(C1CO.A08(), 2342159899754508141L);
        C118195hD c118195hD = new C118195hD();
        c118195hD.A01(EnumC118205hE.A02, 0L);
        c118195hD.A01(EnumC118205hE.A03, AbstractC93754aD.A07(zA1X ? 1 : 0));
        c118195hD.A01(EnumC118205hE.A0A, 0L);
        return c118195hD.A00();
    }

    @Override // p000X.InterfaceC164607mT
    public boolean BX8() {
        C1BN.A0A();
        return C18N.A1X(C1CO.A08(), 36316890543828858L);
    }

    @Override // p000X.InterfaceC164607mT
    public String getName() {
        C1BN.A0A();
        return C18O.A0k(C1CO.A08(), 36879840497173483L);
    }
}
