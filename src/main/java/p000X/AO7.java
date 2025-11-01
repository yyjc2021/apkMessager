package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.reactions.MessageReactionsOverlayFragment;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.base.Function;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class AO7 implements Function {
    public final /* synthetic */ MessageReactionsOverlayFragment A00;
    public final /* synthetic */ Integer A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ Map A04;

    public AO7(MessageReactionsOverlayFragment messageReactionsOverlayFragment, Integer num, String str, String str2, Map map) {
        this.A00 = messageReactionsOverlayFragment;
        this.A03 = str;
        this.A02 = str2;
        this.A04 = map;
        this.A01 = num;
    }

    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        boolean z;
        if (AnonymousClass001.A1U(obj)) {
            z = false;
        } else {
            MessageReactionsOverlayFragment messageReactionsOverlayFragment = this.A00;
            String str = this.A03;
            String str2 = this.A02;
            Map map = this.A04;
            Capabilities capabilities = MessageReactionsOverlayFragment.A0e;
            Message message = messageReactionsOverlayFragment.A05;
            ParticipantInfo participantInfo = message != null ? message.A0L : null;
            C8VR c8vr = messageReactionsOverlayFragment.A09;
            if (message != null && participantInfo != null && c8vr != null) {
                String strA0h = !messageReactionsOverlayFragment.A0A.A00() ? AnonymousClass001.A0h(messageReactionsOverlayFragment.A0A.A00.iterator()) : null;
                String str3 = participantInfo.A0G.f3830id;
                ThreadSummary threadSummary = messageReactionsOverlayFragment.A06;
                c8vr.A00(message, null, threadSummary != null ? Integer.valueOf(threadSummary.A1B.size()) : null, str2, "reaction", strA0h, str, str3, map);
            }
            if (str != null) {
                ((C114775aW) messageReactionsOverlayFragment.A0W.get()).A0C("reactions_select");
            }
            Integer num = this.A01;
            ThreadSummary threadSummary2 = messageReactionsOverlayFragment.A06;
            if (threadSummary2 != null) {
                C199569bw c199569bw = messageReactionsOverlayFragment.A0B;
                if (c199569bw == null) {
                    C205279ob c205279ob = (C205279ob) C1Y5.A00(C18M.A00(377), "All", new Object[]{threadSummary2});
                    c199569bw = new C199569bw();
                    c199569bw.A00 = c205279ob;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    messageReactionsOverlayFragment.A0B = c199569bw;
                }
                C200119dE c200119dE = c199569bw.A00.A00;
                C18N.A19();
                C1YE c1ye = c200119dE.A02;
                c1ye.A05(AbstractC93724aA.A00(1361), "logSecondaryConversion");
                c1ye.A00();
            }
            Message message2 = messageReactionsOverlayFragment.A05;
            if (message2 != null && message2.A1f != null) {
                MY7 my7 = (MY7) messageReactionsOverlayFragment.A0U.get();
                FbUserSession fbUserSession = messageReactionsOverlayFragment.A01;
                AnonymousClass066.A00(fbUserSession);
                Context contextRequireContext = messageReactionsOverlayFragment.requireContext();
                Message message3 = messageReactionsOverlayFragment.A05;
                my7.A00(contextRequireContext, fbUserSession, message3.A0V, messageReactionsOverlayFragment.A06, MessageReactionsOverlayFragment.A0e, num, str, message3.A1f, message3.A05);
            }
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
