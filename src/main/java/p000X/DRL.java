package p000X;

import android.os.Bundle;
import android.view.View;
import com.facebook.advancedcryptotransport.model.PeerDevice;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.messengerprefs.advancedcrypto.activesessions.ActiveSessionsDetailMenuFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.pinnedmessages.consumption.PinnedMessagesLongClickBottomSheet;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;

/* loaded from: classes6.dex */
public final class DRL implements UBW {

    /* renamed from: $t */
    public final int f1288$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    public DRL(Object obj, Object obj2, Object obj3, Object obj4, String str, int i) {
        this.f1288$t = i;
        this.A03 = obj4;
        this.A02 = obj2;
        this.A00 = obj;
        this.A04 = str;
        this.A01 = obj3;
    }

    @Override // p000X.UBW
    public final void onClick(View view) {
        if (this.f1288$t != 0) {
            ThreadKey threadKey = (ThreadKey) this.A01;
            if (ThreadKey.A0i(threadKey)) {
                ThreadSummary threadSummary = (ThreadSummary) this.A02;
                CHG chg = MigBottomSheetDialogFragment.A00;
                AbstractC165627oS.A0a().A03(new CommunityMessagingLoggerModel(null, null, AbstractC22362AkN.A10(threadSummary), AbstractC22353AkE.A0y(threadSummary), C18O.A0g(threadSummary.A0i), null, "unpin_button", "pinned_message_overflow_menu", "unpin_message", "thread_view", null, null));
            }
            PinnedMessagesLongClickBottomSheet pinnedMessagesLongClickBottomSheet = (PinnedMessagesLongClickBottomSheet) this.A03;
            CHG chg2 = MigBottomSheetDialogFragment.A00;
            ((C32907FeZ) AbstractC29061Hl.A06(AbstractC22361AkM.A0C(pinnedMessagesLongClickBottomSheet, pinnedMessagesLongClickBottomSheet.A00), 100946)).A00(threadKey, this.A04, C29974E3p.A00(pinnedMessagesLongClickBottomSheet, this.A00, 34));
            pinnedMessagesLongClickBottomSheet.A0z();
            return;
        }
        C24735Bka c24735Bka = (C24735Bka) this.A03;
        Object objA00 = AbstractC480329m.A00((InterfaceC881248q) this.A02);
        PeerDevice peerDevice = (PeerDevice) this.A00;
        String str = this.A04;
        C26930Clt c26930Clt = (C26930Clt) this.A01;
        if (objA00 instanceof InterfaceC879547v) {
            C0X0 c0x0BH4 = ((InterfaceC879547v) objA00).BH4();
            C24750yX.A0C(c0x0BH4);
            if (c0x0BH4.A0a("active_session_detailed_menu") == null) {
                C0A7 c0a7 = new C0A7(c0x0BH4);
                CHG chg3 = MigBottomSheetDialogFragment.A00;
                FbUserSession fbUserSession = c24735Bka.A00;
                DOJ doj = new DOJ(c26930Clt);
                AbstractC93764aE.A13(fbUserSession, peerDevice, str);
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putParcelable("CONTENT_PEER_DEVICE_ARG", peerDevice);
                bundleA0G.putString("CONTENT_LOGGER_FLOW_ID_ARG", str);
                ActiveSessionsDetailMenuFragment activeSessionsDetailMenuFragment = new ActiveSessionsDetailMenuFragment();
                activeSessionsDetailMenuFragment.setArguments(bundleA0G);
                activeSessionsDetailMenuFragment.A00 = doj;
                activeSessionsDetailMenuFragment.A1L(new DW5(fbUserSession, activeSessionsDetailMenuFragment));
                c0a7.A0R(activeSessionsDetailMenuFragment, "active_session_detailed_menu");
                c0a7.A06();
            }
        }
    }
}
