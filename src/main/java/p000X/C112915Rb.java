package p000X;

import java.util.Set;

/* renamed from: X.5Rb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C112915Rb {
    public final Integer A00;
    public final Integer A01;
    public final Set A02;
    public final Set A03;

    public C112915Rb(Integer num, Integer num2, Set set, Set set2) {
        this.A01 = num;
        this.A00 = num2;
        this.A03 = set;
        this.A02 = set2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C112915Rb c112915Rb = (C112915Rb) obj;
        if (this.A01 == c112915Rb.A01 && this.A00 == c112915Rb.A00 && this.A03.equals(c112915Rb.A03)) {
            return this.A02.equals(c112915Rb.A02);
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.A01;
        int iA03 = C18Q.A03(num, AbstractC47171Mdb.A00(num)) * 31;
        Integer num2 = this.A00;
        return ((((iA03 + C18Q.A03(num2, AbstractC47170Mda.A00(num2))) * 31) + this.A03.hashCode()) * 31) + this.A02.hashCode();
    }
}
