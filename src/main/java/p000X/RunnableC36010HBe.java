package p000X;

import com.facebook.litho.ComponentTree;

/* renamed from: X.HBe, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36010HBe implements Runnable {
    public static final String __redex_internal_original_name = "SectionsHelper$2";
    public final /* synthetic */ C145286qN A00;
    public final /* synthetic */ Integer A01;

    public RunnableC36010HBe(C145286qN c145286qN, Integer num) {
        this.A00 = c145286qN;
        this.A01 = num;
    }

    @Override // java.lang.Runnable
    public void run() {
        ComponentTree componentTree = this.A00.A0B.A01;
        (componentTree == null ? null : componentTree.A08).Bki(this.A01);
    }
}
