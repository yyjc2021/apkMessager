package p000X;

import com.facebook.messaging.integrity.threadwarnings.plugins.core.inboxthreadwarning.ReportedThreadWarningInboxClickHandler;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.3J8, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3J8 {
    public final /* synthetic */ ReportedThreadWarningInboxClickHandler A00;

    public C3J8(ReportedThreadWarningInboxClickHandler reportedThreadWarningInboxClickHandler) {
        this.A00 = reportedThreadWarningInboxClickHandler;
    }

    public final void A00() {
        ReportedThreadWarningInboxClickHandler reportedThreadWarningInboxClickHandler = this.A00;
        InterfaceC88804Cb interfaceC88804Cb = reportedThreadWarningInboxClickHandler.A03;
        C141006ie c141006ie = new C141006ie();
        C29B c29b = reportedThreadWarningInboxClickHandler.A05;
        ThreadKey threadKey = c29b.A01.A0i;
        C24750yX.A0C(threadKey);
        c141006ie.A08 = threadKey;
        C18P.A16(interfaceC88804Cb, C84p.A02(c29b, null, "thread_list"), c29b, c141006ie);
    }
}
