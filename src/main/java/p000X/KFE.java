package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;

/* loaded from: classes8.dex */
public final class KFE implements InterfaceC44320Kuf {
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public InterfaceC76673fl A04;
    public InterfaceC44320Kuf A05;

    @Override // p000X.InterfaceC44320Kuf
    public InterfaceC44319Kue B4t(FbUserSession fbUserSession, ThreadSummary threadSummary, EnumC46592MHa enumC46592MHa) {
        C0M4 c0m4;
        C0M4 c0m42 = this.A03;
        c0m42.get();
        if (NOr.A01()) {
            c0m4 = this.A00;
        } else {
            c0m42.get();
            C1BN.A0A();
            c0m4 = C18N.A1X(C1CO.A08(), 36314450998993358L) ? this.A02 : this.A01;
        }
        InterfaceC44320Kuf interfaceC44320Kuf = (InterfaceC44320Kuf) c0m4.get();
        this.A05 = interfaceC44320Kuf;
        return interfaceC44320Kuf.B4t(fbUserSession, threadSummary, enumC46592MHa);
    }
}
