package p000X;

/* loaded from: classes8.dex */
public final class J95 {
    public InterfaceC44570Kyq A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof J95) {
                J95 j95 = (J95) obj;
                if (!C24750yX.areEqual(this.A01, j95.A01) || !C24750yX.areEqual(this.A00, j95.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A03(this.A01) + AnonymousClass001.A00(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BloksStackFrame(offset=");
        sbA0k.append(this.A01);
        sbA0k.append(", nextFrame=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
