package p000X;

import android.os.Bundle;

/* renamed from: X.OBl, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50073OBl implements Runnable {
    public static final String __redex_internal_original_name = "MessagesSyncQueueOperationStarter$1";
    public final /* synthetic */ C1ER A00;
    public final /* synthetic */ N2G A01;

    public RunnableC50073OBl(C1ER c1er, N2G n2g) {
        this.A01 = n2g;
        this.A00 = c1er;
    }

    @Override // java.lang.Runnable
    public void run() {
        N2G n2g = this.A01;
        n2g.A03.poll();
        n2g.A02(new Bundle(this.A00.A0D));
    }
}
