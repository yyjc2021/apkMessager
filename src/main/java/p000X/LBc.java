package p000X;

import android.net.Uri;

/* loaded from: classes9.dex */
public final class LBc implements InterfaceC50501OVs {
    public final Uri A00;
    public final String A01;
    public final String A02;

    public LBc(Uri uri) {
        this.A00 = uri;
        this.A01 = uri.getScheme();
        String schemeSpecificPart = uri.getSchemeSpecificPart();
        C24750yX.A0C(schemeSpecificPart);
        this.A02 = schemeSpecificPart;
        uri.getPath();
    }

    @Override // p000X.InterfaceC50501OVs
    public String BBw() {
        return this.A01;
    }

    @Override // p000X.InterfaceC50501OVs
    public String BBx() {
        return this.A02;
    }

    public String toString() {
        return C24750yX.A03(this.A00);
    }
}
