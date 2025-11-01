package p000X;

import java.util.List;

/* renamed from: X.KWk */
/* loaded from: classes8.dex */
public final class RunnableC43062KWk implements Runnable {
    public static final String __redex_internal_original_name = "NTComponentUtils$1";
    public final /* synthetic */ C118825ig A00;
    public final /* synthetic */ List A01;
    public final /* synthetic */ List A02;

    public RunnableC43062KWk(C118825ig c118825ig, List list, List list2) {
        this.A00 = c118825ig;
        this.A01 = list;
        this.A02 = list2;
    }

    @Override // java.lang.Runnable
    public void run() {
        C118825ig c118825ig = this.A00;
        AbstractC36436HSr.A1T(c118825ig);
        AbstractC36435HSq.A0x(c118825ig).A06(c118825ig, new KSQ(this));
        AbstractC36436HSr.A1T(c118825ig);
    }
}
