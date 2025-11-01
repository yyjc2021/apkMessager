package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.TraceLogger;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.82o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1722282o implements InterfaceC164497mH {
    public final C273418w A00;
    public final C273418w A01;
    public final C147196to A02;

    @NeverInline
    public C1722282o(FbUserSession fbUserSession, C147196to c147196to) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = c147196to;
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 65699);
        this.A01 = C273318u.A00(66038);
    }

    @Override // p000X.InterfaceC164497mH
    public void ASj() {
        C147196to c147196to = this.A02;
        if (c147196to != null) {
            c147196to.A00();
        }
    }

    @Override // p000X.InterfaceC164497mH
    public void Cuy(String str, CharSequence charSequence) {
        C24750yX.A0I(str, charSequence);
        C0M4 c0m4A0I = AbstractC165607oQ.A0I(this.A01);
        String strCreateTraceIdForType = TraceLogger.createTraceIdForType(46);
        if (strCreateTraceIdForType != null) {
            ((C105094wT) c0m4A0I.get()).A05(46, null, strCreateTraceIdForType);
        }
        C52742Wq c52742Wq = (C52742Wq) C273418w.A0D(this.A00);
        String string = charSequence.toString();
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c52742Wq.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (interfaceExecutorC879147rARm.CtE(new C59001TgY(c52742Wq, mailboxFutureImplA04, str, string, strCreateTraceIdForType))) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
    }

    @Override // p000X.InterfaceC164497mH
    public void Cuz(ThreadKey threadKey, InterfaceC36410HRk interfaceC36410HRk, InterfaceC164647mX interfaceC164647mX, CharSequence charSequence, String str) {
        C24750yX.A0G(charSequence, 2);
        Cuy(((AbstractC187088rA) interfaceC164647mX).A08, charSequence);
    }

    @Override // p000X.InterfaceC164497mH
    public void DCA() {
        C147196to c147196to = this.A02;
        if (c147196to != null) {
            c147196to.A01();
        }
    }
}
