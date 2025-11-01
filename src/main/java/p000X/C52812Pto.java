package p000X;

/* renamed from: X.Pto, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52812Pto {
    public C132726Lz A00;
    public Long A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C52812Pto) {
                C52812Pto c52812Pto = (C52812Pto) obj;
                if (!C51454Otb.A03(this.A00, c52812Pto.A00) || !this.A01.equals(c52812Pto.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        C132726Lz c132726Lz = this.A00;
        return ((((((AnonymousClass002.A03(c132726Lz.A04, 527) + c132726Lz.A00) * 31) + c132726Lz.A01) * 31) + c132726Lz.A02) * 31) + this.A01.intValue();
    }
}
