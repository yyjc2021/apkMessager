package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.threadpre.tltv.logger.ThreadPRETltvLogger;

/* renamed from: X.7ps, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C166347ps extends C4NB {
    public final C0K4 A00;
    public final C0K4 A01;
    public final FbUserSession A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C166347ps(FbUserSession fbUserSession, ThreadPRETltvLogger threadPRETltvLogger, InterfaceC22294AjH interfaceC22294AjH) {
        super(threadPRETltvLogger, interfaceC22294AjH);
        C24750yX.A0G(interfaceC22294AjH, 3);
        this.A02 = fbUserSession;
        this.A01 = AnonymousClass016.A01(new C186698qT(38, threadPRETltvLogger, interfaceC22294AjH));
        this.A00 = AnonymousClass016.A01(new C186698qT(37, threadPRETltvLogger, interfaceC22294AjH));
    }
}
