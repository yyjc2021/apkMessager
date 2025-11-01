package p000X;

/* loaded from: classes11.dex */
public final class TKz {
    public C30441Nv A00;
    public C30441Nv A01;

    public TKz() {
        C30441Nv c30441Nv = new C30441Nv();
        this.A01 = c30441Nv;
        this.A00 = c30441Nv;
    }

    public static C30441Nv A00(TKz tKz) {
        C30441Nv c30441Nv = tKz.A00;
        C30441Nv c30441Nv2 = tKz.A01;
        if (c30441Nv != c30441Nv2) {
            return c30441Nv2;
        }
        C30441Nv c30441Nv3 = new C30441Nv(c30441Nv);
        tKz.A01 = c30441Nv3;
        return c30441Nv3;
    }
}
