package p000X;

import com.facebook.messaging.business.plugins.suggestedreply.control.UserSuggestedReplyPrefetchAppJob;

/* loaded from: classes8.dex */
public final class KBG implements InterfaceC44266Ktn {
    public final /* synthetic */ UserSuggestedReplyPrefetchAppJob A00;

    public KBG(UserSuggestedReplyPrefetchAppJob userSuggestedReplyPrefetchAppJob) {
        this.A00 = userSuggestedReplyPrefetchAppJob;
    }

    @Override // p000X.InterfaceC44266Ktn
    public void C5R(long j, boolean z) {
        C0M4 c0m4 = this.A00.A00;
        C0M4 c0m42 = ((C41736Jmh) c0m4.get()).A00;
        boolean zAc7 = C18N.A0Q(c0m42).Ac7(C41736Jmh.A01, false);
        long jA06 = C18O.A06(C18N.A0Q(c0m42), C41736Jmh.A02);
        if (zAc7 == z && jA06 == j) {
            return;
        }
        ((C41736Jmh) c0m4.get()).A01(z, j);
    }
}
