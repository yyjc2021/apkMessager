package p000X;

import com.facebook.orca.notify.mute.MuteNotificationsDialogFragment;

/* loaded from: classes7.dex */
public final class GoB implements HNM {
    public final /* synthetic */ MuteNotificationsDialogFragment A00;

    public GoB(MuteNotificationsDialogFragment muteNotificationsDialogFragment) {
        this.A00 = muteNotificationsDialogFragment;
    }

    @Override // p000X.HNM
    public void Bku(int i) {
        this.A00.A00 = i;
    }
}
