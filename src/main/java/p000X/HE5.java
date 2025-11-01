package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class HE5 implements Runnable {
    public static final String __redex_internal_original_name = "DeleteThreadsHelper$removeRtcCallLogForThreads$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C34213GCu A01;
    public final /* synthetic */ ImmutableList A02;

    public HE5(FbUserSession fbUserSession, C34213GCu c34213GCu, ImmutableList immutableList) {
        this.A01 = c34213GCu;
        this.A00 = fbUserSession;
        this.A02 = immutableList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((HQM) C273418w.A0D(this.A01.A01)).ANX(this.A00, this.A02);
    }
}
