package p000X;

/* renamed from: X.TFc */
/* loaded from: classes11.dex */
public final class C58431TFc {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C58431TFc) {
                C58431TFc c58431TFc = (C58431TFc) obj;
                String str = this.A00;
                String str2 = c58431TFc.A00;
                if (str == null ? str2 == null : str.equals(str2)) {
                    String str3 = this.A01;
                    String str4 = c58431TFc.A01;
                    if (str3 != null) {
                        if (!str3.equals(str4)) {
                            return false;
                        }
                    } else if (str4 == null) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.A00;
        int iA05 = str != null ? AbstractC93734aB.A05(str, 527) : 17;
        String str2 = this.A01;
        return str2 != null ? AbstractC93734aB.A05(str2, iA05 * 31) : iA05;
    }
}
