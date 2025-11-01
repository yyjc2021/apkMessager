package p000X;

import java.util.Iterator;

/* loaded from: classes10.dex */
public final class RUu implements Runnable {
    public static final String __redex_internal_original_name = "ListenerDispatcher$30";
    public final /* synthetic */ float A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C50921Oh3 A02;
    public final /* synthetic */ C6JP A03;

    public RUu(C50921Oh3 c50921Oh3, C6JP c6jp, float f, long j) {
        this.A02 = c50921Oh3;
        this.A00 = f;
        this.A01 = j;
        this.A03 = c6jp;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator itA00 = C50921Oh3.A00(this.A02);
        while (itA00.hasNext()) {
            AbstractC50863Ofy.A0V(itA00).CKn(this.A03, this.A00, this.A01);
        }
    }
}
