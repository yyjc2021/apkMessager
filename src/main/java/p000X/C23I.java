package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.23I, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C23I {
    public C4EB A00;
    public final FbUserSession A05;
    public final C273418w A09;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0A = C273518x.A00(67420);
    public final C273418w A08 = C273518x.A00(67682);
    public final C273418w A07 = C273518x.A00(66247);
    public final InterfaceC76223ei A0D = new C62622sW(this, 14);
    public final C23J A06 = new C23J(false);
    public String A04 = "";
    public String A03 = "";
    public String A01 = "";
    public String A02 = "";

    public C23I(FbUserSession fbUserSession, Context context) {
        this.A05 = fbUserSession;
        this.A0B = AbstractC29061Hl.A00(context, fbUserSession, 66145);
        this.A0C = AbstractC29061Hl.A02(fbUserSession, 65698);
        this.A09 = C27791Ba.A00(context, 16473);
    }

    public static final void A00(C23I c23i) {
        if (((C4F2) c23i.A07.A00.get()).Ag3() == C23M.A05) {
            A01(c23i, "", "", "", "", false);
            return;
        }
        MailboxFeature mailboxFeature = (MailboxFeature) c23i.A0C.A00.get();
        C62232rt c62232rt = new C62232rt(c23i, 15);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        mailboxFutureImpl.D4A(c62232rt);
        if (interfaceExecutorC879147rARm.CtE(new C56234Ryi(mailboxFeature, mailboxFutureImpl, 17))) {
            return;
        }
        mailboxFutureImpl.cancel(false);
    }

    public static final void A01(C23I c23i, String str, String str2, String str3, String str4, boolean z) {
        C23J c23j = c23i.A06;
        if (((Boolean) c23j.getValue()).booleanValue() != z) {
            ((C22G) C273418w.A0D(c23i.A08)).A01(c23j, Boolean.valueOf(z));
            c23i.A04 = str;
            c23i.A03 = str2;
            c23i.A01 = str3;
            c23i.A02 = str4;
        }
    }
}
