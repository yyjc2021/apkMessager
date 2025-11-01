package p000X;

import com.facebook.rsys.log.gen.RslogApi;

/* renamed from: X.9hJ */
/* loaded from: classes5.dex */
public final class C201509hJ {
    public InterfaceC186898qn A00;
    public InterfaceC22218Ahv A01;
    public C176418Lo A02;
    public boolean A03;

    public final void A00() {
        RslogApi.CProxy.consoleLog(0, "AndroidAudioManager: restoreAfterCall");
        this.A00.AF7(true, true);
        C176418Lo c176418Lo = this.A02;
        if (c176418Lo != null) {
            c176418Lo.A01();
        }
        this.A00.BsZ();
    }

    public final void A01(boolean z) {
        RslogApi.CProxy.consoleLog(0, "AndroidAudioManager: setupForCall");
        this.A00.C9E(z);
        C176418Lo c176418Lo = this.A02;
        if (c176418Lo != null && !c176418Lo.A03()) {
            this.A01.AMZ("AndroidAudioManager", "Failed to acquire audio focus.", new Object[0]);
        }
        this.A00.DHc(C8CA.A03);
    }
}
