package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;

/* renamed from: X.6sj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C146536sj {
    public final C140336hR A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final PrivacyContext A04;
    public final MailboxThreadSourceKey A05;
    public final Context A06;
    public final FbUserSession A07;

    public C146536sj(Context context, FbUserSession fbUserSession, MailboxThreadSourceKey mailboxThreadSourceKey) {
        this.A06 = context;
        this.A07 = fbUserSession;
        this.A05 = mailboxThreadSourceKey;
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 69005);
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 68552);
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 68019);
        this.A00 = (C140336hR) C1C7.A02(null, fbUserSession, 98329);
        PrivacyContext privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "FBLegacyBroker", "195771409088126");
        C24750yX.A0C(privacyContextNewPrivacyContextNative);
        this.A04 = privacyContextNewPrivacyContextNative;
    }

    public static final void A00(C146536sj c146536sj, String str) {
        C112095Na c112095Na = (C112095Na) C273418w.A0D(c146536sj.A01);
        MailboxThreadSourceKey mailboxThreadSourceKey = c146536sj.A05;
        InterfaceC112105Nb interfaceC112105NbA00 = c112095Na.A00(mailboxThreadSourceKey);
        ((C1279761b) C273418w.A0D(c146536sj.A02)).Aid(mailboxThreadSourceKey.A00).A01.A00(new C6CW(C0RG.A00, str, null, false));
        interfaceC112105NbA00.DHY(str);
    }
}
