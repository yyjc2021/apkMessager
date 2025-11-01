package p000X;

import android.content.Context;
import android.content.DialogInterface;
import com.facebook.messaging.publicchats.broadcastchats.threaddetails.biimredirectbottomsheet.ChannelHeaderBiimRedirectBottomSheet;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes5.dex */
public final class A6e implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f709$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public A6e(Object obj, Object obj2, int i) {
        this.f709$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.f709$t) {
            case 0:
                AbstractC93754aD.A0I(((C201139gT) this.A01).A01).post((Runnable) this.A00);
                break;
            case 1:
                AbstractC10200Or.A0B((Context) this.A00, AbstractC93734aB.A0D(C0C4.A04(C18O.A0k(AbstractC93744aC.A0L(((C205419op) C273418w.A0D(((C201139gT) this.A01).A03)).A00), 36877358002668331L))));
                break;
            case 2:
                C1925596a c1925596aA01 = C181048fV.A01((C181048fV) this.A01);
                if (c1925596aA01.A00 != null) {
                    A0P.A00((A0P) C273418w.A0D(c1925596aA01.A04), c1925596aA01.A00, "ok_button_clicked");
                }
                C18N.A1I(C273418w.A0A(c1925596aA01.A02), C1DM.A4g, false);
                break;
            case 3:
                C24750yX.A0G(dialogInterface, 0);
                ChannelHeaderBiimRedirectBottomSheet channelHeaderBiimRedirectBottomSheet = (ChannelHeaderBiimRedirectBottomSheet) this.A01;
                C202849jm c202849jm = ChannelHeaderBiimRedirectBottomSheet.A06;
                C273418w.A0G(channelHeaderBiimRedirectBottomSheet.A04);
                AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A00;
                long j = channelHeaderBiimRedirectBottomSheet.A00;
                C24750yX.A0G(anonymousClass473, 0);
                C22369AkV.A06(Long.valueOf(j), 331, 168, C22369AkV.A00());
                dialogInterface.dismiss();
                MailboxFeature mailboxFeature = (MailboxFeature) C1C7.A02(null, anonymousClass473, 68617);
                long j2 = channelHeaderBiimRedirectBottomSheet.A00;
                C187208rO c187208rO = new C187208rO(channelHeaderBiimRedirectBottomSheet, 21);
                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c187208rO);
                if (!interfaceExecutorC879147rA0P.CtE(new C59113TiQ(10, j2, mailboxFeature, mailboxFutureImplA06, mailboxFutureImplA04))) {
                    mailboxFutureImplA04.cancel(false);
                    mailboxFutureImplA06.cancel(false);
                    break;
                }
                break;
            default:
                PfT pfT = (PfT) this.A00;
                ((C209249xD) AbstractC272018e.A05(69346)).A00(pfT.loggerEntryPointValue, C9ZZ.DISMISS_BUTTON_CLICK);
                break;
        }
    }
}
