package p000X;

import android.view.MenuItem;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.plugins.channellist.channelcreationprominentmenu.ChannelCreationProminentMenuItemImplementation;

/* renamed from: X.DFq, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27943DFq implements InterfaceC44202Ksk {
    public final /* synthetic */ long A00;
    public final /* synthetic */ C27553CxM A01;
    public final /* synthetic */ ChannelCreationProminentMenuItemImplementation A02;
    public final /* synthetic */ String A03;

    public C27943DFq(C27553CxM c27553CxM, ChannelCreationProminentMenuItemImplementation channelCreationProminentMenuItemImplementation, String str, long j) {
        this.A02 = channelCreationProminentMenuItemImplementation;
        this.A00 = j;
        this.A03 = str;
        this.A01 = c27553CxM;
    }

    @Override // p000X.InterfaceC44202Ksk
    public final boolean onMenuItemClick(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == 1) {
            ChannelCreationProminentMenuItemImplementation channelCreationProminentMenuItemImplementation = this.A02;
            long j = this.A00;
            AbstractC22357AkI.A0S(channelCreationProminentMenuItemImplementation.A03).A03(new CommunityMessagingLoggerModel(null, null, String.valueOf(j), this.A03, null, null, "event_button", "creation_menu", "create_event_clicked", "channel_list", null, null));
            AbstractC272018e.A05(82562);
            D06.A00(channelCreationProminentMenuItemImplementation.A02, j);
            return true;
        }
        if (itemId == 2) {
            this.A01.A01(this.A02.A01);
            return true;
        }
        ChannelCreationProminentMenuItemImplementation channelCreationProminentMenuItemImplementation2 = this.A02;
        long j2 = this.A00;
        AbstractC22357AkI.A0S(channelCreationProminentMenuItemImplementation2.A03).A03(new CommunityMessagingLoggerModel(null, null, String.valueOf(j2), this.A03, null, null, "create_button", "creation_menu", "render_chat_creation_sheet", "channel_list", null, null));
        C27553CxM.A00(channelCreationProminentMenuItemImplementation2.A01, this.A01, false);
        return true;
    }
}
