package p000X;

/* renamed from: X.TmV, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59333TmV implements U8b {

    /* renamed from: $t */
    public final int f3416$t = 0;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public C59333TmV(U8b u8b, TEd tEd, C59327TmK c59327TmK, int i) {
        this.A01 = c59327TmK;
        this.A00 = i;
        this.A02 = u8b;
        this.A03 = tEd;
    }

    @Override // p000X.U8b
    public void C2c(Object obj) {
        C30441Nv c30441Nv;
        if (this.f3416$t != 0) {
            TmO tmO = (TmO) this.A01;
            if (tmO.A01) {
                return;
            }
            c30441Nv = tmO.A03;
            c30441Nv.A00.set(this.A00, obj);
            int i = tmO.A00 + 1;
            tmO.A00 = i;
            if (i != tmO.A02.A00.size()) {
                return;
            } else {
                tmO.A01 = true;
            }
        } else {
            C59327TmK c59327TmK = (C59327TmK) this.A01;
            if (c59327TmK.A04) {
                return;
            }
            c30441Nv = c59327TmK.A03;
            int i2 = this.A00;
            c30441Nv.A00.set(i2, obj);
            C30441Nv c30441Nv2 = c59327TmK.A02;
            c30441Nv2.A00.set(i2, AnonymousClass001.A0K());
            int i3 = c59327TmK.A00 + 1;
            c59327TmK.A00 = i3;
            if (i3 != c59327TmK.A01.A00.size()) {
                return;
            }
        }
        ((U8b) this.A02).C2c(c30441Nv);
    }

    public C59333TmV(U8b u8b, TEd tEd, TmO tmO, int i) {
        this.A01 = tmO;
        this.A00 = i;
        this.A02 = u8b;
        this.A03 = tEd;
    }
}
