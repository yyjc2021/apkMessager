package p000X;

import java.util.concurrent.Callable;

/* loaded from: classes9.dex */
public final class OH4 implements Callable {
    public final /* synthetic */ C57412hj A00;
    public final /* synthetic */ String A01;

    public OH4(C57412hj c57412hj, String str) {
        this.A00 = c57412hj;
        this.A01 = str;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        return ((C48646NEg) C273418w.A0D(this.A00.A00)).A00(this.A01);
    }
}
