package p000X;

/* renamed from: X.0JF, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0JF extends C0Kd {
    public final C0SJ A00;

    @Override // p000X.C0Kd
    public /* bridge */ /* synthetic */ boolean A04(AbstractC14600ds abstractC14600ds) {
        C14650dx c14650dx = (C14650dx) abstractC14600ds;
        AbstractC14690e1.A00(c14650dx);
        C0SJ c0sj = c14650dx.mMetricsMap;
        int size = c0sj.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            Class cls = (Class) c0sj.A04(i);
            C0Kd c0Kd = (C0Kd) this.A00.get(cls);
            boolean zA04 = c0Kd != null ? c0Kd.A04(c14650dx.A0B(cls)) : false;
            c14650dx.A0F(cls, zA04);
            z |= zA04;
        }
        return z;
    }

    @Override // p000X.C0Kd
    /* renamed from: A05, reason: merged with bridge method [inline-methods] */
    public C14650dx A03() {
        C14650dx c14650dx = new C14650dx();
        C0SJ c0sj = this.A00;
        int size = c0sj.size();
        for (int i = 0; i < size; i++) {
            c14650dx.A0E(((C0Kd) c0sj.A06(i)).A03(), (Class) c0sj.A04(i));
        }
        return c14650dx;
    }

    public C0JF(C0SJ c0sj) {
        C0SJ c0sj2 = new C0SJ(0);
        this.A00 = c0sj2;
        c0sj2.A09(c0sj);
    }
}
