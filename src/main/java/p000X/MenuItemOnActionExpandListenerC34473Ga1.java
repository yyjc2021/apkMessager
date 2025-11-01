package p000X;

import android.view.MenuItem;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.groups.invitelink.join.model.GroupInviteLinkData;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.InviteLinkShareIntentModel;

/* renamed from: X.Ga1, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class MenuItemOnActionExpandListenerC34473Ga1 implements MenuItem.OnActionExpandListener {
    public final /* synthetic */ EW4 A00;

    public MenuItemOnActionExpandListenerC34473Ga1(EW4 ew4) {
        this.A00 = ew4;
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public boolean onMenuItemActionCollapse(MenuItem menuItem) {
        EW4 ew4 = this.A00;
        EW4.A0B(ew4, true);
        ew4.A0H.A0J.A01();
        GQ0 gq0 = ew4.A0J;
        ECF.A0M(gq0.A03).A06(new HB8(gq0));
        return true;
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public boolean onMenuItemActionExpand(MenuItem menuItem) {
        GroupInviteLinkData groupInviteLinkData;
        FLX flx;
        EW4 ew4 = this.A00;
        MenuItem menuItem2 = ew4.A01;
        if (menuItem2 != null) {
            menuItem2.setVisible(false);
        }
        EW4.A0B(ew4, false);
        BroadcastFlowIntentModel broadcastFlowIntentModel = ew4.A0E;
        if (broadcastFlowIntentModel != null && (broadcastFlowIntentModel instanceof InviteLinkShareIntentModel) && ((flx = (groupInviteLinkData = ((InviteLinkShareIntentModel) broadcastFlowIntentModel).A00).A04) == FLX.A02 || flx == FLX.A03 || flx == FLX.A04)) {
            ((C22724AqU) AbstractC272018e.A05(83048)).A03(new CommunityMessagingLoggerModel(null, null, groupInviteLinkData.A07, groupInviteLinkData.A0D, null, null, "search_bar", "community_invite_sheet", null, groupInviteLinkData.A0F, null, null));
        }
        C35495GtK c35495GtK = ew4.A0H.A0J;
        c35495GtK.A05 = C18O.A0e();
        C34110G5w c34110G5w = c35495GtK.A04;
        c34110G5w.A09 = c35495GtK.A03;
        c34110G5w.A07 = EnumC32454FKw.UNSET;
        c34110G5w.A04.A0F("", true);
        C34110G5w.A00(EnumC32454FKw.NULL_STATE, c34110G5w);
        ((C32941FfZ) c35495GtK.A06.get()).A01 = -1;
        return true;
    }
}
