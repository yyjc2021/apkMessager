package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Calendar;

/* renamed from: X.EDn, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30217EDn {
    public int A00;
    public int A01;
    public InterfaceC36321HNw A02;
    public EE0 A03;
    public ImmutableList A04;
    public boolean A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final InterfaceC76223ei A0B;
    public final C4LW A0C;
    public final C4LW A0D;
    public final Context A0E;
    public final FbUserSession A0F;
    public final InterfaceC76223ei A0G;
    public final InterfaceC76223ei A0H;

    public C30217EDn(FbUserSession fbUserSession, Context context) {
        C18P.A1I(context, fbUserSession);
        this.A0E = context;
        this.A0F = fbUserSession;
        this.A06 = AbstractC29061Hl.A00(context, fbUserSession, 99123);
        this.A07 = AbstractC29061Hl.A00(context, fbUserSession, 66145);
        this.A08 = ECF.A0a();
        this.A0A = AbstractC165607oQ.A0K();
        this.A03 = EE0.A04;
        this.A04 = C18N.A0c();
        this.A01 = -1;
        this.A09 = AbstractC22354AkF.A0J();
        this.A0C = EDM.A00(this, 75);
        this.A0D = EDM.A00(this, 76);
        this.A0B = new C30260EFn(this, 17);
        this.A0G = new C30260EFn(this, 15);
        this.A0H = new C30260EFn(this, 16);
    }

    public static final C2AH A00(C30217EDn c30217EDn) {
        SettableFuture settableFutureA0f = C18N.A0f();
        F7n f7n = (F7n) C273418w.A0D(c30217EDn.A06);
        int i = c30217EDn.A00;
        PrivacyContext privacyContextA00 = AbstractC22357AkI.A0f(c30217EDn.A09).A00("245371884248188");
        ECr eCr = new ECr(settableFutureA0f, 94);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = f7n.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, eCr);
        C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rARm, new EG9(mailboxFutureImplA06, privacyContextA00, f7n, i, 3), false);
        return ECJ.A0Z(c30217EDn.A08, ECW.A01(new C29975E3q(c30217EDn, 31), 53), settableFutureA0f);
    }

    public static final C2AH A01(C30217EDn c30217EDn) {
        SettableFuture settableFutureA0f = C18N.A0f();
        F7n f7n = (F7n) C273418w.A0D(c30217EDn.A06);
        int i = c30217EDn.A00;
        PrivacyContext privacyContextA00 = AbstractC22357AkI.A0f(c30217EDn.A09).A00("245371884248188");
        ECr eCr = new ECr(settableFutureA0f, 96);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = f7n.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, eCr);
        C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rARm, new EG9(mailboxFutureImplA06, privacyContextA00, f7n, i, 2), false);
        return ECJ.A0Z(c30217EDn.A08, ECW.A01(new C29975E3q(c30217EDn, 32), 53), settableFutureA0f);
    }

    public static final SettableFuture A02(C30217EDn c30217EDn) {
        SettableFuture settableFutureA0f = C18N.A0f();
        F7n f7n = (F7n) C273418w.A0D(c30217EDn.A06);
        PrivacyContext privacyContextA00 = AbstractC22357AkI.A0f(c30217EDn.A09).A00("245371884248188");
        ECr eCr = new ECr(settableFutureA0f, 95);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = f7n.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, eCr);
        if (!interfaceExecutorC879147rARm.CtE(new EDN(mailboxFutureImplA06, privacyContextA00, f7n, 53))) {
            mailboxFutureImplA06.cancel(false);
        }
        return settableFutureA0f;
    }

    public final void A03() {
        this.A03 = EE0.A04;
        this.A05 = false;
        C0M4 c0m4 = this.A07.A00;
        ((C23K) c0m4.get()).A01(this.A0B);
        ((C23K) c0m4.get()).A01(this.A0G);
        ((C23K) c0m4.get()).A01(this.A0H);
    }

    public final void A04(int i, boolean z) {
        this.A03 = EE0.A04;
        this.A00 = i;
        this.A05 = true;
        F7n f7n = (F7n) C273418w.A0D(this.A06);
        if (z) {
            PrivacyContext privacyContextA00 = AbstractC22357AkI.A0f(this.A09).A00("245371884248188");
            GyR gyR = GyR.A00;
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = f7n.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, gyR);
            C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rARm, new EDN(mailboxFutureImplA06, privacyContextA00, f7n, 52), false);
            ECH.A0k(this.A07).A00(this.A0G);
            return;
        }
        long timeInMillis = Calendar.getInstance().getTimeInMillis();
        PrivacyContext privacyContextA002 = AbstractC22357AkI.A0f(this.A09).A00("245371884248188");
        ECr eCrA00 = ECr.A00(this, 97);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = f7n.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA062 = AbstractC62092re.A06(interfaceExecutorC879147rARm2, eCrA00);
        if (interfaceExecutorC879147rARm2.CtE(new C35646Gwv(30, timeInMillis, privacyContextA002, f7n, mailboxFutureImplA062))) {
            return;
        }
        mailboxFutureImplA062.cancel(false);
    }
}
