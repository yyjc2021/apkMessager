package p000X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threads.ThreadSummary;

/* loaded from: classes6.dex */
public final class DGG implements Observer {
    public final /* synthetic */ LiveData A00;
    public final /* synthetic */ B4O A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ boolean A04;

    public DGG(LiveData liveData, B4O b4o, String str, String str2, boolean z) {
        this.A01 = b4o;
        this.A04 = z;
        this.A02 = str;
        this.A03 = str2;
        this.A00 = liveData;
    }

    @Override // androidx.lifecycle.Observer
    public /* bridge */ /* synthetic */ void onChanged(Object obj) {
        ThreadSummary threadSummaryA0j = AbstractC22358AkJ.A0j(obj);
        if (threadSummaryA0j != null) {
            B4O b4o = this.A01;
            C0X0 c0x0A09 = AbstractC22352AkD.A09(b4o);
            boolean z = this.A04;
            String str = this.A02;
            AbstractC26414Cd5.A00(c0x0A09, threadSummaryA0j, this.A03, str, "community_invite_link_sheet", B4O.A02(b4o, str, z));
            AbstractC165627oS.A0a().A03(new CommunityMessagingLoggerModel(null, null, str, null, null, null, null, "invite_link_settings", "view_qr_code", "channel_list_menu", null, null));
            this.A00.removeObserver(this);
        }
    }
}
