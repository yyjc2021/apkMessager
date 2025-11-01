package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.integrity.threadwarnings.plugins.core.inboxthreadwarning.ReportedThreadWarningInboxClickHandler;
import redex.C$StoreFenceHelper;

/* renamed from: X.3Do, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC68913Do {
    public static ReportedThreadWarningInboxClickHandler A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC88804Cb interfaceC88804Cb, C29B c29b, C77783jP c77783jP) {
        C18P.A1J(c77783jP, interfaceC88804Cb);
        C18O.A1O(c0x0, 4, fbUserSession);
        ReportedThreadWarningInboxClickHandler reportedThreadWarningInboxClickHandler = new ReportedThreadWarningInboxClickHandler();
        reportedThreadWarningInboxClickHandler.A05 = c29b;
        reportedThreadWarningInboxClickHandler.A03 = interfaceC88804Cb;
        reportedThreadWarningInboxClickHandler.A01 = c0x0;
        reportedThreadWarningInboxClickHandler.A00 = context;
        reportedThreadWarningInboxClickHandler.A02 = fbUserSession;
        C1722782t c1722782t = (C1722782t) AbstractC272018e.A08(context, null, 69539);
        reportedThreadWarningInboxClickHandler.A04 = c1722782t;
        c77783jP.A00(c1722782t);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return reportedThreadWarningInboxClickHandler;
    }
}
