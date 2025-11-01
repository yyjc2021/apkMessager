package p000X;

import com.facebook.messaging.aibot.memory.ManageAiMemoryBottomSheetFragment;

/* renamed from: X.Cah, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26272Cah {
    public static final void A00(C0X0 c0x0, String str) {
        C18O.A1K(str, 0, c0x0);
        ManageAiMemoryBottomSheetFragment manageAiMemoryBottomSheetFragment = new ManageAiMemoryBottomSheetFragment();
        AbstractC22362AkN.A1A(manageAiMemoryBottomSheetFragment, "finishActivityOnDismiss", false, C18N.A17("modifiedMemoriesData", str));
        manageAiMemoryBottomSheetFragment.A0x(c0x0, "ManageAiMemoryBottomSheetFragment");
    }
}
