package p000X;

/* renamed from: X.S8c */
/* loaded from: classes11.dex */
public final class C56452S8c extends C45T {
    public final /* synthetic */ TwL A00;

    public C56452S8c(TwL twL) {
        this.A00 = twL;
    }

    @Override // p000X.C45T
    public Object A01(int i, int i2) {
        TwL twL = this.A00;
        Object obj = twL.A04.get(i);
        Object obj2 = twL.A03.get(i2);
        if (obj == null || obj2 == null) {
            throw new AssertionError();
        }
        return null;
    }

    @Override // p000X.C45T
    public int A02() {
        return this.A00.A03.size();
    }

    @Override // p000X.C45T
    public int A03() {
        return this.A00.A04.size();
    }

    @Override // p000X.C45T
    public boolean A04(int i, int i2) {
        TwL twL = this.A00;
        Object obj = twL.A04.get(i);
        Object obj2 = twL.A03.get(i2);
        if (obj != null) {
            if (obj2 != null) {
                return twL.A01.A04.A00.A01(obj, obj2);
            }
        } else if (obj2 == null) {
            return true;
        }
        throw new AssertionError();
    }

    @Override // p000X.C45T
    public boolean A05(int i, int i2) {
        TwL twL = this.A00;
        Object obj = twL.A04.get(i);
        Object obj2 = twL.A03.get(i2);
        if (obj == null) {
            return obj2 == null;
        }
        if (obj2 != null) {
            return twL.A01.A04.A00.A02(obj, obj2);
        }
        return false;
    }
}
