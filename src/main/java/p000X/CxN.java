package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFutureImpl;

/* loaded from: classes6.dex */
public final class CxN {
    public long A00;
    public Context A01;
    public Fragment A02;
    public FbUserSession A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public MigColorScheme A08;
    public String A09;

    public static final void A00(CxN cxN, boolean z) {
        C273418w.A0G(cxN.A05);
        FbUserSession fbUserSession = cxN.A03;
        long j = Long.parseLong(cxN.A09);
        long j2 = cxN.A00;
        DLN dln = new DLN(cxN, z);
        C24750yX.A0G(fbUserSession, 0);
        C52742Wq c52742Wq = (C52742Wq) C1C7.A05(fbUserSession, 65699);
        long jA05 = AbstractC22355AkG.A05(j2, j);
        C22388Ako c22388AkoA00 = C22388Ako.A00(dln, 42);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c52742Wq, 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c22388AkoA00);
        if (interfaceExecutorC879147rA0P.CtE(new C59113TiQ(c52742Wq, mailboxFutureImplA06, mailboxFutureImplA04, 4, jA05))) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
        mailboxFutureImplA06.cancel(false);
    }

    public final void A01() {
        DAX.A01(AbstractC22358AkJ.A0b(this.A07), this.A03).A03(new CommunityMessagingLoggerModel(null, null, String.valueOf(this.A00), this.A09, null, null, "manage_button", "member_requests", "manage_member_request", "messenger", null, null));
        Context context = this.A01;
        String[] strArr = {context.getString(2132018704), context.getString(2132021471)};
        C273418w.A0G(this.A04);
        MigColorScheme migColorScheme = this.A08;
        C24750yX.A0I(context, migColorScheme);
        C23061AwO c23061AwO = new C23061AwO(context, migColorScheme);
        AbstractC22354AkF.A12(context, c23061AwO, 2132025095);
        c23061AwO.A0N(new TWU(this, 2), strArr);
        AbstractC22355AkG.A17(c23061AwO);
    }
}
