package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.friending.bottomsheet.FriendRequestReportBlockBottomSheetFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.user.model.UserKey;

/* loaded from: classes6.dex */
public final class DRF implements UBW {

    /* renamed from: $t */
    public final int f1282$t;
    public final Object A00;
    public final String A01;

    public DRF(String str, Object obj, int i) {
        this.f1282$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    @Override // p000X.UBW
    public final void onClick(View view) {
        switch (this.f1282$t) {
            case 0:
                ((C24829Bm6) this.A00).A0C.invoke(this.A01);
                return;
            case 1:
                FriendRequestReportBlockBottomSheetFragment friendRequestReportBlockBottomSheetFragment = (FriendRequestReportBlockBottomSheetFragment) this.A00;
                String str = this.A01;
                CHG chg = MigBottomSheetDialogFragment.A00;
                UserKey userKeyA0a = C18N.A0a(str);
                C51S c51s = (C51S) AbstractC22356AkH.A0l(friendRequestReportBlockBottomSheetFragment, 65901);
                C24750yX.A0F(userKeyA0a);
                C24750yX.A0G(userKeyA0a, 0);
                ThreadKey threadKeyA00 = C51S.A00(c51s, userKeyA0a);
                if (threadKeyA00 != null) {
                    C2MQ c2mq = new C2MQ();
                    c2mq.A0i = threadKeyA00;
                    c2mq.A0c = EnumC28011By.A0M;
                    ThreadSummary threadSummary = new ThreadSummary(c2mq);
                    HRJ hrj = (HRJ) AbstractC165617oR.A0l(friendRequestReportBlockBottomSheetFragment, 65696);
                    FbUserSession fbUserSession = friendRequestReportBlockBottomSheetFragment.fbUserSession;
                    C0X0 parentFragmentManager = friendRequestReportBlockBottomSheetFragment.getParentFragmentManager();
                    C24750yX.A0G(fbUserSession, 0);
                    ((C135276Vx) hrj).D9t(parentFragmentManager, fbUserSession, threadKeyA00, threadSummary, EnumC113315Th.A0M);
                    friendRequestReportBlockBottomSheetFragment.A01.A01(EnumC81693qi.A1V, C18O.A0c(str));
                }
                friendRequestReportBlockBottomSheetFragment.A0z();
                return;
            case 2:
                C24523BhA c24523BhA = (C24523BhA) this.A00;
                EAG eag = c24523BhA.A01;
                BQI bqi = c24523BhA.A02;
                eag.CNB(bqi.A01, this.A01, bqi.A00, bqi.A02);
                return;
            default:
                C24750yX.A0G(view, 0);
                Cn2 cn2 = (Cn2) this.A00;
                if (cn2 != null) {
                    String str2 = this.A01;
                    C24750yX.A0G(str2, 1);
                    C5Y c5y = cn2.A00.A01;
                    if (c5y == null) {
                        AbstractC165607oQ.A1C();
                        throw C0RU.createAndThrow();
                    }
                    Context contextA0B = AbstractC93734aB.A0B(view);
                    ((C32931FfM) AbstractC272018e.A07(contextA0B, 99153)).A00(contextA0B, c5y.A01, str2, true);
                    return;
                }
                return;
        }
    }
}
