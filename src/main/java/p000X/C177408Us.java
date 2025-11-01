package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.8Us, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C177408Us {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C41681s6 A01;
    public final /* synthetic */ ThreadKey A02;
    public final /* synthetic */ ThreadSummary A03;
    public final /* synthetic */ InterfaceC165037nE A04;
    public final /* synthetic */ User A05;
    public final /* synthetic */ Capabilities A06;

    public C177408Us(FbUserSession fbUserSession, C41681s6 c41681s6, ThreadKey threadKey, ThreadSummary threadSummary, InterfaceC165037nE interfaceC165037nE, User user, Capabilities capabilities) {
        this.A06 = capabilities;
        this.A03 = threadSummary;
        this.A05 = user;
        this.A00 = fbUserSession;
        this.A02 = threadKey;
        this.A01 = c41681s6;
        this.A04 = interfaceC165037nE;
    }
}
