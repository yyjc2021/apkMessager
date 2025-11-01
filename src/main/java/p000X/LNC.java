package p000X;

/* loaded from: classes9.dex */
public final class LNC extends AbstractC48391N2e {
    public final String A00;

    public LNC(String str, String str2) {
        super(str);
        this.A00 = str2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof LNC)) {
            return false;
        }
        LNC lnc = (LNC) obj;
        if (!super.A00.equals(((AbstractC48391N2e) lnc).A00)) {
            return false;
        }
        String str = this.A00;
        String str2 = lnc.A00;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (str2 == null || str.compareTo(str2) != 0) {
            return false;
        }
        return true;
    }
}
