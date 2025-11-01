package p000X;

/* loaded from: classes11.dex */
public final class SR3 extends AbstractC56858SZa {
    public SU6 A00;
    public Object A01;

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof AbstractC56858SZa) {
                SR3 sr3 = (SR3) ((AbstractC56858SZa) obj);
                if (!this.A01.equals(sr3.A01) || !this.A00.equals(sr3.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((-721379959) ^ this.A01.hashCode()) * 1000003) ^ this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        AbstractC36440HSv.A1R(sbA0k, "Event{code=");
        sbA0k.append(AbstractC93724aA.A00(106));
        sbA0k.append(this.A01);
        sbA0k.append(AbstractC165597oP.A00(119));
        return AbstractC165637oT.A0v(this.A00, sbA0k);
    }
}
