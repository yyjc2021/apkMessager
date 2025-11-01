package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.plugins.composerblock.hintcard.ComposerBlockHintCardImplementation;
import com.facebook.user.model.User;

/* renamed from: X.ACq */
/* loaded from: classes5.dex */
public final class C21209ACq implements InterfaceC30122E9i {

    /* renamed from: $t */
    public final int f775$t;
    public final Object A00;

    public C21209ACq(Object obj, int i) {
        this.f775$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x003c  */
    @Override // p000X.InterfaceC30122E9i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void C7A(C1CQ c1cq) {
        C41681s6 c41681s6;
        C52122Sr c52122SrA0S;
        String str;
        ComposerBlockHintCardImplementation composerBlockHintCardImplementation;
        int i;
        String string;
        ThreadSummary threadSummary;
        ThreadKey threadKey;
        String str2;
        switch (this.f775$t) {
            case 0:
                C24750yX.A0G(c1cq, 0);
                c41681s6 = (C41681s6) this.A00;
                if (c41681s6.A02 != null) {
                    c52122SrA0S = AbstractC165627oS.A0W(c1cq, 0);
                    str = "updateState:ContextBannerButtonComponent.updateFriendshipStatusState";
                    c41681s6.A0S(c52122SrA0S, str);
                    break;
                }
                break;
            case 1:
                c41681s6 = (C41681s6) this.A00;
                if (c41681s6.A02 != null) {
                    c52122SrA0S = AbstractC22360AkL.A0S(c1cq);
                    str = "updateState:ProfileActionBarComponent.updateFriendshipStatusState";
                    c41681s6.A0S(c52122SrA0S, str);
                    break;
                }
                break;
            case 2:
                composerBlockHintCardImplementation = (ComposerBlockHintCardImplementation) this.A00;
                i = 25;
                A0U a0u = (A0U) C273418w.A0D(composerBlockHintCardImplementation.A03);
                User user = composerBlockHintCardImplementation.A05;
                string = null;
                EnumC198489Zf enumC198489ZfA00 = AbstractC210319zi.A00(user != null ? user.A0e : null);
                Long lA0c = (user == null || (str2 = user.A17) == null) ? null : C18O.A0c(str2);
                threadSummary = composerBlockHintCardImplementation.A04;
                if (threadSummary != null && (threadKey = threadSummary.A0i) != null) {
                    string = threadKey.toString();
                }
                A0U.A00(enumC198489ZfA00, a0u, lA0c, string, "messenger_direct_thread_details", i);
                break;
            case 3:
                C24750yX.A0G(c1cq, 0);
                if (c1cq == C1CQ.ARE_FRIENDS) {
                    composerBlockHintCardImplementation = (ComposerBlockHintCardImplementation) this.A00;
                    i = 19;
                } else if (c1cq == C1CQ.CAN_REQUEST) {
                    composerBlockHintCardImplementation = (ComposerBlockHintCardImplementation) this.A00;
                    i = 20;
                }
                A0U a0u2 = (A0U) C273418w.A0D(composerBlockHintCardImplementation.A03);
                User user2 = composerBlockHintCardImplementation.A05;
                string = null;
                EnumC198489Zf enumC198489ZfA002 = AbstractC210319zi.A00(user2 != null ? user2.A0e : null);
                if (user2 == null) {
                    break;
                }
                threadSummary = composerBlockHintCardImplementation.A04;
                if (threadSummary != null) {
                    string = threadKey.toString();
                    break;
                }
                A0U.A00(enumC198489ZfA002, a0u2, lA0c, string, "messenger_direct_thread_details", i);
                break;
            default:
                composerBlockHintCardImplementation = (ComposerBlockHintCardImplementation) this.A00;
                i = 24;
                A0U a0u22 = (A0U) C273418w.A0D(composerBlockHintCardImplementation.A03);
                User user22 = composerBlockHintCardImplementation.A05;
                string = null;
                EnumC198489Zf enumC198489ZfA0022 = AbstractC210319zi.A00(user22 != null ? user22.A0e : null);
                if (user22 == null) {
                }
                threadSummary = composerBlockHintCardImplementation.A04;
                if (threadSummary != null) {
                }
                A0U.A00(enumC198489ZfA0022, a0u22, lA0c, string, "messenger_direct_thread_details", i);
                break;
        }
    }

    @Override // p000X.InterfaceC30122E9i
    public /* synthetic */ void CcV(boolean z) {
    }
}
