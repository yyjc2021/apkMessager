package p000X;

/* renamed from: X.DfD, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28690DfD implements Runnable {
    public static final String __redex_internal_original_name = "StreamTokenImpl$1";
    public final /* synthetic */ C118805ie A00;
    public final /* synthetic */ Object A01;

    public RunnableC28690DfD(C118805ie c118805ie, Object obj) {
        this.A00 = c118805ie;
        this.A01 = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A00.A02.onSuccess(this.A01);
    }
}
