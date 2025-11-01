package p000X;

import com.facebook.messaging.publicchats.join.ChannelNotificationGroupInviteFragment;

/* loaded from: classes7.dex */
public final /* synthetic */ class HH0 implements InterfaceC09210Jk, InterfaceC36278HMe {
    public final /* synthetic */ ChannelNotificationGroupInviteFragment A00;

    public HH0(ChannelNotificationGroupInviteFragment channelNotificationGroupInviteFragment) {
        this.A00 = channelNotificationGroupInviteFragment;
    }

    @Override // p000X.InterfaceC36278HMe
    public final void Buc() {
        ChannelNotificationGroupInviteFragment channelNotificationGroupInviteFragment = this.A00;
        C0K8[] c0k8Arr = ChannelNotificationGroupInviteFragment.A07;
        C273418w.A0G(channelNotificationGroupInviteFragment.A04);
        C34386GLc.A00(channelNotificationGroupInviteFragment.fbUserSession);
        C273418w.A0G(channelNotificationGroupInviteFragment.A05);
        C30185ECc.A0D(channelNotificationGroupInviteFragment);
        channelNotificationGroupInviteFragment.A10();
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof InterfaceC36278HMe) && (obj instanceof InterfaceC09210Jk)) {
            return AbstractC22358AkJ.A1b(obj, getFunctionDelegate());
        }
        return false;
    }

    @Override // p000X.InterfaceC09210Jk
    public final C0RO getFunctionDelegate() {
        return new C0L1(0, this.A00, ChannelNotificationGroupInviteFragment.class, "onPublicChatsBottomSheetCloseButtonClicked", "onPublicChatsBottomSheetCloseButtonClicked()V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
