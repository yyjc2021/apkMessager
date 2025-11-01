package p000X;

/* renamed from: X.77g, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C77g implements Runnable {
    public static final String __redex_internal_original_name = "LifecycleEventAdapter$2";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C142556le A01;

    public C77g(C142556le c142556le, int i) {
        this.A01 = c142556le;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        for (C89744Gn c89744Gn : this.A01.A00.values()) {
            if (c89744Gn != null) {
                JOY joy = new JOY();
                joy.A00 = this.A00;
                c89744Gn.A00(joy);
            }
        }
    }
}
