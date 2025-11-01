package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.service.model.SendMessageMethodParams;
import com.google.common.collect.ImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.Ghj */
/* loaded from: classes7.dex */
public final class C34930Ghj implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "SendMessageMethod";
    public final GFn A02 = (GFn) C272118f.A01(99905);
    public final C34124G8a A01 = (C34124G8a) AbstractC272018e.A05(100839);
    public final C54492bp A00 = (C54492bp) C272118f.A01(66076);

    @NeverInline
    public C34930Ghj() {
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        String str;
        ImmutableMap immutableMap;
        SendMessageMethodParams sendMessageMethodParams = (SendMessageMethodParams) obj;
        Message message = sendMessageMethodParams.A00;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ThreadKey threadKey = message.A0V;
        if (threadKey == null && (immutableMap = message.A1A) != null && !immutableMap.isEmpty()) {
            str = "/threads";
        } else if (ThreadKey.A0q(threadKey)) {
            long j = threadKey.A02;
            C38941mF c38941mF = C38941mF.A00;
            C77173i9 c77173i9 = new C77173i9(c38941mF);
            String string = Long.toString(j);
            C2L6 c2l6A0w = AbstractC93734aB.A0w(c38941mF);
            c2l6A0w.A0r("type", "id");
            c2l6A0w.A0r("id", string);
            c77173i9.A0h(c2l6A0w);
            arrayListA0t.add(new BasicNameValuePair("to", c77173i9.toString()));
            str = "me/threads";
        } else {
            arrayListA0t.add(new BasicNameValuePair("id", AbstractC10760Rg.A0W("gt_", threadKey.A04)));
            str = "/messages";
        }
        this.A01.A00(message, sendMessageMethodParams.A01, sendMessageMethodParams.A02, arrayListA0t);
        C864640t c864640t = new C864640t();
        ECF.A1P(c864640t, "sendMessage");
        ECH.A1H(c864640t, str, arrayListA0t);
        c864640t.A04(this.A00.A00(C1BN.A06(C18Q.A09())));
        return c864640t.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        return AbstractC93754aD.A0r(c867842a.A01(), "id");
    }
}
