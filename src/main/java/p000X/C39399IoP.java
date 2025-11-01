package p000X;

/* renamed from: X.IoP, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39399IoP extends AbstractC40094J0i {
    public float A00;
    public int A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39399IoP) {
                C39399IoP c39399IoP = (C39399IoP) obj;
                if (this.A01 != c39399IoP.A01 || Float.compare(this.A00, c39399IoP.A00) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36435HSq.A0B(this.A01 * 31, this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("WithBorder(color=");
        sbA0k.append(this.A01);
        sbA0k.append(", widthDp=");
        sbA0k.append(this.A00);
        return C18P.A0o(sbA0k);
    }
}
