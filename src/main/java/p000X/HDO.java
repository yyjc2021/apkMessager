package p000X;

import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes7.dex */
public final class HDO implements Runnable {
    public static final String __redex_internal_original_name = "Emitter$1";
    public final /* synthetic */ C1281661u A00;
    public final /* synthetic */ Object A01;

    @NeverInline
    public HDO(C1281661u c1281661u, Object obj) {
        this.A00 = c1281661u;
        this.A01 = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        C1281661u.A02(this.A00, this.A01);
    }
}
