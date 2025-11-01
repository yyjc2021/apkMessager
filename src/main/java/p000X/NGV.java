package p000X;

/* loaded from: classes9.dex */
public final class NGV {
    public final int A00;
    public final int A01;
    public final int A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final boolean A06;

    /* JADX WARN: Removed duplicated region for block: B:44:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public NGV(String str, String str2, String str3, int i, int i2, boolean z) {
        C18P.A1I(str, str2);
        this.A04 = str;
        this.A05 = str2;
        this.A06 = z;
        this.A02 = i;
        this.A03 = str3;
        this.A01 = i2;
        int i3 = 5;
        String strA0t = AbstractC93754aD.A0t(str2);
        if (AbstractC18130li.A0V(strA0t, "INT", false)) {
            i3 = 3;
        } else if (AbstractC18130li.A0V(strA0t, "CHAR", false) || AbstractC18130li.A0V(strA0t, "CLOB", false) || AbstractC18130li.A0V(strA0t, "TEXT", false)) {
            i3 = 2;
        } else if (!AbstractC18130li.A0V(strA0t, "BLOB", false)) {
            if (AbstractC18130li.A0V(strA0t, "REAL", false) || AbstractC18130li.A0V(strA0t, "FLOA", false)) {
                i3 = 4;
            } else {
                i3 = 1;
                if (AbstractC18130li.A0V(strA0t, "DOUB", false)) {
                }
            }
        }
        this.A00 = i3;
    }

    public static final boolean A00(String str, String str2) {
        if (str.equals(str2)) {
            return true;
        }
        int length = str.length();
        if (length != 0) {
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i < length) {
                    char cCharAt = str.charAt(i);
                    int i4 = i3 + 1;
                    if (i3 != 0) {
                        if (cCharAt != '(') {
                            if (cCharAt == ')' && i2 - 1 == 0 && i3 != length - 1) {
                                return false;
                            }
                        }
                        i++;
                        i3 = i4;
                    } else if (cCharAt != '(') {
                        break;
                    }
                    i2++;
                    i++;
                    i3 = i4;
                } else if (i2 == 0) {
                    return C24750yX.areEqual(AbstractC93744aC.A0r(C24750yX.A05(str, 1, length - 1)), str2);
                }
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NGV) {
            NGV ngv = (NGV) obj;
            if (C18O.A1T(this.A02) == C18O.A1T(ngv.A02) && C24750yX.areEqual(this.A04, ngv.A04) && this.A06 == ngv.A06) {
                String str = this.A03;
                String str2 = ngv.A03;
                int i = this.A01;
                if ((i != 1 || ngv.A01 != 2 || str == null || A00(str, str2)) && ((i != 2 || ngv.A01 != 1 || str2 == null || A00(str2, str)) && ((i != ngv.A01 || (str == null ? str2 == null : A00(str, str2))) && this.A00 == ngv.A00))) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((AbstractC93734aB.A03(this.A04) + this.A00) * 31) + (this.A06 ? 1231 : 1237)) * 31) + this.A02;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("\n            |Column {\n            |   name = '");
        sbA0k.append(this.A04);
        sbA0k.append("',\n            |   type = '");
        sbA0k.append(this.A05);
        sbA0k.append("',\n            |   affinity = '");
        sbA0k.append(this.A00);
        sbA0k.append("',\n            |   notNull = '");
        sbA0k.append(this.A06);
        sbA0k.append("',\n            |   primaryKeyPosition = '");
        sbA0k.append(this.A02);
        sbA0k.append("',\n            |   defaultValue = '");
        String str = this.A03;
        if (str == null) {
            str = "undefined";
        }
        sbA0k.append(str);
        return AbstractC18280lx.A0l(AbstractC18280lx.A0n(AnonymousClass001.A0e("'\n            |}\n        ", sbA0k)));
    }
}
