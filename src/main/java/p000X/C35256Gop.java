package p000X;

import android.content.Context;
import com.facebook.messaging.publicchats.join.ChannelNotificationGroupInviteFragment;

/* renamed from: X.Gop */
/* loaded from: classes7.dex */
public final class C35256Gop implements HQ9 {
    public final /* synthetic */ ChannelNotificationGroupInviteFragment A00;

    public C35256Gop(ChannelNotificationGroupInviteFragment channelNotificationGroupInviteFragment) {
        this.A00 = channelNotificationGroupInviteFragment;
    }

    @Override // p000X.HQ9
    public void Bvr() {
        ChannelNotificationGroupInviteFragment channelNotificationGroupInviteFragment = this.A00;
        C0K8[] c0k8Arr = ChannelNotificationGroupInviteFragment.A07;
        C273418w.A0G(channelNotificationGroupInviteFragment.A04);
        C34386GLc.A00(channelNotificationGroupInviteFragment.fbUserSession);
        channelNotificationGroupInviteFragment.A10();
    }

    @Override // p000X.HQ9
    public void CAj(String str) {
        ChannelNotificationGroupInviteFragment channelNotificationGroupInviteFragment = this.A00;
        C0K8[] c0k8Arr = ChannelNotificationGroupInviteFragment.A07;
        ((C118315hS) C273418w.A0D(channelNotificationGroupInviteFragment.A02)).A0C(CO7.A08, channelNotificationGroupInviteFragment.fbUserSession, Long.valueOf(ChannelNotificationGroupInviteFragment.A06(channelNotificationGroupInviteFragment)), ChannelNotificationGroupInviteFragment.A0B(channelNotificationGroupInviteFragment), null);
        C273418w.A0G(channelNotificationGroupInviteFragment.A04);
        C34386GLc.A01(channelNotificationGroupInviteFragment.fbUserSession);
        channelNotificationGroupInviteFragment.A1f();
        channelNotificationGroupInviteFragment.A1i(str, ChannelNotificationGroupInviteFragment.A0B(channelNotificationGroupInviteFragment), new C22404Al4(channelNotificationGroupInviteFragment, 26), new C22404Al4(channelNotificationGroupInviteFragment, 27));
    }

    @Override // p000X.HQ9
    public void CPR(Context context) {
        ChannelNotificationGroupInviteFragment.A0C(context, this.A00);
    }
}
