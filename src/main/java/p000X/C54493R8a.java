package p000X;

import android.os.Bundle;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.papaya.client.type.PapayaRestrictions;
import com.facebook.papaya.p085fb.client.executor.analytics.genericwithdataloading.GenericAnalyticsExecutorFactoryWithDataloading;

/* renamed from: X.R8a, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54493R8a implements InterfaceC164607mT {
    @Override // p000X.InterfaceC164607mT
    public Bundle AnD() {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putBoolean("reuse_data", true);
        bundleA0G.putBoolean("encryption_enabled", true);
        bundleA0G.putString("data_namespace", "ccs");
        return bundleA0G;
    }

    @Override // p000X.InterfaceC164607mT
    public Class AnE() {
        return GenericAnalyticsExecutorFactoryWithDataloading.class;
    }

    @Override // p000X.InterfaceC164607mT
    public PapayaRestrictions AnG() {
        C1BN.A0A();
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        boolean zAc4 = mobileConfigUnsafeContext.Ac4(36312793145546503L);
        boolean zAc42 = mobileConfigUnsafeContext.Ac4(36312793145677577L);
        boolean zAc43 = mobileConfigUnsafeContext.Ac4(36312793145612040L);
        C118195hD c118195hD = new C118195hD();
        c118195hD.A01(EnumC118205hE.A02, AbstractC93754aD.A07(zAc4 ? 1 : 0));
        c118195hD.A01(EnumC118205hE.A03, AbstractC93754aD.A07(zAc42 ? 1 : 0));
        c118195hD.A01(EnumC118205hE.A0A, zAc43 ? 1L : 0L);
        return c118195hD.A00();
    }

    @Override // p000X.InterfaceC164607mT
    public boolean BX8() {
        C1BN.A0A();
        return C18N.A1X(C1CO.A08(), 2342153521745297823L);
    }

    @Override // p000X.InterfaceC164607mT
    public String getName() {
        C1BN.A0A();
        return C18O.A0k(C1CO.A08(), 36873462484959300L);
    }
}
