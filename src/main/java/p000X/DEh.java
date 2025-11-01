package p000X;

import android.view.MenuItem;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.plugins.adminonboarding.adminsuggestedactions.CommunityIntroCardUnpinBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;

/* loaded from: classes6.dex */
public final class DEh implements MenuItem.OnMenuItemClickListener {
    public final /* synthetic */ C2H4 A00;
    public final /* synthetic */ C2JG A01;
    public final /* synthetic */ C22724AqU A02;
    public final /* synthetic */ C24669BjW A03;

    public DEh(C2H4 c2h4, C2JG c2jg, C22724AqU c22724AqU, C24669BjW c24669BjW) {
        this.A02 = c22724AqU;
        this.A03 = c24669BjW;
        this.A01 = c2jg;
        this.A00 = c2h4;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        C24750yX.A0G(menuItem, 0);
        C22724AqU c22724AqU = this.A02;
        c22724AqU.A03(new CommunityMessagingLoggerModel(null, null, null, null, null, null, null, "channel_list", "community_intro_card_unpin_tap", null, null, null));
        CHG chg = MigBottomSheetDialogFragment.A00;
        C2JG c2jg = this.A01;
        C24669BjW c24669BjW = this.A03;
        C27275Crn c27275Crn = new C27275Crn(this.A00, c2jg, c22724AqU, c24669BjW);
        CommunityIntroCardUnpinBottomSheetDialogFragment communityIntroCardUnpinBottomSheetDialogFragment = new CommunityIntroCardUnpinBottomSheetDialogFragment();
        communityIntroCardUnpinBottomSheetDialogFragment.A00 = c27275Crn;
        communityIntroCardUnpinBottomSheetDialogFragment.A0x(c24669BjW.A00, "CommunityIntroCardComponent");
        return true;
    }
}
