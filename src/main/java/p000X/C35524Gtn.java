package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.Gtn */
/* loaded from: classes7.dex */
public final class C35524Gtn implements InterfaceC30127E9n {
    public final /* synthetic */ C56481S9t A00;

    public C35524Gtn(C56481S9t c56481S9t) {
        this.A00 = c56481S9t;
    }

    @Override // p000X.InterfaceC30127E9n
    public void Cfy(int i) {
        C56481S9t c56481S9t = this.A00;
        int i2 = C56481S9t.A0I;
        InterfaceC30127E9n interfaceC30127E9n = c56481S9t.A02;
        if (interfaceC30127E9n == null) {
            C24750yX.A0O("secondarySurfaceLauncher");
            throw C0RU.createAndThrow();
        }
        interfaceC30127E9n.Cfy(i);
    }

    @Override // p000X.InterfaceC30127E9n
    public void Cfz(ThreadSummary threadSummary, UserKey userKey, Capabilities capabilities, int i, long j, boolean z) {
        C56481S9t c56481S9t = this.A00;
        int i2 = C56481S9t.A0I;
        InterfaceC30127E9n interfaceC30127E9n = c56481S9t.A02;
        if (interfaceC30127E9n == null) {
            C24750yX.A0O("secondarySurfaceLauncher");
            throw C0RU.createAndThrow();
        }
        interfaceC30127E9n.Cfz(threadSummary, userKey, capabilities, i, j, false);
    }
}
