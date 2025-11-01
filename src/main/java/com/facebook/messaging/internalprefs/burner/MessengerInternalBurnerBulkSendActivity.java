package com.facebook.messaging.internalprefs.burner;

import com.facebook.endtoend.EndToEnd;
import com.facebook.msys.mca.MailboxFutureImpl;
import p000X.AbstractC272018e;
import p000X.AbstractC47204MeD;
import p000X.AbstractC62092re;
import p000X.C139276fd;
import p000X.C18O;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C2SA;
import p000X.C46262LvE;
import p000X.InterfaceExecutorC879147r;
import p000X.NsX;

/* loaded from: classes9.dex */
public final class MessengerInternalBurnerBulkSendActivity extends MessengerInternalBurnerActivity {
    public final C273418w A00 = C273518x.A00(98494);
    public final C139276fd A01 = (C139276fd) AbstractC272018e.A05(69266);

    public static final void A08(MessengerInternalBurnerBulkSendActivity messengerInternalBurnerBulkSendActivity, C2SA c2sa, String str, String str2) {
        C46262LvE c46262LvE = new C46262LvE(c2sa);
        int i = ((MessengerInternalBurnerActivity) messengerInternalBurnerBulkSendActivity).A01;
        boolean z = ((MessengerInternalBurnerActivity) messengerInternalBurnerBulkSendActivity).A06;
        boolean zIsRunningEndToEndTest = EndToEnd.isRunningEndToEndTest();
        int iA00 = AbstractC47204MeD.A00(((MessengerInternalBurnerActivity) messengerInternalBurnerBulkSendActivity).A03);
        int i2 = ((MessengerInternalBurnerActivity) messengerInternalBurnerBulkSendActivity).A00;
        InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(c46262LvE);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0I);
        if (interfaceExecutorC879147rA0I.CtE(new NsX(c46262LvE, mailboxFutureImplA04, str, str2, i, iA00, i2, z, zIsRunningEndToEndTest))) {
            return;
        }
        mailboxFutureImplA04.A08();
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return "burnerBulkSend";
    }
}
