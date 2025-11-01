package p000X;

import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.zero.rewritenative.ZeroNativeRequestInterceptor;

/* renamed from: X.2mG */
/* loaded from: classes2.dex */
public final class C59342mG implements C4EA {
    public ZeroNativeRequestInterceptor A00 = null;
    public C59352mH A01 = null;

    public C59352mH A00() {
        C59352mH c59352mH = this.A01;
        if (c59352mH != null) {
            return c59352mH;
        }
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C59352mH c59352mH2 = new C59352mH();
        C1DO c1doA01 = C1DO.A01(new C1DO());
        c1doA01.A05 = true;
        c59352mH2.A00 = ((MobileConfigUnsafeContext) interfaceC90164IoA08).AcD(c1doA01, 36319497585573227L);
        this.A01 = c59352mH2;
        return c59352mH2;
    }

    @Override // p000X.C4EA
    public int Afn() {
        return 53190;
    }

    @Override // p000X.C4EA
    public void Bx0() {
        if (this.A00 != null) {
            C1BN.A0D(FbInjector.A00());
            this.A00.nativeInterceptorExperimentConfigUpdated(A00());
        }
    }
}
