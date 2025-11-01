package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.DRx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28251DRx implements S2B {
    public C41681s6 A00;
    public BQZ A01;
    public ThreadKey A02;

    @Override // p000X.S2B
    public void onClick(View view) throws NumberFormatException {
        C24750yX.A0G(view, 0);
        C22724AqU c22724AqUA0a = AbstractC165627oS.A0a();
        String strA0g = C18O.A0g(this.A02);
        long j = this.A01.A00;
        c22724AqUA0a.A03(new CommunityMessagingLoggerModel(null, null, null, null, strA0g, null, null, "event_list", "transition_to_fb_group", null, null, C18O.A0x("event_id", String.valueOf(j))));
        C140926iV c140926iVA0d = AbstractC22359AkK.A0d();
        Uri uriA00 = AbstractC26403Ccu.A00(Pi6.A02, "COMMUNITY_CHAT", j);
        Context context = this.A00.A0C;
        c140926iVA0d.A0M(context, uriA00, AbstractC165637oT.A0G(context), "CommunityMessagingEventItemClickListener.onClick");
    }
}
