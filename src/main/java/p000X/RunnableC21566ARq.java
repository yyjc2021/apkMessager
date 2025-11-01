package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.ARq, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21566ARq implements Runnable {
    public static final String __redex_internal_original_name = "OpFetchThreadUsersBuilder$callbackOrNull$1$onSuccess$$inlined$onMainThread$1";
    public final /* synthetic */ InterfaceC21949Ad8 A00;
    public final /* synthetic */ C177968Xu A01;

    @NeverInline
    public RunnableC21566ARq(InterfaceC21949Ad8 interfaceC21949Ad8, C177968Xu c177968Xu) {
        this.A00 = interfaceC21949Ad8;
        this.A01 = c177968Xu;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.CQH(this.A01);
    }
}
