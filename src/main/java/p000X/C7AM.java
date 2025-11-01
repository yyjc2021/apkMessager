package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.7AM, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7AM implements InterfaceC162427ii {
    public static final C7AM A00 = new C7AM();

    @Override // p000X.InterfaceC162427ii
    public void Chz(Uri uri, FbUserSession fbUserSession, C6FQ c6fq, C113955Wf c113955Wf) {
        AbstractC93764aE.A13(fbUserSession, c113955Wf, c6fq);
        InterfaceC1519178w interfaceC1519178w = c113955Wf.A04;
        if (interfaceC1519178w == null) {
            C24750yX.A0K(interfaceC1519178w, "null cannot be cast to non-null type com.facebook.xapp.messaging.calltoaction.xma.GenericXmaAction");
            throw C0RU.createAndThrow();
        }
        c6fq.A0D = C2wL.A00(String.valueOf(((C130906Du) interfaceC1519178w).A00), c113955Wf.A0D);
    }
}
