package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharedalbum.repository.RepositoryHelperKt;
import kotlin.jvm.functions.Function1;

/* renamed from: X.DiN, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28886DiN implements Runnable {
    public static final String __redex_internal_original_name = "SharedAlbumActionsRepository$updateAlbumTitle$2";
    public final /* synthetic */ long A00;
    public final /* synthetic */ ThreadKey A01;
    public final /* synthetic */ C26182CWq A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ Function1 A04;

    public RunnableC28886DiN(ThreadKey threadKey, C26182CWq c26182CWq, String str, Function1 function1, long j) {
        this.A01 = threadKey;
        this.A02 = c26182CWq;
        this.A00 = j;
        this.A03 = str;
        this.A04 = function1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ThreadKey threadKey = this.A01;
        C26182CWq c26182CWq = this.A02;
        C112715Pz c112715Pz = (C112715Pz) C273418w.A0D(c26182CWq.A02);
        long j = this.A00;
        RepositoryHelperKt.A07(threadKey, c112715Pz, new C29729DxM(c26182CWq, this.A04, this.A03, 0, j));
    }
}
