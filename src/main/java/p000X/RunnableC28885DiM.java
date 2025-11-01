package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharedalbum.repository.RepositoryHelperKt;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.DiM, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28885DiM implements Runnable {
    public static final String __redex_internal_original_name = "SharedAlbumActionsRepository$removeContributions$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ ThreadKey A01;
    public final /* synthetic */ C26182CWq A02;
    public final /* synthetic */ List A03;
    public final /* synthetic */ Function0 A04;

    public RunnableC28885DiM(ThreadKey threadKey, C26182CWq c26182CWq, List list, Function0 function0, long j) {
        this.A01 = threadKey;
        this.A02 = c26182CWq;
        this.A00 = j;
        this.A03 = list;
        this.A04 = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ThreadKey threadKey = this.A01;
        C26182CWq c26182CWq = this.A02;
        RepositoryHelperKt.A07(threadKey, (C112715Pz) C273418w.A0D(c26182CWq.A02), new C29727DxK(0, this.A00, c26182CWq, this.A03, this.A04));
    }
}
