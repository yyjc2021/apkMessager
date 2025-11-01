package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.confirmation.ConfirmationData;
import com.facebook.payments.confirmation.SimpleConfirmationData;
import com.facebook.payments.model.PaymentItemType;

/* renamed from: X.Nun */
/* loaded from: classes9.dex */
public final class C49703Nun implements InterfaceC50533OXg {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;

    @Override // p000X.InterfaceC50533OXg
    public /* bridge */ /* synthetic */ void BPw(FbUserSession fbUserSession, ConfirmationData confirmationData) {
        SimpleConfirmationData simpleConfirmationData = (SimpleConfirmationData) confirmationData;
        C24750yX.A0I(fbUserSession, simpleConfirmationData);
        ((C49704Nuo) C273418w.A0D(this.A02)).BPw(fbUserSession, simpleConfirmationData);
    }

    @Override // p000X.InterfaceC50533OXg
    public /* bridge */ /* synthetic */ void Buq(FbUserSession fbUserSession, ConfirmationData confirmationData, L6L l6l) {
        SimpleConfirmationData simpleConfirmationData = (SimpleConfirmationData) confirmationData;
        C24750yX.A0G(fbUserSession, 0);
        int iA04 = AbstractC93754aD.A04(simpleConfirmationData, l6l, 1);
        MGl mGlAfs = l6l.Afs();
        if (mGlAfs == null || mGlAfs.ordinal() != 5) {
            ((C49704Nuo) C273418w.A0D(this.A02)).A02(l6l, simpleConfirmationData);
            return;
        }
        C49710Nuu c49710Nuu = (C49710Nuu) l6l;
        PaymentItemType paymentItemType = c49710Nuu.A00;
        SY0 sy0A00 = paymentItemType.A00();
        C24750yX.A0C(sy0A00);
        MZF mzf = (MZF) C273418w.A0D(this.A01);
        String str = c49710Nuu.A01;
        SY0 sy0A002 = paymentItemType.A00();
        int iOrdinal = sy0A00.ordinal();
        mzf.A01(sy0A002, iOrdinal != iA04 ? iOrdinal != 11 ? MG5.SIMPLE : MG5.MFS_CASHOUT : MG5.P2P, str);
    }

    @Override // p000X.InterfaceC50533OXg
    public void D2e(AbstractC48678NGv abstractC48678NGv) {
        C24750yX.A0G(abstractC48678NGv, 0);
        ((C49704Nuo) C273418w.A0D(this.A02)).A0A = abstractC48678NGv;
    }
}
