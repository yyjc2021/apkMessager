package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnUnreadMessageDetected;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.Executor;

/* renamed from: X.6sf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C146496sf {
    public C130506Ce A00;
    public C144826pS A01;
    public ListenableFuture A02;
    public Boolean A03;
    public final C273418w A04;
    public final C273418w A05 = C273318u.A00(68539);
    public final C273418w A06 = C273318u.A00(68540);
    public final ThreadKey A07;
    public final C2AU A08;
    public final C146516sh A09;
    public final C144856pV A0A;
    public final FbUserSession A0B;

    public C146496sf(FbUserSession fbUserSession, ThreadKey threadKey) {
        this.A0B = fbUserSession;
        this.A07 = threadKey;
        this.A0A = ((C144846pU) C1C7.A02(null, fbUserSession, 69019)).A00(threadKey);
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 69005);
        AbstractC272018e.A05(68541);
        this.A09 = new C146516sh(fbUserSession);
        this.A08 = (C2AU) C1C7.A02(null, fbUserSession, 68535);
        this.A00 = C130506Ce.A02;
        this.A01 = C144826pS.A08;
    }

    public static final void A00(InterfaceC875945w interfaceC875945w, C146496sf c146496sf) throws NumberFormatException {
        C140336hR c140336hR;
        long j;
        PrivacyContext privacyContext;
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P;
        MailboxFutureImpl mailboxFutureImplA06;
        C0M4 c0m4 = c146496sf.A05.A00;
        C146556sl c146556sl = (C146556sl) c0m4.get();
        if (!c146556sl.A00 && c146556sl.A02 && c146556sl.A01) {
            int i = 1;
            ((C146556sl) c0m4.get()).A00 = true;
            C1280761l c1280761l = (C1280761l) c146496sf.A04.A00.get();
            ThreadKey threadKey = c146496sf.A07;
            c1280761l.Aid(threadKey).A01.A00(c146496sf.A00);
            if (c146496sf.A00.A01) {
                interfaceC875945w.Cjl(new OnUnreadMessageDetected(threadKey, c146496sf.A01));
            }
            c146496sf.A0A.A00(c146496sf.A01);
            Boolean bool = c146496sf.A03;
            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            if (C24750yX.areEqual(c146496sf.A01, C144826pS.A08) || c146496sf.A01.A07) {
                return;
            }
            Executor executorA1F = AbstractC93734aB.A1F(16436);
            C146516sh c146516sh = c146496sf.A09;
            long j2 = c146496sf.A00.A00;
            SettableFuture settableFutureA0f = C18N.A0f();
            boolean zA19 = threadKey.A19();
            if (zBooleanValue) {
                c140336hR = c146516sh.A00;
                j = Long.parseLong(AbstractC93744aC.A0n(threadKey));
                privacyContext = c146516sh.A02;
                if (zA19) {
                    Rz1 rz1 = new Rz1(36, j2, settableFutureA0f, c146516sh);
                    interfaceExecutorC879147rA0P = C18N.A0P(c140336hR, 0);
                    mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, rz1);
                    i = 5;
                } else {
                    Rz1 rz12 = new Rz1(34, j2, settableFutureA0f, c146516sh);
                    interfaceExecutorC879147rA0P = C18N.A0P(c140336hR, 0);
                    mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, rz12);
                    i = 2;
                }
            } else {
                c140336hR = c146516sh.A00;
                j = Long.parseLong(AbstractC93744aC.A0n(threadKey));
                privacyContext = c146516sh.A02;
                if (zA19) {
                    Rz1 rz13 = new Rz1(35, j2, settableFutureA0f, c146516sh);
                    interfaceExecutorC879147rA0P = C18N.A0P(c140336hR, 0);
                    mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, rz13);
                    i = 4;
                } else {
                    Rz1 rz14 = new Rz1(33, j2, settableFutureA0f, c146516sh);
                    interfaceExecutorC879147rA0P = C18N.A0P(c140336hR, 0);
                    mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, rz14);
                }
            }
            C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rA0P, new C59115TiS(c140336hR, mailboxFutureImplA06, privacyContext, i, j, j2), false);
            c146496sf.A02 = settableFutureA0f;
            C1E6.A0E(new C8sM(c146496sf, 17), settableFutureA0f, executorA1F);
        }
    }
}
