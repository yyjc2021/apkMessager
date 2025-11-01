package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.groups.members.component.seeall.GroupMemberSeeAllRowItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.DLy, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28102DLy implements InterfaceC36287HMn {
    public final /* synthetic */ View A00;
    public final /* synthetic */ C2BR A01;
    public final /* synthetic */ B3j A02;
    public final /* synthetic */ GroupMemberSeeAllRowItem A03;
    public final /* synthetic */ ThreadKey A04;
    public final /* synthetic */ String A05;

    public C28102DLy(View view, C2BR c2br, B3j b3j, GroupMemberSeeAllRowItem groupMemberSeeAllRowItem, ThreadKey threadKey, String str) {
        this.A02 = b3j;
        this.A03 = groupMemberSeeAllRowItem;
        this.A01 = c2br;
        this.A04 = threadKey;
        this.A00 = view;
        this.A05 = str;
    }

    @Override // p000X.InterfaceC36287HMn
    public final void CQJ(ThreadSummary threadSummary) {
        if (threadSummary != null) {
            B3j b3j = this.A02;
            FbUserSession fbUserSession = b3j.A00;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            Context contextRequireContext = b3j.requireContext();
            GroupMemberSeeAllRowItem groupMemberSeeAllRowItem = this.A03;
            this.A01.A00(contextRequireContext, fbUserSession, groupMemberSeeAllRowItem.A02).A02(new DM6(this.A00, b3j, groupMemberSeeAllRowItem, this.A04, threadSummary, this.A05));
        }
    }
}
