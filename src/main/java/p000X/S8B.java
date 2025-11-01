package p000X;

/* loaded from: classes11.dex */
public final class S8B extends AbstractC58737Tbo {
    public TFq A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof S8B) {
                S8B s8b = (S8B) obj;
                if (!C24750yX.areEqual(this.A01, s8b.A01) || !C24750yX.areEqual(this.A00, s8b.A00)) {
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
        return AbstractC93764aE.A0b("LinkAnnotation.Url(url=", this.A01);
    }
}
