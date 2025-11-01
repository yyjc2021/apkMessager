package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.25o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C471725o {
    public final C23J A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final InterfaceC76223ei A08;
    public final FbUserSession A09;

    public C471725o(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(context, 2);
        this.A09 = fbUserSession;
        this.A05 = AbstractC29061Hl.A00(context, fbUserSession, 66145);
        this.A06 = AbstractC29061Hl.A02(fbUserSession, 65698);
        this.A03 = C273518x.A00(67219);
        this.A04 = C273518x.A00(67682);
        this.A02 = C273518x.A00(65663);
        this.A01 = C273518x.A00(131160);
        this.A07 = C273318u.A00(67220);
        this.A08 = new C62622sW(this, 4);
        this.A00 = new C23J(false);
    }

    public static final void A00(C471725o c471725o) {
        MailboxFeature mailboxFeature = (MailboxFeature) c471725o.A06.A00.get();
        C22366AkS c22366AkS = new C22366AkS(c471725o, 14);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        mailboxFutureImpl.D4A(c22366AkS);
        if (interfaceExecutorC879147rARm.CtE(new C56234Ryi(mailboxFeature, mailboxFutureImpl, 19))) {
            return;
        }
        mailboxFutureImpl.cancel(false);
    }

    public static final void A01(C471725o c471725o, boolean z) {
        C23J c23j = c471725o.A00;
        if (((Boolean) c23j.getValue()).booleanValue() != z) {
            ((C22G) C273418w.A0D(c471725o.A04)).A01(c23j, Boolean.valueOf(z));
        }
    }

    @NeverInline
    public final long A02() {
        return C273418w.A0B(this.A02).AxM(AbstractC462821t.A01((C462721s) C273418w.A0D(this.A07), C1DM.A6S), -1L);
    }

    @NeverInline
    public final void A03(long j) {
        C48c c48cA0A = C273418w.A0A(this.A02);
        c48cA0A.CkB(AbstractC462821t.A01((C462721s) C273418w.A0D(this.A07), C1DM.A6S), j);
        c48cA0A.commitImmediately();
    }
}
