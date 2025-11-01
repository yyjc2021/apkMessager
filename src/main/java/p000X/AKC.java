package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.aibot.logging.events.OnAIButtonRailTap;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes5.dex */
public final class AKC implements InterfaceC30531Og {
    public final C273418w A00;
    public final ThreadKey A01;

    @NeverInline
    public AKC(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 1);
        this.A01 = threadKey;
        this.A00 = C273318u.A00(69311);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0I(interfaceC872644c, str);
        if (!str.equals("com.facebook.xapp.messaging.aibot.logging.events.OnAIButtonRailTap")) {
            throw C18P.A0c(str);
        }
        OnAIButtonRailTap onAIButtonRailTap = (OnAIButtonRailTap) interfaceC872644c;
        C24750yX.A0G(onAIButtonRailTap, 0);
        A0Z a0z = (A0Z) C273418w.A0D(this.A00);
        String str2 = onAIButtonRailTap.A00;
        ThreadKey threadKey = this.A01;
        String str3 = onAIButtonRailTap.A04;
        String str4 = onAIButtonRailTap.A01;
        String str5 = onAIButtonRailTap.A03;
        String str6 = onAIButtonRailTap.A02;
        C18O.A1N(str2, 0, str5);
        A0Z.A00(threadKey, a0z, str2, str3, str4, "message_bottom_rail_shortcut", str5, str6, 2L);
    }
}
