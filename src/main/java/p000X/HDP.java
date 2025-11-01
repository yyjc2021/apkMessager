package p000X;

import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes7.dex */
public final class HDP implements Runnable {
    public static final String __redex_internal_original_name = "Emitter$3";
    public final /* synthetic */ C1281561t A00;
    public final /* synthetic */ C1281661u A01;

    @NeverInline
    public HDP(C1281561t c1281561t, C1281661u c1281661u) {
        this.A01 = c1281661u;
        this.A00 = c1281561t;
    }

    @Override // java.lang.Runnable
    public void run() {
        C1281661u.A01(this.A00, this.A01);
    }
}
