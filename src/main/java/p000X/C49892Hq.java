package p000X;

/* renamed from: X.2Hq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C49892Hq {
    public final Object[] A01 = new Object[5];
    public short A00 = 0;

    public static String A00(int i) {
        if (i == 0) {
            return AbstractC93724aA.A00(110);
        }
        if (i == 1) {
            return "BACKGROUND";
        }
        if (i == 2) {
            return "FOREGROUND";
        }
        if (i == 3) {
            return "HOST";
        }
        if (i != 4) {
            return null;
        }
        return "BORDER";
    }

    public int A01(int i) {
        if (i < 0 || i >= this.A00) {
            throw new IndexOutOfBoundsException(AbstractC10760Rg.A0C(i, this.A00, "index=", ", size="));
        }
        int i2 = 0;
        int i3 = 0;
        do {
            if (this.A01[i3] != null) {
                i2++;
            }
            i3++;
        } while (i2 <= i);
        return i3 - 1;
    }

    public Object A02() {
        Object[] objArr = this.A01;
        char c = 3;
        if (objArr[3] == null) {
            c = 0;
            if (objArr[0] == null) {
                c = 1;
                if (objArr[1] == null) {
                    c = 2;
                    if (objArr[2] == null) {
                        c = 4;
                    }
                }
            }
        }
        return objArr[c];
    }

    public void A03(int i, Object obj) {
        Object[] objArr = this.A01;
        if (objArr[i] != null) {
            throw AbstractC10760Rg.A06("Already contains unit for type ", A00(i));
        }
        if (objArr[3] != null || (i == 3 && this.A00 > 0)) {
            throw AnonymousClass001.A0T("OutputUnitsAffinityGroup can contain only one content of type HOST and it must be the first one.");
        }
        objArr[i] = obj;
        this.A00 = (short) (this.A00 + 1);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C49892Hq c49892Hq = (C49892Hq) obj;
                if (this.A00 == c49892Hq.A00) {
                    int i = 0;
                    while (true) {
                        Object[] objArr = this.A01;
                        if (i >= 5) {
                            break;
                        }
                        if (objArr[i] != c49892Hq.A01[i]) {
                            break;
                        }
                        i++;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public String toString() {
        StringBuilder sbA0o = AnonymousClass001.A0o(super.toString());
        for (int i = 0; i < this.A00; i++) {
            int iA01 = A01(i);
            Object obj = this.A01[A01(i)];
            sbA0o.append("\n\t");
            sbA0o.append(A00(iA01));
            sbA0o.append(": ");
            AnonymousClass001.A1H(sbA0o, obj);
        }
        return sbA0o.toString();
    }
}
