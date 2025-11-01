package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.groups.plugins.groupchatupgradedtocommunity.groupchatpausedandupgradedtocommunityhintcard.GroupChatPausedAndUpgradedToCommunityHintCardImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes5.dex */
public final class A7e implements View.OnClickListener {
    public final /* synthetic */ GroupChatPausedAndUpgradedToCommunityHintCardImplementation A00;
    public final /* synthetic */ boolean A01;

    public A7e(GroupChatPausedAndUpgradedToCommunityHintCardImplementation groupChatPausedAndUpgradedToCommunityHintCardImplementation, boolean z) {
        this.A01 = z;
        this.A00 = groupChatPausedAndUpgradedToCommunityHintCardImplementation;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05 = C0DX.A05(-265749719);
        boolean z = this.A01;
        GroupChatPausedAndUpgradedToCommunityHintCardImplementation groupChatPausedAndUpgradedToCommunityHintCardImplementation = this.A00;
        ThreadSummary threadSummary = groupChatPausedAndUpgradedToCommunityHintCardImplementation.A02;
        Context context = groupChatPausedAndUpgradedToCommunityHintCardImplementation.A00;
        MigColorScheme migColorScheme = groupChatPausedAndUpgradedToCommunityHintCardImplementation.A04;
        FbUserSession fbUserSession = groupChatPausedAndUpgradedToCommunityHintCardImplementation.A01;
        AbstractC93764aE.A0k(2, context, migColorScheme, fbUserSession);
        if (threadSummary != null) {
            C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 65699);
            C273418w c273418wA00 = C273318u.A00(83048);
            if (z) {
                AbstractC272018e.A05(68401);
                C23061AwO c23061AwO = new C23061AwO(context, migColorScheme);
                c23061AwO.A0M(2132031819);
                c23061AwO.A05(2132031817);
                c23061AwO.A0D(new GTZ(3, c273418wA00, threadSummary, c273418wA02), 2132031818);
                c23061AwO.A0B(DialogInterfaceOnClickListenerC21087A6p.A00, 2132031816);
                c23061AwO.A03();
            } else {
                Object objA05 = AbstractC272018e.A05(83051);
                C22724AqU c22724AqU = (C22724AqU) C273418w.A0D(c273418wA00);
                ThreadKey threadKey = threadSummary.A0i;
                c22724AqU.A03(new CommunityMessagingLoggerModel(null, null, null, null, C18O.A0g(threadKey), null, AbstractC93724aA.A00(1568), AbstractC93724aA.A00(85), AbstractC93724aA.A00(95), "messenger", null, null));
                ((C52742Wq) C273418w.A0D(c273418wA02)).A00(new C22570Anp(34, context, fbUserSession, objA05), threadKey.A04);
            }
        }
        C0DX.A0B(1224126350, iA05);
    }
}
