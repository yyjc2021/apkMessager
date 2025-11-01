package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.groups.members.component.seeall.GroupMemberSeeAllRowItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;

/* loaded from: classes6.dex */
public final class DM6 implements InterfaceC75793dd {
    public final /* synthetic */ View A00;
    public final /* synthetic */ B3j A01;
    public final /* synthetic */ GroupMemberSeeAllRowItem A02;
    public final /* synthetic */ ThreadKey A03;
    public final /* synthetic */ ThreadSummary A04;
    public final /* synthetic */ String A05;

    public DM6(View view, B3j b3j, GroupMemberSeeAllRowItem groupMemberSeeAllRowItem, ThreadKey threadKey, ThreadSummary threadSummary, String str) {
        this.A01 = b3j;
        this.A03 = threadKey;
        this.A02 = groupMemberSeeAllRowItem;
        this.A00 = view;
        this.A04 = threadSummary;
        this.A05 = str;
    }

    @Override // p000X.InterfaceC75793dd
    public final void CQL(User user) throws NumberFormatException {
        if (user != null) {
            C27795D4p c27795D4p = C27795D4p.A00;
            B3j b3j = this.A01;
            Context contextRequireContext = b3j.requireContext();
            FbUserSession fbUserSession = b3j.A00;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            ThreadKey threadKey = this.A03;
            GroupMemberSeeAllRowItem groupMemberSeeAllRowItem = this.A02;
            View view = this.A00;
            C0X0 parentFragmentManager = b3j.getParentFragmentManager();
            C2MG c2mg = groupMemberSeeAllRowItem.A01;
            EnumC28011By enumC28011By = this.A04.A0c;
            if (enumC28011By == null) {
                enumC28011By = EnumC28011By.A0F;
            }
            c27795D4p.A00(contextRequireContext, view, parentFragmentManager, fbUserSession, enumC28011By, threadKey, c2mg, user, null, this.A05);
        }
    }
}
