package p000X;

import com.facebook.chatheads.view.ChatHeadCloseTargetView;
import com.facebook.chatheads.view.bubble.BubbleView;
import com.facebook.messaging.chatheads.view.ChatHeadsFullView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.params.MessageDeepLinkInfo;
import com.google.common.base.Objects;
import java.util.List;

/* loaded from: classes11.dex */
public abstract class TtI implements Runnable {
    public static final String __redex_internal_original_name = "ChatHeadWindowManager$SafeFutureRunnable";
    public final /* synthetic */ C56319S0n A00;

    public TtI(C56319S0n c56319S0n) {
        this.A00 = c56319S0n;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC60181UCl interfaceC60181UClA07;
        C56319S0n c56319S0n = this.A00;
        int i = C56319S0n.A1m;
        if (c56319S0n.A1e) {
            return;
        }
        if (this instanceof SIL) {
            C56319S0n c56319S0n2 = ((SIL) this).A00;
            if (c56319S0n2.A1g || C56319S0n.A11(SUL.INBOX_HEAD, c56319S0n2) || !(!c56319S0n2.A19.A04.isEmpty())) {
                return;
            }
            C56320S0o c56320S0o = c56319S0n2.A19;
            if (c56320S0o.A04.isEmpty()) {
                return;
            }
            EGS egsA03 = c56320S0o.A03(0);
            C0CO.A02(egsA03);
            long j = egsA03.A01;
            MessageDeepLinkInfo messageDeepLinkInfo = j != -1 ? new MessageDeepLinkInfo(null, null, null, "", AnonymousClass001.A0x(), 1L, j, false) : null;
            ThreadKey threadKey = egsA03.A03;
            EnumC28021Bz enumC28021Bz = EnumC28021Bz.A0Y;
            c56319S0n2.A1i = false;
            BubbleView bubbleView = c56319S0n2.A0S;
            if (bubbleView == null) {
                C0CO.A02(bubbleView);
                throw C0RU.createAndThrow();
            }
            BubbleView.A06(C56319S0n.A06(c56319S0n2, threadKey), bubbleView);
            if (threadKey == null || (interfaceC60181UClA07 = C56319S0n.A07(c56319S0n2, threadKey)) == null) {
                return;
            }
            interfaceC60181UClA07.D5S(threadKey, null, messageDeepLinkInfo, null, enumC28021Bz, null);
            return;
        }
        final SIM sim = (SIM) this;
        C56319S0n c56319S0n3 = sim.A00;
        if (!AbstractC56224RyX.A0S(c56319S0n3).A05) {
            sim.A01.performHapticFeedback(0);
        }
        final EGS egs = sim.A01;
        C0CO.A02(egs);
        C56319S0n.A0h(c56319S0n3, egs);
        C56319S0n.A0k(c56319S0n3, egs.A03);
        if (egs.A00 != 0) {
            C4HI c4hi = c56319S0n3.A14;
            ThreadKey threadKey2 = egs.A03;
            if (threadKey2 != null) {
                c4hi.A01.A06(AbstractC93724aA.A00(69), threadKey2.A0z());
            }
        }
        List list = c56319S0n3.A1Y;
        int size = list.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                EGS egs2 = (EGS) list.get(i2);
                if (egs2 != null && Objects.equal(egs2.A03, egs.A03)) {
                    list.remove(i2);
                    break;
                }
                i2++;
            } else {
                break;
            }
        }
        C56319S0n.A0W(c56319S0n3);
        ChatHeadsFullView chatHeadsFullView = c56319S0n3.A1G;
        if (chatHeadsFullView != null) {
            ChatHeadCloseTargetView chatHeadCloseTargetView = chatHeadsFullView.A04;
            if (chatHeadCloseTargetView == null) {
                chatHeadCloseTargetView = (ChatHeadCloseTargetView) chatHeadsFullView.A0J.inflate();
                chatHeadsFullView.A04 = chatHeadCloseTargetView;
            }
            chatHeadCloseTargetView.A0U().addListener(new Runnable() { // from class: X.Tul
                public static final String __redex_internal_original_name = "ChatHeadWindowManager$11$$ExternalSyntheticLambda0";

                @Override // java.lang.Runnable
                public final void run() {
                    SIM sim2 = sim;
                    C56319S0n.A0j(sim2.A00, egs, "fling_to_close");
                }
            }, C1E5.A01);
        }
    }
}
