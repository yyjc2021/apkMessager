package p000X;

/* loaded from: classes8.dex */
public final class Kq1 extends C24080wt {

    /* renamed from: $t */
    public final int f2622$t;

    /* JADX WARN: Illegal instructions before constructor call */
    public Kq1(Object obj, int i) {
        Class cls;
        String str;
        int i2;
        String str2;
        this.f2622$t = i;
        if (i != 0) {
            cls = C45831zr.class;
            str = "getInstance()Lcom/facebook/uievaluations/uiqr/fbcore/icons/UIQRIconTracker;";
            i2 = 0;
            str2 = "instance";
        } else {
            cls = U7V.class;
            str = "getValue()Ljava/lang/Object;";
            i2 = 0;
            str2 = "value";
        }
        super(cls, obj, str2, str, i2);
    }

    @Override // p000X.C24080wt, p000X.InterfaceC09150Je
    public Object get() {
        C4KD c4kd;
        if (this.f2622$t == 0) {
            return ((U7V) this.receiver).getValue();
        }
        synchronized (this.receiver) {
            c4kd = C45821zq.A01;
        }
        return c4kd;
    }
}
