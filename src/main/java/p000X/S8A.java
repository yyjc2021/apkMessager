package p000X;

/* loaded from: classes11.dex */
public final class S8A extends AbstractC58737Tbo {
    public TFq A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof S8A) {
                S8A s8a = (S8A) obj;
                if (!C24750yX.areEqual(this.A01, s8a.A01) || !C24750yX.areEqual(this.A00, s8a.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (AbstractC93734aB.A03(this.A01) + AnonymousClass001.A03(this.A00)) * 31;
    }

    public String toString() {
        return AbstractC93764aE.A0b("LinkAnnotation.Clickable(tag=", this.A01);
    }
}
