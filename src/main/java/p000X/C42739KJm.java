package p000X;

/* renamed from: X.KJm, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42739KJm implements OXG {

    /* renamed from: $t */
    public final int f2450$t;
    public final Object A00;
    public final Object A01;

    public C42739KJm(Object obj, Object obj2, int i) {
        this.f2450$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    @Override // p000X.OXG
    public void onFailure(Throwable th) {
        if (this.f2450$t != 0) {
            ((C41968Jsf) this.A01).A05.invoke(new C36860HeV(this.A00, 2));
        } else {
            AnonymousClass001.A09().post(new RunnableC42899KQc((Runnable) this.A00));
        }
    }

    @Override // p000X.OXG
    public void onSuccess() {
        if (this.f2450$t != 0) {
            ((C41968Jsf) this.A01).A04.invoke();
        } else {
            AnonymousClass001.A09().post(new KQd((Runnable) this.A01));
        }
    }
}
