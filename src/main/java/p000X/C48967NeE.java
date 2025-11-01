package p000X;

import java.net.URI;

/* renamed from: X.NeE, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48967NeE implements InterfaceC50501OVs {
    public final String A00;
    public final String A01;
    public final URI A02;

    public C48967NeE(URI uri) {
        this.A02 = uri;
        this.A00 = uri.getScheme();
        String schemeSpecificPart = uri.getSchemeSpecificPart();
        C24750yX.A0C(schemeSpecificPart);
        this.A01 = schemeSpecificPart;
        uri.getPath();
    }

    @Override // p000X.InterfaceC50501OVs
    public String BBw() {
        return this.A00;
    }

    @Override // p000X.InterfaceC50501OVs
    public String BBx() {
        return this.A01;
    }

    public String toString() {
        return C24750yX.A03(this.A02);
    }
}
