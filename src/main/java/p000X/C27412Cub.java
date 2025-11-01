package p000X;

import android.os.Bundle;
import com.facebook.messaging.publicchats.takedowns.bottomsheet.ChannelTakedownBottomSheetDialogFragment;
import com.facebook.messaging.publicchats.takedowns.bottomsheet.ChannelTakedownBottomSheetModel;

/* renamed from: X.Cub */
/* loaded from: classes6.dex */
public final class C27412Cub {
    public final void A00(C0X0 c0x0, ChannelTakedownBottomSheetModel channelTakedownBottomSheetModel) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("ChannelTakedownBottomSheetModel", channelTakedownBottomSheetModel);
        ChannelTakedownBottomSheetDialogFragment channelTakedownBottomSheetDialogFragment = new ChannelTakedownBottomSheetDialogFragment();
        channelTakedownBottomSheetDialogFragment.setArguments(bundleA0G);
        channelTakedownBottomSheetDialogFragment.A0x(c0x0, "ChannelTakedownBottomSheetDialogFragment");
    }
}
