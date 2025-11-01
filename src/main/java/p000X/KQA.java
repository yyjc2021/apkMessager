package p000X;

/* loaded from: classes8.dex */
public final class KQA implements Comparable {
    public int A00;
    public int A01;

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        KQA kqa = (KQA) obj;
        C24750yX.A0G(kqa, 0);
        int i = this.A01;
        int i2 = kqa.A01;
        if (i == i2) {
            i = this.A00;
            i2 = kqa.A00;
        }
        return C24750yX.A00(i, i2);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KQA) {
                KQA kqa = (KQA) obj;
                if (this.A01 != kqa.A01 || this.A00 != kqa.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A01 * 31) + this.A00;
    }

    public String toString() {
        return AbstractC10760Rg.A0g("GridPosition(sectionIndex=", ", itemIndex=", ')', this.A01, this.A00);
    }
}
