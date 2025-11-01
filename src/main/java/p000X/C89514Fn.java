package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.inject.FbInjector;
import com.facebook.push.adm.ADMBroadcastReceiver;
import com.facebook.push.adm.ADMBroadcastReceiverJobBase;
import com.facebook.push.adm.ADMJobIntentService;
import com.facebook.push.adm.ADMService;
import com.facebook.push.adm.MessageAlertReceiver;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.4Fn */
/* loaded from: classes3.dex */
public final class C89514Fn implements InterfaceC164867mt {
    public final C0M4 A00 = new C271818c(131215);
    public final C0M4 A01 = new C271818c(49268);
    public final C83233tX A02 = (C83233tX) C272118f.A01(32877);

    @NeverInline
    public C89514Fn() {
    }

    @Override // p000X.InterfaceC164867mt
    public void AEu() {
        if (BbZ()) {
            FbUserSession fbUserSessionA01 = C1BN.A01();
            if (((FbUserSessionImpl) fbUserSessionA01).A04) {
                return;
            }
            ((L8W) this.A00.get()).A02(fbUserSessionA01, false);
        }
    }

    @Override // p000X.InterfaceC164867mt
    public void AQW() {
        try {
            if (BbZ()) {
                this.A02.A04("com.amazon.device.messaging", MessageAlertReceiver.A00 ? ADMBroadcastReceiverJobBase.class : ADMBroadcastReceiver.class, MessageAlertReceiver.class, ADMService.class, ADMJobIntentService.class);
            }
        } catch (NoClassDefFoundError unused) {
        }
    }

    @Override // p000X.InterfaceC164867mt
    public void AVQ() {
    }

    @Override // p000X.InterfaceC164867mt
    public EnumC32161Yh BDM() {
        return EnumC32161Yh.ADM;
    }

    @Override // p000X.InterfaceC164867mt
    public boolean BbZ() {
        return this.A02.A05(EnumC32161Yh.ADM);
    }

    @Override // p000X.InterfaceC164867mt
    public void Cmd() {
        if (BbZ()) {
            ((L8W) this.A00.get()).A02(C1BN.A01(), true);
        }
    }

    @Override // p000X.InterfaceC164867mt
    public void Cr0(String str) {
        if (!BbZ() || AbstractC29281Ij.A0A((String) AbstractC272018e.A07(FbInjector.A00(), 66274))) {
            return;
        }
        C1BN.A0B();
        L8W l8w = (L8W) this.A00.get();
        l8w.A02.A05(FbInjector.A00(), l8w.A04, EnumC32161Yh.ADM, l8w.A06).A02(str, 604800L, 172800L);
    }

    @Override // p000X.InterfaceC164867mt
    public void DH5(String str, boolean z) {
        if (BbZ()) {
            ((C5JA) this.A01.get()).A0A(EnumC32161Yh.ADM, str, z);
        }
    }
}
