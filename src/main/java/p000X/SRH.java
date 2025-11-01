package p000X;

/* loaded from: classes11.dex */
public final class SRH extends AbstractC57719Stt {
    public long A00;
    public AbstractC57227SjE A01;
    public AbstractC57228SjF A02;

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof AbstractC57719Stt) {
                SRH srh = (SRH) ((AbstractC57719Stt) obj);
                if (this.A00 != srh.A00 || !this.A02.equals(srh.A02) || !this.A01.equals(srh.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((1000003 ^ C18O.A00(this.A00)) * 1000003) ^ this.A02.hashCode()) * 1000003) ^ this.A01.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PersistedEvent{id=");
        sbA0k.append(this.A00);
        sbA0k.append(", transportContext=");
        sbA0k.append(this.A02);
        sbA0k.append(AbstractC76793hO.A00(106));
        return AbstractC165637oT.A0v(this.A01, sbA0k);
    }
}
