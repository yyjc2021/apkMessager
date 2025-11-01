package p000X;

import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.groups.plugins.core.threadsettings.memberssurface.GroupMembersSurface;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.profile.logging.ContextualProfileLoggingData;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.DQw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28224DQw implements InterfaceC164247lp {
    public final /* synthetic */ B6A A00;
    public final /* synthetic */ ThreadSummary A01;

    @NeverInline
    public C28224DQw(B6A b6a, ThreadSummary threadSummary) {
        this.A00 = b6a;
        this.A01 = threadSummary;
    }

    @Override // p000X.InterfaceC164247lp
    public void Bs1(User user) {
        B6A b6a = this.A00;
        ImmutableList immutableList = B6A.A0Z;
        C27231Cr4 c27231Cr4 = b6a.A07;
        if (c27231Cr4 != null) {
            GroupMembersSurface groupMembersSurface = c27231Cr4.A02;
            if (!C18N.A1X(C180958fI.A00((C180958fI) C273418w.A0D(groupMembersSurface.A03)), 36317470360875583L)) {
                groupMembersSurface.A08.Cfz(null, user.A0n, null, 3, -1L, false);
            } else {
                LiveData liveDataAU7 = ((E9N) C273418w.A0D(groupMembersSurface.A04)).AU7(groupMembersSurface.A05);
                liveDataAU7.observe(c27231Cr4.A00.getViewLifecycleOwner(), new C34563Gba(3, liveDataAU7, c27231Cr4.A01, user, groupMembersSurface));
            }
        }
    }

    @Override // p000X.InterfaceC164247lp
    public void CBT() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC164247lp
    public void CIP(User user) throws NumberFormatException {
        String str;
        B6A b6a = this.A00;
        ImmutableList immutableList = B6A.A0Z;
        CZR czr = b6a.A06;
        if (czr == null) {
            str = "groupMembersViewData";
        } else {
            ThreadKey threadKeyA01 = czr.A01();
            ImmutableMap immutableMapM424of = ImmutableMap.m424of((Object) "group_member_tab_type", (Object) ((CLX) B6A.A0Z.get(b6a.A00)).contactRowsType.name());
            C2N6.A07(immutableMapM424of, "metadata");
            ContextualProfileLoggingData contextualProfileLoggingData = new ContextualProfileLoggingData(threadKeyA01, immutableMapM424of, "thread_setting_member_list", "user_list_item", false);
            C8VI c8vi = (C8VI) C273418w.A0D(b6a.A0R);
            FbUserSession fbUserSession = b6a.A02;
            if (fbUserSession != null) {
                C8VI.A00(b6a.getContext(), b6a.getParentFragmentManager(), fbUserSession, null, this.A01.A0c, threadKeyA01, c8vi, user, null, contextualProfileLoggingData, true);
                return;
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
