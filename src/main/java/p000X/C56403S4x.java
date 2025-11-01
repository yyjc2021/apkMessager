package p000X;

/* renamed from: X.S4x */
/* loaded from: classes11.dex */
public final class C56403S4x extends AbstractC59771TxN {
    public int A00;
    public boolean A01;
    public Object[] A02;

    public C56403S4x(Object[] objArr, int i, int i2, int i3) {
        super.A00 = i;
        super.A01 = i2;
        this.A00 = i3;
        Object[] objArr2 = new Object[i3];
        this.A02 = objArr2;
        boolean zA1P = AnonymousClass001.A1P(i, i2);
        this.A01 = zA1P;
        objArr2[0] = objArr;
        A00(this, i - (zA1P ? 1 : 0), 1);
    }

    public static final void A00(C56403S4x c56403S4x, int i, int i2) {
        int i3 = (c56403S4x.A00 - i2) * 5;
        while (i2 < c56403S4x.A00) {
            Object[] objArr = c56403S4x.A02;
            objArr[i2] = AbstractC56225RyY.A1a(objArr, i2 - 1)[(i >> i3) & 31];
            i3 -= 5;
            i2++;
        }
    }

    @Override // java.util.ListIterator
    public Object previous() {
        if (!hasPrevious()) {
            throw AnonymousClass001.A14();
        }
        int i = super.A00 - 1;
        super.A00 = i;
        if (this.A01) {
            this.A01 = false;
        } else {
            int i2 = 0;
            while (((i >> i2) & 31) == 31) {
                i2 += 5;
            }
            if (i2 > 0) {
                A00(this, i, ((this.A00 - 1) - (i2 / 5)) + 1);
            }
        }
        int i3 = super.A00 & 31;
        Object obj = this.A02[this.A00 - 1];
        C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.Array<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.TrieIterator>");
        return ((Object[]) obj)[i3];
    }
}
