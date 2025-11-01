package p000X;

import android.os.Bundle;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.papaya.client.type.PapayaRestrictions;
import com.facebook.papaya.p085fb.client.executor.analytics.mldw.AnalyticsMldwExecutorFactory;
import com.facebook.storage.cask.fbapps.FBCask;

/* renamed from: X.5h5 */
/* loaded from: classes4.dex */
public final class C118125h5 implements InterfaceC164607mT {
    @Override // p000X.InterfaceC164607mT
    public Bundle AnD() {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putInt("mldw_product", 9);
        bundleA0G.putString("mldw_store_path", AbstractC10760Rg.A0Z(((FBCask) C272118f.A01(131131)).A01(C1BN.A02(), 866422773).getAbsolutePath(), "/mldw_messenger_wellbeing_store.db"));
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        bundleA0G.putString("mldw_feature_group_id", mobileConfigUnsafeContext.BGD(36879840496387048L));
        bundleA0G.putInt("mldw_feature_version", (int) mobileConfigUnsafeContext.AxI(36598365519745559L));
        bundleA0G.putBoolean("enforce_secure_aggregation", true);
        bundleA0G.putBoolean("validate_enclave_binary_identifiers", true);
        bundleA0G.putInt("min_kanon_threshold", 100);
        bundleA0G.putFloat("max_epsilon", 1.0f);
        return bundleA0G;
    }

    @Override // p000X.InterfaceC164607mT
    public Class AnE() {
        return AnalyticsMldwExecutorFactory.class;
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
        return C18N.A1X(C1CO.A08(), 36316890542518131L);
    }

    @Override // p000X.InterfaceC164607mT
    public String getName() {
        C1BN.A0A();
        return C18O.A0k(C1CO.A08(), 36879840495993831L);
    }
}
