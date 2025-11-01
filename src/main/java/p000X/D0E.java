package p000X;

import android.os.Bundle;
import com.facebook.messaging.communitymessaging.plugins.takedowns.bottomsheet.ChatTakedownBottomSheetDialogFragment;
import com.facebook.messaging.communitymessaging.plugins.takedowns.bottomsheet.ChatTakedownBottomSheetModel;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class D0E {
    public static final void A00(C0X0 c0x0, ThreadSummary threadSummary) {
        C24750yX.A0G(c0x0, 1);
        boolean z = threadSummary.A2W;
        String strA0g = C18O.A0g(threadSummary.A0i);
        C2N6.A07(strA0g, "threadId");
        String strA10 = AbstractC22362AkN.A10(threadSummary);
        String strA0y = AbstractC22353AkE.A0y(threadSummary);
        ChatTakedownBottomSheetModel chatTakedownBottomSheetModel = new ChatTakedownBottomSheetModel();
        chatTakedownBottomSheetModel.A00 = strA10;
        chatTakedownBottomSheetModel.A01 = null;
        chatTakedownBottomSheetModel.A02 = strA0y;
        chatTakedownBottomSheetModel.A05 = z;
        C2N6.A07(strA0g, "threadId");
        chatTakedownBottomSheetModel.A03 = strA0g;
        chatTakedownBottomSheetModel.A04 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (c0x0.A1S()) {
            return;
        }
        CHG chg = MigBottomSheetDialogFragment.A00;
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("ChatTakedownBottomSheetModel", chatTakedownBottomSheetModel);
        ChatTakedownBottomSheetDialogFragment chatTakedownBottomSheetDialogFragment = new ChatTakedownBottomSheetDialogFragment();
        chatTakedownBottomSheetDialogFragment.setArguments(bundleA0G);
        chatTakedownBottomSheetDialogFragment.A0x(c0x0, "ChatTakedownBottomSheetDialogFragment");
    }
}
