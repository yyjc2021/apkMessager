package p000X;

import com.google.common.base.Optional;

/* renamed from: X.ATx, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21625ATx implements Runnable {
    public static final String __redex_internal_original_name = "OrcaRsysCallUtils$updateStateSyncTopic$1";
    public final /* synthetic */ C8NR A00;
    public final /* synthetic */ Optional A01;
    public final /* synthetic */ String A02;

    public RunnableC21625ATx(C8NR c8nr, Optional optional, String str) {
        this.A00 = c8nr;
        this.A02 = str;
        this.A01 = optional;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C8NR.A02(this.A00, this.A01, this.A02);
    }
}
