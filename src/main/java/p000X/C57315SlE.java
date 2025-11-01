package p000X;

/* renamed from: X.SlE, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57315SlE {
    public float A00;
    public float A01;
    public float A02;
    public float A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C57315SlE) {
                C57315SlE c57315SlE = (C57315SlE) obj;
                if (this.A00 != c57315SlE.A00 || this.A01 != c57315SlE.A01 || this.A02 != c57315SlE.A02 || this.A03 != c57315SlE.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36435HSq.A0B(C18N.A01(C18N.A01(AbstractC36435HSq.A09(this.A00), this.A01), this.A02), this.A03);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RippleAlpha(draggedAlpha=");
        sbA0k.append(this.A00);
        sbA0k.append(", focusedAlpha=");
        sbA0k.append(this.A01);
        sbA0k.append(", hoveredAlpha=");
        sbA0k.append(this.A02);
        sbA0k.append(", pressedAlpha=");
        sbA0k.append(this.A03);
        return C18P.A0o(sbA0k);
    }
}
