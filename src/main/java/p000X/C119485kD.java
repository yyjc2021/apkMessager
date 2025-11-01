package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.locationsharing.core.models.LiveLocationSession;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.5kD */
/* loaded from: classes4.dex */
public final class C119485kD implements InterfaceC44552KyY {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;

    public C119485kD(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A02 = C273518x.A00(68565);
        this.A01 = C273518x.A00(131160);
    }

    @Override // p000X.InterfaceC44552KyY
    public void ANf(InterfaceC36416HRw interfaceC36416HRw, String str) {
        C24750yX.A0G(str, 0);
        if (!C8A2.A01(str).A19()) {
            interfaceC36416HRw.onSuccess();
            return;
        }
        ((C119555kK) AbstractC29061Hl.A06(this.A00, 65708)).A00(new ED3(interfaceC36416HRw, 4), C8A2.A01(str).A0x());
    }

    @Override // p000X.InterfaceC44552KyY
    public void AXS(AbstractC21115A8x abstractC21115A8x, String str) {
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P;
        MailboxFutureImpl mailboxFutureImplA06;
        MailboxCallback rz1;
        C24750yX.A0G(str, 0);
        MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(this.A00, 65708);
        if (C8A2.A01(str).A19()) {
            long jA00 = C8A2.A00(str);
            long jA002 = C273418w.A00(this.A01);
            C35638Gwn c35638Gwn = new C35638Gwn(abstractC21115A8x, this, str, 0);
            interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
            mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c35638Gwn);
            rz1 = new C59007Tge(1, jA002, jA00, mailboxFeature, mailboxFutureImplA06);
        } else {
            long jA003 = C8A2.A00(str);
            C35638Gwn c35638Gwn2 = new C35638Gwn(abstractC21115A8x, this, str, 1);
            interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
            mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c35638Gwn2);
            rz1 = new Rz1(16, jA003, mailboxFeature, mailboxFutureImplA06);
        }
        if (interfaceExecutorC879147rA0P.CtE(rz1)) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }

    @Override // p000X.InterfaceC44552KyY
    public void AXT(InterfaceC36417HRx interfaceC36417HRx) {
        MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(this.A00, 65708);
        C30190ECh c30190ECh = new C30190ECh(interfaceC36417HRx, this, 4);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c30190ECh);
        if (interfaceExecutorC879147rARm.CtE(new C56257Rz9(mailboxFeature, mailboxFutureImplA06, 9))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }

    @Override // p000X.InterfaceC44552KyY
    public void DJo(InterfaceC36416HRw interfaceC36416HRw, LiveLocationSession liveLocationSession) throws NumberFormatException {
        C24750yX.A0G(liveLocationSession, 0);
        int i = liveLocationSession.A00;
        if (i != -1 && i != -2) {
            interfaceC36416HRw.onSuccess();
            return;
        }
        C119555kK c119555kK = (C119555kK) AbstractC29061Hl.A06(this.A00, 65708);
        String str = liveLocationSession.A07;
        if (str == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        long j = Long.parseLong(str);
        long jA0x = C8A2.A01(liveLocationSession.A05).A0x();
        String str2 = liveLocationSession.A04;
        if (str2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        long jA09 = AbstractC93734aB.A09(liveLocationSession.A08);
        long j2 = liveLocationSession.A02;
        long j3 = liveLocationSession.A01;
        ED3 ed3 = new ED3(interfaceC36416HRw, 5);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c119555kK, 0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, ed3);
        if (interfaceExecutorC879147rA0P.CtE(new C59065The(c119555kK, mailboxFutureImplA06, str2, jA0x, j, jA09, j2, j3))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }
}
