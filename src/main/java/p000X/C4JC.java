package p000X;

/* renamed from: X.4JC */
/* loaded from: classes3.dex */
public abstract class C4JC implements Comparable {
    public String A00;
    public int A01;
    public final C4JC A02;
    public final String A03;

    public C4JC(String str) {
        this.A02 = null;
        this.A03 = str;
        this.A00 = str;
    }

    public String A01() {
        String strA01 = this.A00;
        if (strA01 == null) {
            C4JC c4jc = this.A02;
            String str = this.A03;
            if (c4jc == null || c4jc.A01() == null) {
                strA01 = str;
            } else {
                strA01 = c4jc.A01();
                if (str != null) {
                    strA01 = strA01.concat(str);
                }
            }
            this.A00 = strA01;
        }
        return strA01;
    }

    public String A02(C4JC c4jc) {
        boolean zStartsWith = A01().startsWith(c4jc.A01());
        if (zStartsWith) {
            return A01().substring(c4jc.A01().length());
        }
        AnonymousClass066.A04(zStartsWith);
        throw C0RU.createAndThrow();
    }

    public boolean A03(C4JC c4jc) {
        String str;
        String str2 = this.A00;
        if (str2 != null && (str = c4jc.A00) != null) {
            return str2.startsWith(str);
        }
        C4JC c4jc2 = this.A02;
        return (c4jc2 != null && c4jc2.A03(c4jc)) || A01().startsWith(c4jc.A01());
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A04(C4JC c4jc) {
        if (this.A00 == null && c4jc.A00 == null) {
            C4JC c4jc2 = this.A02;
            C4JC c4jc3 = c4jc.A02;
            if (c4jc2 != null ? c4jc2.equals(c4jc3) : c4jc3 == null) {
                String str = this.A03;
                String str2 = c4jc.A03;
                if (str == null) {
                    if (str2 != null) {
                    }
                } else if (str.equals(str2)) {
                    return true;
                }
                if (A01() == null) {
                }
            }
        } else {
            if (A01() == null) {
                return A01().equals(c4jc.A01());
            }
            if (c4jc.A01() != null) {
                return false;
            }
        }
        return true;
    }

    public abstract C4JC A05(C4JC c4jc, String str);

    public C4JC A06(String str) {
        return A05(this, str);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return A01().compareTo(((C4JC) obj).A01());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return A04((C4JC) obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0015 A[PHI: r1 r4
      0x0015: PHI (r1v2 int) = (r1v0 int), (r1v8 int) binds: [B:23:0x0007, B:28:0x0013] A[DONT_GENERATE, DONT_INLINE]
      0x0015: PHI (r4v1 java.lang.String) = (r4v0 java.lang.String), (r4v2 java.lang.String) binds: [B:23:0x0007, B:28:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int hashCode() {
        int iCharAt = this.A01;
        if (iCharAt == 0) {
            String str = this.A00;
            if (str != null) {
                int length = str.length();
                for (int i = 0; i < length; i++) {
                    iCharAt = (iCharAt * 31) + str.charAt(i);
                }
                this.A01 = iCharAt;
            } else {
                C4JC c4jc = this.A02;
                iCharAt = c4jc != null ? c4jc.hashCode() : 0;
                str = this.A03;
                if (str != null) {
                }
                this.A01 = iCharAt;
            }
        }
        return iCharAt;
    }

    public String toString() {
        return A01();
    }

    public C4JC(C4JC c4jc, String str) {
        if (c4jc != null) {
            if (str != null) {
                this.A02 = c4jc;
                this.A03 = str;
                return;
            }
            AnonymousClass066.A00(str);
        } else {
            AnonymousClass066.A00(c4jc);
        }
        throw C0RU.createAndThrow();
    }
}
