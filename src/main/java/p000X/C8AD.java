package p000X;

/* renamed from: X.8AD, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8AD extends C8AB {
    public String A00;
    public C03R A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C8AD) {
                C8AD c8ad = (C8AD) obj;
                if (!C24750yX.areEqual(this.A00, c8ad.A00) || !C24750yX.areEqual(this.A01, c8ad.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, AbstractC93734aB.A03(this.A00));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DateDetected(date=");
        sbA0k.append(this.A00);
        sbA0k.append(AnonymousClass000.A00(158));
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
