package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;

/* loaded from: classes5.dex */
public final class AC4 implements InterfaceC75793dd {

    /* renamed from: $t */
    public final int f766$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public AC4(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f766$t = i;
        this.A00 = obj2;
        this.A03 = obj3;
        this.A01 = obj4;
        this.A02 = obj;
    }

    @Override // p000X.InterfaceC75793dd
    public final void CQL(User user) {
        if (this.f766$t != 0) {
            if (user != null) {
                ((C51S) this.A01).A07(new ACJ(0, user, this.A00, this.A03), (UserKey) this.A02);
                return;
            }
            return;
        }
        if (user == null || !user.A0D() || ((C119775kl) this.A00).A02()) {
            return;
        }
        C140926iV c140926iV = (C140926iV) this.A03;
        C273418w c273418w = C140926iV.A0P;
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c140926iV.A09), "messenger_url_click_logging_event");
        if (c62112rgA0A.isSampled()) {
            ThreadKey threadKey = (ThreadKey) this.A01;
            AbstractC93744aC.A1A(c62112rgA0A, threadKey.A02);
            c62112rgA0A.A6X("customer_id", Long.valueOf(threadKey.A05));
            c62112rgA0A.A5q(C9ZI.A01, TraceFieldType.AdhocEventName);
            c62112rgA0A.A7f("url", this.A02.toString());
            c62112rgA0A.Beo();
        }
    }
}
