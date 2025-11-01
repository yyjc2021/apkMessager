package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.messaging.friending.immersiveprofile.fragment.ImmersiveProfileBottomSheetFragment;
import com.facebook.messaging.messagepermissions.plugins.logging.MessagePermissionsLifecycleLogger;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.DLv */
/* loaded from: classes6.dex */
public final class C28101DLv implements InterfaceC36287HMn {

    /* renamed from: $t */
    public final int f1243$t;
    public final Object A00;

    public C28101DLv(Object obj, int i) {
        this.f1243$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC36287HMn
    public final void CQJ(ThreadSummary threadSummary) {
        C28103DLz c28103DLz;
        Capabilities capabilities;
        switch (this.f1243$t) {
            case 0:
                Da1 da1 = (Da1) this.A00;
                FbUserSession fbUserSession = da1.A01;
                if (!AbstractC171517zU.A02(fbUserSession, threadSummary)) {
                    AbstractC140736iB.A00(da1.A00, fbUserSession, threadSummary);
                    AbstractC171637zj.A01(fbUserSession, da1.A02, null, 1087);
                    return;
                }
                Long lA12 = null;
                if (threadSummary != null) {
                    Long l = threadSummary.A1Y;
                    if (l != null) {
                        lA12 = l;
                    } else {
                        ThreadKey threadKey = threadSummary.A0i;
                        if (threadKey != null) {
                            lA12 = AbstractC165607oQ.A12(threadKey);
                        }
                    }
                }
                AbstractC171517zU.A01(da1.A00, fbUserSession, String.valueOf(lA12), new C22532AnB(24, threadSummary, da1));
                return;
            case 1:
                C28433DaQ c28433DaQ = (C28433DaQ) this.A00;
                FbUserSession fbUserSession2 = c28433DaQ.A01;
                InterstitialTriggerContext interstitialTriggerContextA00 = AbstractC140736iB.A00(c28433DaQ.A00, fbUserSession2, threadSummary);
                AbstractC171637zj.A01(fbUserSession2, c28433DaQ.A02, null, 26);
                C0X0 c0x0BjJ = c28433DaQ.A03.BjJ();
                if (c0x0BjJ != null) {
                    AbstractC22358AkJ.A10().execute(new RunnableC28872Di9(c0x0BjJ, new InterstitialTrigger(26, (String) null), interstitialTriggerContextA00, C273518x.A00(68137), c28433DaQ));
                    return;
                }
                return;
            case 2:
                if (threadSummary != null) {
                    BVL bvl = new BVL();
                    bvl.A00 = threadSummary;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c28103DLz = bvl;
                } else {
                    c28103DLz = C28103DLz.A00;
                }
                while (!AbstractC22355AkG.A1a(c28103DLz, (C0WC) this.A00)) {
                }
                return;
            case 3:
                if (threadSummary != null) {
                    ImmersiveProfileBottomSheetFragment immersiveProfileBottomSheetFragment = (ImmersiveProfileBottomSheetFragment) this.A00;
                    CHG chg = MigBottomSheetDialogFragment.A00;
                    if (immersiveProfileBottomSheetFragment.A03 != null) {
                        long jGenerateNewFlowId = immersiveProfileBottomSheetFragment.A08.generateNewFlowId(57147394);
                        C0M4 c0m4 = immersiveProfileBottomSheetFragment.A07.A00;
                        ((C134876Uj) c0m4.get()).A00 = new C28226DQy();
                        C134876Uj c134876Uj = (C134876Uj) c0m4.get();
                        FbUserSession fbUserSession3 = immersiveProfileBottomSheetFragment.fbUserSession;
                        Context contextRequireContext = immersiveProfileBottomSheetFragment.requireContext();
                        User user = immersiveProfileBottomSheetFragment.A03;
                        if (user == null) {
                            C24750yX.A0O("user");
                            throw C0RU.createAndThrow();
                        }
                        c134876Uj.A00(contextRequireContext, fbUserSession3, threadSummary, user, jGenerateNewFlowId);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                AbstractC26359CcB.A00(AbstractC44921yC.A00((View) this.A00), threadSummary, 0L, true);
                return;
            case 5:
                if (threadSummary == null || (capabilities = threadSummary.A13) == null || !capabilities.A00(267)) {
                    return;
                }
                MessagePermissionsLifecycleLogger messagePermissionsLifecycleLogger = (MessagePermissionsLifecycleLogger) this.A00;
                DAO dao = (DAO) C273418w.A0D(messagePermissionsLifecycleLogger.A02);
                String strValueOf = String.valueOf(threadSummary.A1Y);
                ThreadKey threadKey2 = messagePermissionsLifecycleLogger.A04;
                C62112rg c62112rgA01 = DAO.A01(dao);
                if (c62112rgA01.isSampled()) {
                    c62112rgA01.A0I("view_name");
                    c62112rgA01.A0H("action_type");
                    DAO.A03(AbstractC22361AkM.A0A(c62112rgA01, threadKey2, "THREAD_DETAILS_MESSAGE_PERMISSION"), c62112rgA01, threadKey2, strValueOf);
                    AbstractC22360AkL.A16(c62112rgA01, threadKey2 != null && threadKey2.A15());
                    return;
                }
                return;
            default:
                if (threadSummary != null) {
                    ((Function1) this.A00).invoke(String.valueOf(threadSummary.A1Y));
                    return;
                }
                return;
        }
    }
}
