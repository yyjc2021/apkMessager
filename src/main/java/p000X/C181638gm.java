package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.8gm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C181638gm {
    public final C181648gn A00;

    public C181638gm(Context context, AbstractC10740Re abstractC10740Re, C0X0 c0x0, C0X0 c0x02, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, InterfaceC30148EAi interfaceC30148EAi, InterfaceC165037nE interfaceC165037nE, C6T5 c6t5, InterfaceC22326Ajn interfaceC22326Ajn, HPX hpx, InterfaceC21998Adv interfaceC21998Adv, C6ZV c6zv, User user, Capabilities capabilities, String str) {
        if (!str.equals("MessageListItems")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C181648gn(context, abstractC10740Re, c0x0, c0x02, fbUserSession, threadKey, threadSummary, interfaceC30148EAi, interfaceC165037nE, c6t5, interfaceC22326Ajn, hpx, interfaceC21998Adv, c6zv, user, capabilities);
    }
}
