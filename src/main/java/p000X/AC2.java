package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.user.model.User;

/* loaded from: classes5.dex */
public final class AC2 implements InterfaceC75793dd {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C119775kl A01;
    public final /* synthetic */ ThreadKey A02;
    public final /* synthetic */ String A03;

    public AC2(FbUserSession fbUserSession, C119775kl c119775kl, ThreadKey threadKey, String str) {
        this.A01 = c119775kl;
        this.A00 = fbUserSession;
        this.A02 = threadKey;
        this.A03 = str;
    }

    @Override // p000X.InterfaceC75793dd
    public final void CQL(User user) {
        if (user != null) {
            C119775kl c119775kl = this.A01;
            ThreadKey threadKey = this.A02;
            String str = this.A03;
            if (!user.A0D() || c119775kl.A02()) {
                return;
            }
            C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "messenger_url_click_logging_event");
            if (c62112rgA0A.isSampled()) {
                AbstractC93744aC.A1A(c62112rgA0A, threadKey.A02);
                c62112rgA0A.A6X("customer_id", Long.valueOf(threadKey.A05));
                c62112rgA0A.A5q(C9ZI.A01, TraceFieldType.AdhocEventName);
                c62112rgA0A.A7f("url", String.valueOf(str));
                c62112rgA0A.Beo();
            }
        }
    }
}
