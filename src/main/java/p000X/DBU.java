package p000X;

import android.content.DialogInterface;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;

/* loaded from: classes6.dex */
public final class DBU implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f1153$t;
    public final Object A00;
    public final boolean A01;

    public DBU(int i, Object obj, boolean z) {
        this.f1153$t = i;
        this.A01 = z;
        this.A00 = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) throws NumberFormatException {
        CO3 co3;
        AbstractC27651CzM abstractC27651CzM;
        String str;
        String str2;
        String str3;
        MailboxFeature mailboxFeatureA0Y;
        long jA05;
        PrivacyContext privacyContextA0c;
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P;
        MailboxFutureImpl mailboxFutureImplA06;
        int i2;
        AiBotCreationViewModel aiBotCreationViewModel;
        switch (this.f1153$t) {
            case 0:
                AbstractC22357AkI.A18(dialogInterface);
                if (this.A01 && (aiBotCreationViewModel = ((C0C) this.A00).A0A) != null) {
                    C0WC c0wc = aiBotCreationViewModel.A0N;
                    while (!c0wc.AH4(c0wc.getValue(), aiBotCreationViewModel.A0W.getValue())) {
                    }
                    C29037Dlz.A01(aiBotCreationViewModel, ViewModelKt.getViewModelScope(aiBotCreationViewModel), 10);
                }
                abstractC27651CzM = (AbstractC27651CzM) this.A00;
                break;
            case 1:
                if (!this.A01 || (abstractC27651CzM = ((B5V) this.A00).A02) == null) {
                    return;
                }
                break;
            case 2:
                CxN cxN = (CxN) this.A00;
                DAX daxA0b = AbstractC22358AkJ.A0b(cxN.A07);
                FbUserSession fbUserSession = cxN.A03;
                String strValueOf = String.valueOf(cxN.A00);
                String str4 = cxN.A09;
                boolean z = this.A01;
                C24750yX.A0G(fbUserSession, 0);
                C22724AqU c22724AqUA0S = AbstractC22357AkI.A0S(daxA0b.A00);
                if (z) {
                    str = "approve_all_confirmation";
                    str2 = "yes_approve_button";
                    str3 = "approve_all_confirmed";
                } else {
                    str = "decline_all_confirmation";
                    str2 = "yes_decline_button";
                    str3 = "decline_all_confirmed";
                }
                c22724AqUA0S.A03(new CommunityMessagingLoggerModel(null, null, strValueOf, str4, null, null, str2, str, str3, "member_requests", null, null));
                C27639Cz9 c27639Cz9 = (C27639Cz9) C273418w.A0D(cxN.A05);
                FbUserSession fbUserSession2 = cxN.A03;
                long j = Long.parseLong(cxN.A09);
                long j2 = cxN.A00;
                if (z) {
                    DLO dlo = new DLO(cxN, 0);
                    mailboxFeatureA0Y = AbstractC22364AkP.A0Y(fbUserSession2);
                    jA05 = AbstractC22355AkG.A05(j2, j);
                    privacyContextA0c = AbstractC22361AkM.A0c(c27639Cz9.A01);
                    C22388Ako c22388AkoA00 = C22388Ako.A00(dlo, 39);
                    interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Y, 0);
                    mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c22388AkoA00);
                    i2 = 7;
                } else {
                    DLO dlo2 = new DLO(cxN, 1);
                    mailboxFeatureA0Y = AbstractC22364AkP.A0Y(fbUserSession2);
                    jA05 = AbstractC22355AkG.A05(j2, j);
                    privacyContextA0c = AbstractC22361AkM.A0c(c27639Cz9.A01);
                    C22388Ako c22388AkoA002 = C22388Ako.A00(dlo2, 41);
                    interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Y, 0);
                    mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c22388AkoA002);
                    i2 = 5;
                }
                if (interfaceExecutorC879147rA0P.CtE(new C59113TiQ(i2, jA05, mailboxFeatureA0Y, privacyContextA0c, mailboxFutureImplA06))) {
                    return;
                }
                mailboxFutureImplA06.cancel(false);
                return;
            case 3:
                boolean z2 = this.A01;
                C27792D4l c27792D4lA00 = C22539AnJ.A00((C176248Ks) this.A00);
                c27792D4lA00.A01 = !z2 ? EnumC26023CNx.A09 : EnumC26023CNx.A03;
                c27792D4lA00.A00 = CO3.A0B;
                c27792D4lA00.A01();
                return;
            case 4:
                boolean z3 = this.A01;
                C176248Ks c176248Ks = (C176248Ks) this.A00;
                C27792D4l c27792D4lA002 = C22539AnJ.A00(c176248Ks);
                if (z3) {
                    c27792D4lA002.A01 = EnumC26023CNx.A03;
                    co3 = CO3.A0E;
                } else {
                    c27792D4lA002.A01 = EnumC26023CNx.A09;
                    co3 = CO3.A0K;
                }
                c27792D4lA002.A00 = co3;
                c27792D4lA002.A01();
                c176248Ks.A0c(null);
                return;
            default:
                C27767D3c c27767D3c = (C27767D3c) this.A00;
                C27767D3c.A01(EnumC122555pn.A04, c27767D3c, this.A01);
                C273418w.A0G(c27767D3c.A06);
                PrivacyContext privacyContextNewPrivacyContextWithTransportKeyNative = PrivacyContextCoding.newPrivacyContextWithTransportKeyNative(null, "FBLegacyBroker");
                C24750yX.A0C(privacyContextNewPrivacyContextWithTransportKeyNative);
                D2A.A00(privacyContextNewPrivacyContextWithTransportKeyNative, "", 6L);
                return;
        }
        abstractC27651CzM.A0A();
    }
}
