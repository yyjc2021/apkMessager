package p000X;

import java.util.List;

/* loaded from: classes11.dex */
public final class TwL implements Runnable {
    public static final String __redex_internal_original_name = "AsyncListDiffer$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ TS8 A01;
    public final /* synthetic */ Runnable A02;
    public final /* synthetic */ List A03;
    public final /* synthetic */ List A04;

    public TwL(TS8 ts8, Runnable runnable, List list, List list2, int i) {
        this.A01 = ts8;
        this.A04 = list;
        this.A03 = list2;
        this.A00 = i;
        this.A02 = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A01.A03.execute(new RunnableC59634TuP(this, C2QF.A00(new C56452S8c(this), true)));
    }
}
