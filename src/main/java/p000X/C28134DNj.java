package p000X;

import com.facebook.messaging.communitymessaging.model.Member;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import java.util.ArrayList;

/* renamed from: X.DNj, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28134DNj implements InterfaceC30071E7i {
    public final /* synthetic */ C23338B4i A00;

    public C28134DNj(C23338B4i c23338B4i) {
        this.A00 = c23338B4i;
    }

    @Override // p000X.InterfaceC30071E7i
    public void Cby(long j) {
        String str;
        C23338B4i c23338B4i = this.A00;
        if (c23338B4i.A04 == null || c23338B4i.A0G.isEmpty()) {
            return;
        }
        if (c23338B4i.A0C != null) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            C4GG c4ggA0e = C18N.A0e(c23338B4i.A0G);
            while (c4ggA0e.hasNext()) {
                Member member = (Member) C18N.A0o(c4ggA0e);
                C273418w.A0G(c23338B4i.A0U);
                if (c23338B4i.A02 == null) {
                    str = "fbUserSession";
                } else {
                    User userA00 = D0K.A00(member, 50);
                    C28908Dij c28908Dij = C28565Dct.A0B;
                    C2MG c2mg = member.A0K ? C2MG.A05 : C2MG.A04;
                    ThreadKey threadKey = c23338B4i.A0C;
                    if (threadKey != null) {
                        arrayListA0t.add(new C28565Dct(threadKey, c2mg, userA00, AbstractC26348Cc0.A00(member), null, member.A0C, null, member.A01, member.A0Q, member.A03 == j ? false : member.A0M, member.A0R));
                    } else {
                        str = "threadKey";
                    }
                }
            }
            c23338B4i.A0I = arrayListA0t;
            C23338B4i.A08(c23338B4i, arrayListA0t);
            return;
        }
        str = "threadKey";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
