package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.CountDownLatch;

/* renamed from: X.MsC, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48019MsC {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C49311Nlq A01;
    public final /* synthetic */ CountDownLatch A02;

    public C48019MsC(FbUserSession fbUserSession, C49311Nlq c49311Nlq, CountDownLatch countDownLatch) {
        this.A02 = countDownLatch;
        this.A01 = c49311Nlq;
        this.A00 = fbUserSession;
    }
}
