package p000X;

/* loaded from: classes11.dex */
public final class SR6 extends AbstractC57713Stn {
    public AbstractC57711Stl A00;
    public SUV A01;

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof AbstractC57713Stn) {
                SUV suv = this.A01;
                SR6 sr6 = (SR6) ((AbstractC57713Stn) obj);
                SUV suv2 = sr6.A01;
                if (suv != null ? suv.equals(suv2) : suv2 == null) {
                    AbstractC57711Stl abstractC57711Stl = this.A00;
                    AbstractC57711Stl abstractC57711Stl2 = sr6.A00;
                    if (abstractC57711Stl == null) {
                        if (abstractC57711Stl2 == null) {
                        }
                    } else if (abstractC57711Stl.equals(abstractC57711Stl2)) {
                        return true;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((1000003 ^ AnonymousClass001.A00(this.A01)) * 1000003) ^ AbstractC93734aB.A02(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ClientInfo{clientType=");
        sbA0k.append(this.A01);
        sbA0k.append(", androidClientInfo=");
        return AbstractC165637oT.A0v(this.A00, sbA0k);
    }
}
