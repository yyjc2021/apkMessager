package p000X;

/* loaded from: classes10.dex */
public final class RU6 implements Runnable {
    public static final String __redex_internal_original_name = "FBMediaCompositionPlayer$eventDispatcher$1$1";
    public final /* synthetic */ RBW A00;
    public final /* synthetic */ Integer A01;
    public final /* synthetic */ Object A02;

    public RU6(RBW rbw, Integer num, Object obj) {
        this.A00 = rbw;
        this.A01 = num;
        this.A02 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RBW rbw = this.A00;
        Integer num = this.A01;
        Object obj = this.A02;
        if (num.intValue() != 0) {
            rbw.A03++;
        } else {
            if (obj == null) {
                throw AnonymousClass001.A0O();
            }
            RBW.A0I(rbw, (Throwable) obj, false);
        }
    }
}
