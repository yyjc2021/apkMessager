package com.facebook.messaging.communitymessaging.pages.noparticipation.bottomsheet.activity;

import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.communitymessaging.pages.noparticipation.bottomsheet.dialog.PagesCommunityMessagingNoParticipationBottomSheetDialogFragment;
import p000X.AbstractC165597oP;
import p000X.C46442M1g;

/* loaded from: classes6.dex */
public final class PagesCommunityMessagingNoParticipationBottomSheetActivity extends FbFragmentActivity {
    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        overridePendingTransition(0, 0);
        PagesCommunityMessagingNoParticipationBottomSheetDialogFragment pagesCommunityMessagingNoParticipationBottomSheetDialogFragment = new PagesCommunityMessagingNoParticipationBottomSheetDialogFragment();
        pagesCommunityMessagingNoParticipationBottomSheetDialogFragment.A1K(new C46442M1g(this, 2));
        pagesCommunityMessagingNoParticipationBottomSheetDialogFragment.A0x(BH4(), AbstractC165597oP.A00(367));
    }
}
