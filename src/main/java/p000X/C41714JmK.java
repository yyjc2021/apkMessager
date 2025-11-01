package p000X;

/* renamed from: X.JmK, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41714JmK {
    public final InterfaceC163537kc A00;
    public final C2CD A01;
    public final String A02;

    public C41714JmK(C2CD c2cd) {
        this.A02 = "png";
        this.A00 = null;
        C2N6.A07(c2cd, "imageRequest");
        this.A01 = c2cd;
    }

    public C41714JmK(JS1 js1) {
        this.A02 = js1.A02;
        this.A00 = js1.A00;
        C2CD c2cd = js1.A01;
        C2N6.A07(c2cd, "imageRequest");
        this.A01 = c2cd;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C41714JmK) {
                C41714JmK c41714JmK = (C41714JmK) obj;
                if (!C24750yX.areEqual(this.A02, c41714JmK.A02) || !C24750yX.areEqual(this.A00, c41714JmK.A00) || !C24750yX.areEqual(this.A01, c41714JmK.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A04(this.A00, C2N6.A03(this.A02)));
    }
}
