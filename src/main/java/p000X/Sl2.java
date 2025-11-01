package p000X;

/* loaded from: classes11.dex */
public final class Sl2 {
    public float A00;
    public long A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof Sl2) {
                Sl2 sl2 = (Sl2) obj;
                if (this.A01 != sl2.A01 || Float.compare(this.A00, sl2.A00) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36435HSq.A0B(AbstractC22358AkJ.A03(this.A01), this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DataPointAtTime(time=");
        sbA0k.append(this.A01);
        sbA0k.append(", dataPoint=");
        sbA0k.append(this.A00);
        return C18P.A0o(sbA0k);
    }
}
