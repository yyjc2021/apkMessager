package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.QaF */
/* loaded from: classes10.dex */
public final class C53748QaF {
    public static final C53748QaF A03 = new C53748QaF(new C6M3[0]);
    public int A00;
    public final int A01;
    public final ImmutableList A02;

    public C53748QaF(C6M3... c6m3Arr) {
        this.A02 = ImmutableList.copyOf(c6m3Arr);
        this.A01 = c6m3Arr.length;
        int i = 0;
        while (true) {
            ImmutableList immutableList = this.A02;
            if (i >= immutableList.size()) {
                return;
            }
            for (int i2 = i + 1; i2 < immutableList.size(); i2++) {
                if (AbstractC44814L6t.A1X(immutableList.get(i), immutableList, i2)) {
                    AbstractC116545dq.A05(AbstractC93724aA.A00(867), "", AnonymousClass001.A0L(AbstractC93724aA.A00(799)));
                }
            }
            i++;
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C53748QaF c53748QaF = (C53748QaF) obj;
                if (this.A01 != c53748QaF.A01 || !this.A02.equals(c53748QaF.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i = this.A00;
        if (i != 0) {
            return i;
        }
        int iHashCode = this.A02.hashCode();
        this.A00 = iHashCode;
        return iHashCode;
    }

    public String toString() {
        return this.A02.toString();
    }
}
