package p000X;

import android.os.Bundle;

/* loaded from: classes9.dex */
public final class Nz3 implements InterfaceC50615ObV {
    public final /* synthetic */ Bundle A00;

    public Nz3(Bundle bundle) {
        this.A00 = bundle;
    }

    @Override // p000X.InterfaceC50615ObV
    public String AhP() {
        return this.A00.getString("sandboxCtaButtonString");
    }

    @Override // p000X.InterfaceC50615ObV
    public String AhQ() {
        return this.A00.getString("sandboxCtaRedirectUrl");
    }

    @Override // p000X.InterfaceC50615ObV
    public String B7a() {
        return this.A00.getString("sandboxPrivacyAudienceString");
    }
}
