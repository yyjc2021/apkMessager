package p000X;

import android.os.Bundle;
import com.facebook.messaging.communitymessaging.plugins.communitymessagingdisabling.communitymessagingdisablingbottomsheet.CommunityMessagingDisablingBottomSheetDialogFragment;

/* renamed from: X.D3y, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27782D3y {
    public static final C27782D3y A00 = new C27782D3y();

    public final void A00(C0X0 c0x0, C27114Cp6 c27114Cp6, C26335Cbm c26335Cbm, long j, long j2) {
        AbstractC93754aD.A1L(c26335Cbm, c0x0);
        String strValueOf = String.valueOf(j);
        String strValueOf2 = String.valueOf(j2);
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("COMMUNITY_ID", strValueOf);
        bundleA0G.putString("GROUP_ID", strValueOf2);
        bundleA0G.putString("DISABLE_DATE", null);
        CommunityMessagingDisablingBottomSheetDialogFragment communityMessagingDisablingBottomSheetDialogFragment = new CommunityMessagingDisablingBottomSheetDialogFragment();
        communityMessagingDisablingBottomSheetDialogFragment.setArguments(bundleA0G);
        if (C0A8.A01(c0x0)) {
            communityMessagingDisablingBottomSheetDialogFragment.A0x(c0x0, "CommunityMessagingDisablingBottomSheetDialogFragment");
        }
        if (c27114Cp6 != null) {
            communityMessagingDisablingBottomSheetDialogFragment.A00 = c27114Cp6;
        }
    }
}
