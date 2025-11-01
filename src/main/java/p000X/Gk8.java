package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.groups.members.component.seeall.GroupMemberSeeAllRowItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* loaded from: classes7.dex */
public final class Gk8 implements InterfaceC36287HMn {

    /* renamed from: $t */
    public final int f1853$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public Gk8(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f1853$t = i;
        this.A02 = obj4;
        this.A01 = obj;
        this.A00 = obj2;
        this.A03 = obj3;
    }

    @Override // p000X.InterfaceC36287HMn
    public final void CQJ(ThreadSummary threadSummary) {
        if (this.f1853$t != 0) {
            if (threadSummary != null) {
                C36624HaZ c36624HaZ = (C36624HaZ) this.A02;
                Context context = (Context) this.A01;
                AbstractC36523HXa abstractC36523HXa = (AbstractC36523HXa) this.A00;
                ThreadKey threadKey = (ThreadKey) this.A03;
                ((C32958Fg0) C273318u.A05(context, 100072)).A00(((LD7) abstractC36523HXa).A02, AbstractC44953LDy.A00(c36624HaZ), threadKey, threadSummary);
                return;
            }
            return;
        }
        if (threadSummary != null) {
            B3j b3j = (B3j) this.A03;
            FbUserSession fbUserSession = b3j.A00;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            Context contextRequireContext = b3j.requireContext();
            GroupMemberSeeAllRowItem groupMemberSeeAllRowItem = (GroupMemberSeeAllRowItem) this.A00;
            ((C2BR) this.A02).A00(contextRequireContext, fbUserSession, groupMemberSeeAllRowItem.A02).A02(new C35085GkJ(1, this.A01, threadSummary, groupMemberSeeAllRowItem, b3j));
        }
    }
}
