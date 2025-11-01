package p000X;

import java.util.Iterator;

/* renamed from: X.0Mg */
/* loaded from: classes.dex */
public class C09710Mg implements Iterable, C0SI {
    public final int A00;
    public final int A01;
    public final int A02;

    public boolean equals(Object obj) {
        if (!(obj instanceof C09710Mg)) {
            return false;
        }
        if (isEmpty() && ((C09710Mg) obj).isEmpty()) {
            return true;
        }
        C09710Mg c09710Mg = (C09710Mg) obj;
        return this.A00 == c09710Mg.A00 && this.A01 == c09710Mg.A01 && this.A02 == c09710Mg.A02;
    }

    public boolean isEmpty() {
        int i = this.A02;
        int i2 = this.A00;
        int i3 = this.A01;
        return i > 0 ? i2 > i3 : i2 < i3;
    }

    @Override // java.lang.Iterable
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return new AbstractC09700Me(this.A00, this.A01, this.A02) { // from class: X.07d
            public int A00;
            public boolean A01;
            public final int A02;
            public final int A03;

            @Override // p000X.AbstractC09700Me
            public int A00() {
                int i = this.A00;
                if (i != this.A02) {
                    this.A00 = this.A03 + i;
                    return i;
                }
                if (!this.A01) {
                    throw AnonymousClass001.A14();
                }
                this.A01 = false;
                return i;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.A01;
            }

            public C066507d(int i, int i2, int i3) {
                this.A03 = i3;
                this.A02 = i2;
                boolean z = true;
                if (i3 <= 0 ? i < i2 : i > i2) {
                    z = false;
                }
                this.A01 = z;
                this.A00 = z ? i : i2;
            }
        };
    }

    public String toString() {
        int i = this.A02;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        int i2 = this.A00;
        if (i > 0) {
            sbA0k.append(i2);
            sbA0k.append("..");
            sbA0k.append(this.A01);
            sbA0k.append(" step ");
        } else {
            sbA0k.append(i2);
            sbA0k.append(" downTo ");
            sbA0k.append(this.A01);
            sbA0k.append(" step ");
            i = -i;
        }
        sbA0k.append(i);
        return sbA0k.toString();
    }

    public C09710Mg(int i, int i2, int i3) {
        if (i3 == 0) {
            throw AnonymousClass001.A0L("Step must be non-zero.");
        }
        if (i3 == Integer.MIN_VALUE) {
            throw AnonymousClass001.A0L("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.A00 = i;
        this.A01 = AbstractC066407c.A00(i, i2, i3);
        this.A02 = i3;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.A00 * 31) + this.A01) * 31) + this.A02;
    }
}
