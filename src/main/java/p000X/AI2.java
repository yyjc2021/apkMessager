package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.aiplugins.subscriptions.dialog.AiSingleSubscriptionBottomSheetDialogFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes5.dex */
public final class AI2 implements InterfaceC22127AgD {
    public FbUserSession A00;
    public C273418w A01;
    public ThreadKey A02;
    public InterfaceC90084Ig A03;

    @Override // p000X.InterfaceC22127AgD
    public void CEn(C41681s6 c41681s6, C6BA c6ba, C209489xe c209489xe, InterfaceC21908AcS interfaceC21908AcS) {
        InterfaceC164647mX interfaceC164647mXA0f = AbstractC165617oR.A0f(interfaceC21908AcS, 2);
        Long lA03 = C6EI.A03(interfaceC164647mXA0f);
        if (lA03 != null) {
            long jLongValue = lA03.longValue();
            C0X0 c0x0BjJ = this.A03.BjJ();
            if (c0x0BjJ != null) {
                String strA05 = C6EI.A05(interfaceC164647mXA0f);
                CNW cnwA00 = C6EI.A00(interfaceC164647mXA0f);
                C81Z c81z = (C81Z) C273418w.A0D(this.A01);
                ThreadKey threadKey = this.A02;
                C24750yX.A0G(threadKey, 1);
                C2J8.A0I(cnwA00, threadKey, (C2J8) C273418w.A0D(c81z.A00), "manage_update", strA05, 0, 33);
                AiSingleSubscriptionBottomSheetDialogFragment.A03.A00(c0x0BjJ, threadKey.A0w(), jLongValue);
            }
        }
    }

    @Override // p000X.InterfaceC22127AgD
    public /* synthetic */ void CEq(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
    }
}
