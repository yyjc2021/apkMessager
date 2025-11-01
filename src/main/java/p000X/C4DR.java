package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.push.fbnslite.FbPushSdkFbnsReceiverShim;
import com.facebook.zero.zerobalance.ping.ZeroBalancePingController;

/* renamed from: X.4DR */
/* loaded from: classes3.dex */
public final class C4DR implements InterfaceC164867mt, InterfaceC76143eZ, C45K {
    public final boolean A01;
    public final Context A02;
    public final C273418w A00 = C273518x.A00(131217);
    public final C83233tX A03 = (C83233tX) C272118f.A01(32877);

    public C4DR() {
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        this.A02 = contextA00;
        boolean zAc4 = ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) C273518x.A00(131091).A00.get())).Ac4(36324900654372846L);
        this.A01 = zAc4;
        contextA00.getPackageName();
        if (zAc4) {
            ((ZeroBalancePingController) C273518x.A00(16825).A00.get()).A06(this);
            ((AbstractC90794Lp) C273518x.A00(98397).A00.get()).A0K(this);
        }
    }

    @Override // p000X.InterfaceC164867mt
    public void AEu() {
        if (BbZ()) {
            ((C5J8) C273418w.A0D(this.A00)).A03(C1BN.A08(C273318u.A05(this.A02, 65552)), false);
        }
    }

    @Override // p000X.InterfaceC164867mt
    public void AQW() {
        if (BbZ()) {
            this.A03.A04("com.facebook.orca", FbPushSdkFbnsReceiverShim.class);
        }
    }

    @Override // p000X.InterfaceC164867mt
    public void AVQ() {
    }

    @Override // p000X.InterfaceC164867mt
    public EnumC32161Yh BDM() {
        return EnumC32161Yh.FBNS_LITE;
    }

    @Override // p000X.InterfaceC164867mt
    public boolean BbZ() {
        return this.A03.A05(EnumC32161Yh.FBNS_LITE);
    }

    @Override // p000X.InterfaceC164867mt
    public void Cmd() {
        if (BbZ()) {
            ((C5J8) C273418w.A0D(this.A00)).A03(C1BN.A08(C273318u.A05(this.A02, 65552)), true);
        }
    }

    @Override // p000X.InterfaceC164867mt
    public void Cr0(String str) {
        if (BbZ()) {
            C5J8 c5j8 = (C5J8) this.A00.A00.get();
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552);
            FbUserSession fbUserSession = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            C61612qq c61612qq = c5j8.A01;
            Context context = c5j8.A00;
            EnumC32161Yh enumC32161Yh = EnumC32161Yh.FBNS_LITE;
            C5JF.A00(c61612qq.A05(context, ((C32151Yg) c5j8.A02.get()).A00(enumC32161Yh), enumC32161Yh, c5j8.A04), str, -1L, true);
        }
    }

    @Override // p000X.InterfaceC164867mt
    public void DH5(String str, boolean z) {
        if (BbZ()) {
            ((C5J8) C273418w.A0D(this.A00)).A05(str, z);
        }
    }

    @Override // p000X.InterfaceC76143eZ
    public void onAfterDialtoneStateChanged(boolean z, Context context) {
        C24750yX.A0G(context, 1);
        C1BN.A0G(AbstractC76803hP.A0G(context));
        if (this.A01) {
            AEu();
        }
    }

    @Override // p000X.InterfaceC76143eZ
    public void onBeforeDialtoneStateChanged(boolean z) {
    }

    @Override // p000X.C45K
    public void onDetectionFinished(EnumC57432hl enumC57432hl, String str, Context context) {
        C24750yX.A0G(context, 2);
        C1BN.A0G(AbstractC76803hP.A0G(context));
        if (this.A01) {
            AEu();
        }
    }
}
