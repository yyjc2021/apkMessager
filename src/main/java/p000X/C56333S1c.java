package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadview.params.MessageDeepLinkInfo;
import com.facebook.messaging.threadview.params.ThreadViewMessagesInitParams;
import com.facebook.messaging.threadview.params.ThreadViewParams;

/* renamed from: X.S1c */
/* loaded from: classes11.dex */
public final class C56333S1c {
    public final /* synthetic */ C56319S0n A00;

    public C56333S1c(C56319S0n c56319S0n) {
        this.A00 = c56319S0n;
    }

    public void A00() {
        C56319S0n c56319S0n = this.A00;
        c56319S0n.A1X(null, C0RG.A00);
        C56319S0n.A0Y(c56319S0n);
    }

    public void A01(ThreadViewParams threadViewParams) {
        C56319S0n c56319S0n = this.A00;
        int i = C56319S0n.A1m;
        if (c56319S0n.A1e) {
            return;
        }
        EnumC28021Bz enumC28021Bz = EnumC28021Bz.A1p;
        EnumC28021Bz enumC28021Bz2 = threadViewParams.A0E;
        boolean zEquals = enumC28021Bz.equals(enumC28021Bz2);
        if (!zEquals || c56319S0n.A1g) {
            if (EnumC28021Bz.A2V.equals(enumC28021Bz2)) {
                C139736gO c139736gOA0Y = AbstractC56224RyX.A0Y(c56319S0n);
                FbUserSession fbUserSession = c56319S0n.A0L;
                ThreadKey threadKey = threadViewParams.A08;
                C24750yX.A0I(fbUserSession, threadKey);
                C139736gO.A04(fbUserSession, c139736gOA0Y, threadKey, "CHAT_HEAD_OPEN_FROM_INBOX_EVENT");
                C56319S0n.A0n(c56319S0n, threadKey, "open_from_chat_head_inbox");
            }
            if (EnumC28021Bz.A25.equals(enumC28021Bz2)) {
                C139736gO c139736gOA0Y2 = AbstractC56224RyX.A0Y(c56319S0n);
                FbUserSession fbUserSession2 = c56319S0n.A0L;
                ThreadKey threadKey2 = threadViewParams.A08;
                C24750yX.A0I(fbUserSession2, threadKey2);
                C139736gO.A04(fbUserSession2, c139736gOA0Y2, threadKey2, "CHAT_HEAD_OPEN_FROM_SEARCH_EVENT");
            }
            ThreadKey threadKey3 = threadViewParams.A08;
            NavigationTrigger navigationTrigger = threadViewParams.A09;
            ThreadViewMessagesInitParams threadViewMessagesInitParams = threadViewParams.A0C;
            MessageDeepLinkInfo messageDeepLinkInfo = threadViewParams.A0A;
            Long lValueOf = Long.valueOf(threadViewParams.A03);
            Boolean boolValueOf = Boolean.valueOf(threadViewParams.A0Z);
            C56319S0n.A0l(c56319S0n, threadKey3, navigationTrigger, enumC28021Bz2, lValueOf);
            ((C30041Ly) c56319S0n.A0a.get()).A01(C56319S0n.A08(c56319S0n, threadKey3, navigationTrigger, messageDeepLinkInfo, threadViewMessagesInitParams, enumC28021Bz2, lValueOf, boolValueOf.booleanValue()));
            if (!zEquals) {
                return;
            }
        }
        C56319S0n.A0Y(c56319S0n);
    }
}
