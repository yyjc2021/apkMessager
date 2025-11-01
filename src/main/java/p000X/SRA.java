package p000X;

/* loaded from: classes11.dex */
public final class SRA extends AbstractC57716Stq {
    public SUY A00;
    public SUW A01;

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof AbstractC57716Stq) {
                SUW suw = this.A01;
                SRA sra = (SRA) ((AbstractC57716Stq) obj);
                SUW suw2 = sra.A01;
                if (suw != null ? suw.equals(suw2) : suw2 == null) {
                    SUY suy = this.A00;
                    SUY suy2 = sra.A00;
                    if (suy == null) {
                        if (suy2 == null) {
                        }
                    } else if (suy.equals(suy2)) {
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
        sbA0k.append("NetworkConnectionInfo{networkType=");
        sbA0k.append(this.A01);
        sbA0k.append(", mobileSubtype=");
        return AbstractC165637oT.A0v(this.A00, sbA0k);
    }
}
