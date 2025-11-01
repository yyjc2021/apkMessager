package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.stall.contframes.ContiguousFramesTracker;

/* renamed from: X.Tv7, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59673Tv7 implements Runnable {
    public static final String __redex_internal_original_name = "ContiguousFramesTracker$2";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ ContiguousFramesTracker A01;

    public RunnableC59673Tv7(ContiguousFramesTracker contiguousFramesTracker, FbUserSession fbUserSession) {
        this.A01 = contiguousFramesTracker;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A01.endContiguousUpdate(this.A00);
    }
}
