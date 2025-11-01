package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.zero.zerobalance.ping.ZeroBalancePingController;

/* renamed from: X.4Ih */
/* loaded from: classes3.dex */
public final class C90094Ih implements InterfaceC164867mt, InterfaceC76143eZ, C45K {
    public final C0M4 A00 = new C271818c(49269);
    public final C83233tX A01 = (C83233tX) C272118f.A01(32877);

    public C90094Ih() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324900654372846L)) {
            ((ZeroBalancePingController) C272118f.A01(16825)).A06(this);
            ((AbstractC90794Lp) C272118f.A01(98397)).A0K(this);
        }
    }

    @Override // p000X.InterfaceC164867mt
    public void AEu() {
        if (BbZ()) {
            ((C5JB) this.A00.get()).A00(C1BN.A01(), false);
        }
    }

    @Override // p000X.InterfaceC164867mt
    public void AQW() {
    }

    @Override // p000X.InterfaceC164867mt
    public void AVQ() {
    }

    @Override // p000X.InterfaceC164867mt
    public EnumC32161Yh BDM() {
        return EnumC32161Yh.FBNS;
    }

    @Override // p000X.InterfaceC164867mt
    public boolean BbZ() {
        return this.A01.A05(EnumC32161Yh.FBNS);
    }

    @Override // p000X.InterfaceC164867mt
    public void Cmd() {
        if (BbZ()) {
            ((C5JB) this.A00.get()).A00(C1BN.A01(), true);
        }
    }

    @Override // p000X.InterfaceC164867mt
    public void Cr0(String str) {
        if (BbZ()) {
            C1BN.A0B();
            C5JB c5jb = (C5JB) this.A00.get();
            C61612qq c61612qq = c5jb.A00;
            Context contextA00 = FbInjector.A00();
            EnumC32161Yh enumC32161Yh = EnumC32161Yh.FBNS;
            C5JF.A00(c61612qq.A05(contextA00, ((C32151Yg) c5jb.A02.get()).A00(enumC32161Yh), enumC32161Yh, c5jb.A04), str, -1L, true);
        }
    }

    @Override // p000X.InterfaceC164867mt
    public void DH5(String str, boolean z) {
        if (BbZ()) {
            ((C5JB) this.A00.get()).A01(str, z);
        }
    }

    @Override // p000X.InterfaceC76143eZ
    public void onAfterDialtoneStateChanged(boolean z, Context context) {
        C1BN.A0G(AbstractC272018e.A07(context, 65552));
        if (C18N.A1X(AbstractC76803hP.A0B((InterfaceC90234Iy) AbstractC272018e.A05(65552)), 36324900654372846L)) {
            AEu();
        }
    }

    @Override // p000X.InterfaceC76143eZ
    public void onBeforeDialtoneStateChanged(boolean z) {
    }

    @Override // p000X.C45K
    public void onDetectionFinished(EnumC57432hl enumC57432hl, String str, Context context) {
        C1BN.A0G(AbstractC272018e.A07(context, 65552));
        if (C18N.A1X(AbstractC76803hP.A0B((InterfaceC90234Iy) AbstractC272018e.A05(65552)), 36324900654372846L)) {
            AEu();
        }
    }
}
