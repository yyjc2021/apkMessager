package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Tvo */
/* loaded from: classes11.dex */
public final class RunnableC59702Tvo implements Runnable {
    public static final String __redex_internal_original_name = "DataSynchronizer$4";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C1281761v A01;
    public final /* synthetic */ Object A02;

    @NeverInline
    public RunnableC59702Tvo(C1281761v c1281761v, Object obj, int i) {
        this.A01 = c1281761v;
        this.A02 = obj;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        C1281761v.A01(this.A01, this.A02, this.A00);
    }
}
