package p000X;

import android.content.Context;
import androidx.lifecycle.ViewModel;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.Ay2 */
/* loaded from: classes6.dex */
public final class C23150Ay2 extends ViewModel {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C4LW A06;
    public C0K4 A07;
    public C0K4 A08;
    public C0K4 A09;
    public boolean A0A;

    public static C1XT A00(C23150Ay2 c23150Ay2) {
        AbstractC272018e.A05(68005);
        return (C1XT) c23150Ay2.A05.A00.get();
    }

    public static final void A01(C23150Ay2 c23150Ay2) {
        C1XT c1xtA00 = A00(c23150Ay2);
        long jA00 = C273418w.A00(c23150Ay2.A02);
        long jA08 = AbstractC22360AkL.A08();
        long jA002 = jA00 - (jA08 * C1XP.A00(r2));
        int iA00 = C1Vd.A00(AbstractC122695q1.A00, C1CO.A0B(c23150Ay2.A01, 0), 100);
        C32781af c32781af = c1xtA00.A00;
        SettableFuture settableFutureA0f = C18N.A0f();
        C1XD c1xd = c32781af.A06;
        C22463Am3 c22463Am3A00 = C22463Am3.A00(c32781af, settableFutureA0f, 6);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c1xd, 0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c22463Am3A00);
        C18P.A19(mailboxFutureImplA06, interfaceExecutorC879147rA0P, new C59119TiW(iA00, 0, jA002, c1xd, mailboxFutureImplA06));
        C273418w.A0J(c23150Ay2.A04, c23150Ay2.A06, settableFutureA0f);
    }

    public final void A02() {
        if (this.A0A) {
            A01(this);
            return;
        }
        C1XT c1xtA00 = A00(this);
        long jA00 = C273418w.A00(this.A02);
        long jA08 = AbstractC22360AkL.A08();
        C273418w.A0J(this.A04, this.A06, c1xtA00.A05(C1Vd.A00(AbstractC122695q1.A00, C1CO.A0A(this.A01), 100), jA00 - (jA08 * C1XP.A00(r4))));
    }

    public final void A03() {
        C1XT c1xtA00 = A00(this);
        long jA00 = C273418w.A00(this.A02) - (AbstractC22360AkL.A08() * C1XP.A00(this.A01));
        C32781af c32781af = c1xtA00.A00;
        SettableFuture settableFutureA0f = C18N.A0f();
        C1XD c1xd = c32781af.A06;
        C22463Am3 c22463Am3A00 = C22463Am3.A00(c32781af, settableFutureA0f, 5);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c1xd.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c22463Am3A00);
        C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rARm, new C59118TiV(c1xd, mailboxFutureImplA06, 0, jA00), false);
        C273418w.A0J(this.A04, C28534DcO.A00(this, 51), settableFutureA0f);
    }
}
