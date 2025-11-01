package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.papaya.client.type.PapayaRestrictions;
import com.facebook.papaya.p085fb.client.executor.analytics.mldw.AnalyticsMldwExecutorFactory;
import com.facebook.storage.cask.fbapps.FBCask;

/* renamed from: X.5h6 */
/* loaded from: classes4.dex */
public final class C118135h6 implements InterfaceC164607mT {
    @Override // p000X.InterfaceC164607mT
    public Bundle AnD() {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putInt("mldw_product", 0);
        FbUserSession fbUserSessionA02 = C1BN.A02();
        FBCask fBCask = (FBCask) C272118f.A01(131131);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        bundleA0G.putString("mldw_store_path", AbstractC10760Rg.A0Z(fBCask.A01(fbUserSessionA02, 866422773).getAbsolutePath(), "/mldw_messenger_test_store.db"));
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        bundleA0G.putString("mldw_feature_group_id", mobileConfigUnsafeContext.BGD(36879840496714729L));
        bundleA0G.putInt("mldw_feature_version", (int) mobileConfigUnsafeContext.AxI(36598365520138776L));
        bundleA0G.putBoolean("enforce_secure_aggregation", mobileConfigUnsafeContext.Ac4(36316890545008512L));
        bundleA0G.putBoolean("validate_enclave_binary_identifiers", mobileConfigUnsafeContext.Ac4(36316890545270658L));
        bundleA0G.putInt("min_kanon_threshold", (int) mobileConfigUnsafeContext.AxI(36598365521908253L));
        bundleA0G.putFloat("max_epsilon", (float) mobileConfigUnsafeContext.AkJ(37161315475194339L));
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
        return C18N.A1X(C1CO.A08(), 36316890543239031L);
    }

    @Override // p000X.InterfaceC164607mT
    public String getName() {
        C1BN.A0A();
        return C18O.A0k(C1CO.A08(), 36879840496780266L);
    }
}
