package p000X;

import java.util.Queue;

/* renamed from: X.O7q, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC49996O7q implements Runnable {
    public static final String __redex_internal_original_name = "DataLoader$getEditorQueryFuture$1";
    public final /* synthetic */ C49196Nja A00;

    public RunnableC49996O7q(C49196Nja c49196Nja) {
        this.A00 = c49196Nja;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C49196Nja c49196Nja = this.A00;
        c49196Nja.A01 = true;
        Queue queue = c49196Nja.A00;
        if (queue != null) {
            synchronized (queue) {
                for (LZ4 lz4 : c49196Nja.A00) {
                    Object obj = ((C10230Ou) lz4).A00;
                    if (obj == MFK.SUCCESS) {
                        c49196Nja.onSuccess(lz4.A01);
                    } else if (obj == MFK.FAILURE) {
                        c49196Nja.onFailure((Throwable) lz4.A01);
                    }
                }
            }
        }
    }
}
