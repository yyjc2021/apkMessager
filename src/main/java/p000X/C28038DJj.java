package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.locationsharing.core.models.LiveLocationSession;
import com.facebook.locationsharing.core.models.Location;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;

/* renamed from: X.DJj */
/* loaded from: classes6.dex */
public final class C28038DJj implements InterfaceC44515Kxx {
    public FbUserSession A00;
    public C273418w A01;
    public String A02;

    @Override // p000X.InterfaceC44515Kxx
    public void DCn(InterfaceC36417HRx interfaceC36417HRx, Location location, String str, long j) {
        int iA04 = AbstractC93754aD.A04(str, location, 0);
        long jA00 = C273418w.A00(this.A01);
        C119555kK c119555kK = (C119555kK) AbstractC29061Hl.A06(this.A00, 65708);
        long jA002 = C8A2.A00(str);
        double d = location.A00;
        double d2 = location.A01;
        long j2 = location.A04;
        DTE dte = new DTE(interfaceC36417HRx, this, str, iA04, j, jA00);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c119555kK, 0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, dte);
        if (interfaceExecutorC879147rA0P.CtE(new C59066Thf(c119555kK, mailboxFutureImplA06, d, d2, jA002, j2, jA00, j))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }

    @Override // p000X.InterfaceC44515Kxx
    public void DDP(InterfaceC36416HRw interfaceC36416HRw, LiveLocationSession liveLocationSession) {
        MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(this.A00, 65708);
        long jA00 = C8A2.A00(liveLocationSession.A05);
        C22570Anp c22570Anp = new C22570Anp(35, interfaceC36416HRw, this, liveLocationSession);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c22570Anp);
        if (interfaceExecutorC879147rA0P.CtE(new C28276DSw(13, jA00, mailboxFeature, mailboxFutureImplA06))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }

    @Override // p000X.InterfaceC44515Kxx
    public void DJA(InterfaceC36416HRw interfaceC36416HRw, Location location, ImmutableList immutableList) {
        C24750yX.A0I(immutableList, location);
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            LiveLocationSession liveLocationSession = (LiveLocationSession) it.next();
            C119555kK c119555kK = (C119555kK) AbstractC29061Hl.A06(this.A00, 65708);
            long jA00 = C8A2.A00(liveLocationSession.A05);
            double d = location.A00;
            double d2 = location.A01;
            long j = location.A04;
            C22570Anp c22570Anp = new C22570Anp(36, interfaceC36416HRw, this, liveLocationSession);
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = c119555kK.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c22570Anp);
            C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rARm, new C59021Tgs(c119555kK, mailboxFutureImplA06, d, d2, jA00, j), false);
        }
    }
}
