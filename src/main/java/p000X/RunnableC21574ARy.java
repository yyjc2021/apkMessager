package p000X;

import com.facebook.messaging.service.model.MarkThreadsParams;

/* renamed from: X.ARy, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21574ARy implements Runnable {
    public static final String __redex_internal_original_name = "ReadThreadManager$3";
    public final /* synthetic */ C117575fp A00;
    public final /* synthetic */ MarkThreadsParams A01;

    public RunnableC21574ARy(C117575fp c117575fp, MarkThreadsParams markThreadsParams) {
        this.A00 = c117575fp;
        this.A01 = markThreadsParams;
    }

    @Override // java.lang.Runnable
    public void run() {
        C117575fp.A02(this.A00, this.A01, true);
    }
}
