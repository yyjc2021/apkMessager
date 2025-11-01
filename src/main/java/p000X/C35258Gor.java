package p000X;

import android.content.Context;
import com.facebook.messaging.publicchats.join.ChannelNotificationGroupInviteFragment;

/* renamed from: X.Gor */
/* loaded from: classes7.dex */
public final class C35258Gor implements HQA {
    public final /* synthetic */ ChannelNotificationGroupInviteFragment A00;

    public C35258Gor(ChannelNotificationGroupInviteFragment channelNotificationGroupInviteFragment) {
        this.A00 = channelNotificationGroupInviteFragment;
    }

    @Override // p000X.HQA
    public void Bvr() {
        ChannelNotificationGroupInviteFragment channelNotificationGroupInviteFragment = this.A00;
        C0K8[] c0k8Arr = ChannelNotificationGroupInviteFragment.A07;
        C273418w.A0G(channelNotificationGroupInviteFragment.A04);
        C34386GLc.A00(channelNotificationGroupInviteFragment.fbUserSession);
        C273418w.A0G(channelNotificationGroupInviteFragment.A05);
        C30185ECc.A0D(channelNotificationGroupInviteFragment);
        channelNotificationGroupInviteFragment.A10();
    }

    @Override // p000X.HQA
    public void CAj(String str) {
        ChannelNotificationGroupInviteFragment channelNotificationGroupInviteFragment = this.A00;
        C0K8[] c0k8Arr = ChannelNotificationGroupInviteFragment.A07;
        C273418w.A0G(channelNotificationGroupInviteFragment.A04);
        C34386GLc.A01(channelNotificationGroupInviteFragment.fbUserSession);
        ECJ.A17(channelNotificationGroupInviteFragment.A03, channelNotificationGroupInviteFragment);
        channelNotificationGroupInviteFragment.A1f();
        channelNotificationGroupInviteFragment.A1i(str, ChannelNotificationGroupInviteFragment.A0B(channelNotificationGroupInviteFragment), new C22404Al4(channelNotificationGroupInviteFragment, 26), new C22404Al4(channelNotificationGroupInviteFragment, 27));
    }

    @Override // p000X.HQA
    public void CPR(Context context) {
        ChannelNotificationGroupInviteFragment.A0C(context, this.A00);
    }
}
