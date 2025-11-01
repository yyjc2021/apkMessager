package p000X;

/* loaded from: classes11.dex */
public final class TZL implements UBO {
    public int A00;
    public THL A01;
    public Object[] A02;

    @Override // p000X.UBO
    public int Ass(Object obj) {
        THL thl = this.A01;
        int iA04 = thl.A04(obj);
        if (iA04 >= 0) {
            return thl.A02[iA04];
        }
        return -1;
    }
}
