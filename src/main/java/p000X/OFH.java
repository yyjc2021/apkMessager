package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes9.dex */
public final class OFH implements Runnable {
    public static final String __redex_internal_original_name = "PersistentComponentManager$1";
    public final /* synthetic */ InterfaceC50549OYa A00;
    public final /* synthetic */ C48374N0r A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ CallerContext A03;
    public final /* synthetic */ ConcurrentLinkedQueue A04;

    public OFH(InterfaceC50549OYa interfaceC50549OYa, C48374N0r c48374N0r, FbUserSession fbUserSession, CallerContext callerContext, ConcurrentLinkedQueue concurrentLinkedQueue) {
        this.A01 = c48374N0r;
        this.A02 = fbUserSession;
        this.A03 = callerContext;
        this.A00 = interfaceC50549OYa;
        this.A04 = concurrentLinkedQueue;
    }

    @Override // java.lang.Runnable
    public void run() {
        C48374N0r.A00(this.A00, this.A01, this.A02, this.A04);
    }
}
