package p000X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.publicchats.join.jointointeract.ChannelJoinToInteractBottomSheetFragment;

/* renamed from: X.7aL */
/* loaded from: classes4.dex */
public final class C157627aL {
    public static final void A00(C0X0 c0x0, ThreadKey threadKey, String str) {
        C24750yX.A0G(str, 2);
        Fragment fragmentA0a = c0x0.A0a("ChannelJoinToInteractBottomSheetFragment");
        if (fragmentA0a instanceof AbstractC48312Ay) {
            ((C09Z) fragmentA0a).A10();
        }
        ChannelJoinToInteractBottomSheetFragment channelJoinToInteractBottomSheetFragment = new ChannelJoinToInteractBottomSheetFragment();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putLong("arg_thread_key_fbid", threadKey.A04);
        bundleA0G.putString("arg_thread_entrypoint", str);
        channelJoinToInteractBottomSheetFragment.setArguments(bundleA0G);
        if (c0x0.A1S() || c0x0.A0B) {
            return;
        }
        channelJoinToInteractBottomSheetFragment.A0x(c0x0, "ChannelJoinToInteractBottomSheetFragment");
    }
}
