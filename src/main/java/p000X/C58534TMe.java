package p000X;

/* renamed from: X.TMe */
/* loaded from: classes11.dex */
public final class C58534TMe {
    public static int A06;
    public float A00;
    public int A01;
    public int A02;
    public TBL A03;
    public Object[] A04;
    public int A05;

    public static synchronized C58534TMe A00(TBL tbl, int i) {
        C58534TMe c58534TMe;
        c58534TMe = new C58534TMe();
        c58534TMe.A01 = i;
        c58534TMe.A04 = new Object[i];
        c58534TMe.A02 = 0;
        c58534TMe.A03 = tbl;
        c58534TMe.A00 = 1.0f;
        c58534TMe.A01();
        int i2 = A06;
        c58534TMe.A05 = i2;
        A06 = i2 + 1;
        return c58534TMe;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.SR1, X.TBL] */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.SR0, X.TBL] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [X.SR2, X.TBL] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object[]] */
    private void A01() {
        ?? sr1;
        float f = this.A00;
        int i = this.A01;
        int i2 = (int) (i * f);
        if (i2 < 1) {
            i = 1;
        } else if (i2 <= i) {
            i = i2;
        }
        for (int i3 = 0; i3 < i; i3++) {
            ?? r3 = this.A04;
            TBL tbl = this.A03;
            if (tbl instanceof SR2) {
                sr1 = new SR2();
                sr1.A00 = 0.0f;
                sr1.A01 = 0.0f;
            } else if (tbl instanceof SR0) {
                sr1 = new SR0();
                sr1.A00 = 0.0d;
                sr1.A01 = 0.0d;
            } else {
                sr1 = new SR1();
                sr1.A01 = 0.0f;
                sr1.A00 = 0.0f;
            }
            r3[i3] = sr1;
        }
        this.A02 = i - 1;
    }

    public synchronized TBL A02() {
        TBL tbl;
        if (this.A02 == -1 && this.A00 > 0.0f) {
            A01();
        }
        Object[] objArr = this.A04;
        int i = this.A02;
        tbl = (TBL) objArr[i];
        tbl.A00 = -1;
        this.A02 = i - 1;
        return tbl;
    }

    public synchronized void A03(TBL tbl) {
        int i = tbl.A00;
        if (i != -1) {
            if (i != this.A05) {
                throw AbstractC10760Rg.A05("The object to recycle already belongs to poolId ", ".  Object cannot belong to two different pool instances simultaneously!", i);
            }
            throw AnonymousClass001.A0L("The object passed is already stored in this pool!");
        }
        int i2 = this.A02 + 1;
        this.A02 = i2;
        Object[] objArr = this.A04;
        if (i2 >= objArr.length) {
            int i3 = this.A01;
            int i4 = i3 * 2;
            this.A01 = i4;
            Object[] objArr2 = new Object[i4];
            for (int i5 = 0; i5 < i3; i5++) {
                objArr2[i5] = objArr[i5];
            }
            this.A04 = objArr2;
            objArr = objArr2;
        }
        tbl.A00 = this.A05;
        objArr[i2] = tbl;
    }
}
