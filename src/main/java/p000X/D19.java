package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes6.dex */
public final class D19 {
    public static final void A00(EnumC40055IzV enumC40055IzV, FbUserSession fbUserSession, ThreadKey threadKey, Integer num, String str, int i) {
        boolean zA0V = C24750yX.A0V(fbUserSession, num);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1598));
        if (c62112rgA0A.isSampled()) {
            boolean z = false;
            c62112rgA0A.A0F("action_type");
            C62112rg.A07(c62112rgA0A, "view_name", i);
            AbstractC93734aB.A1K(C2J9.A00(threadKey), c62112rgA0A);
            if (threadKey != null && threadKey.A15() == zA0V) {
                z = true;
            }
            c62112rgA0A.A5N("is_e2ee", Boolean.valueOf(z));
            c62112rgA0A.A7f("thread_id", threadKey != null ? C18O.A0g(threadKey) : null);
            C23259Azr c23259Azr = new C23259Azr();
            int iIntValue = num.intValue();
            c23259Azr.A07("response", iIntValue != 0 ? "thumbs_down" : "thumbs_up");
            c23259Azr.A01(enumC40055IzV, "entry_point");
            c62112rgA0A.A7h(c23259Azr, "feedback");
            c62112rgA0A.A7f("bot_response_id", str);
            c62112rgA0A.A7f("selected_item", iIntValue != 0 ? "bad_response" : "good_response");
            c62112rgA0A.Beo();
        }
    }
}
