package p000X;

/* renamed from: X.4T6, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4T6 {
    public int A00;
    public C4SD A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4T6) {
                C4T6 c4t6 = (C4T6) obj;
                if (this.A01 != c4t6.A01 || this.A00 != c4t6.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A01.hashCode() * 31) + this.A00;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("QPLEventPayload(type=");
        sbA0k.append(this.A01);
        sbA0k.append(AbstractC93724aA.A00(53));
        sbA0k.append(this.A00);
        return C18P.A0o(sbA0k);
    }
}
