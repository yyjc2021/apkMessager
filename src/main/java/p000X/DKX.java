package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.messaging.avatar.mimicry.p025ui.AvatarMimicryFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes6.dex */
public final class DKX implements E7I {
    public final /* synthetic */ AvatarMimicryFragment A00;

    public DKX(AvatarMimicryFragment avatarMimicryFragment) {
        this.A00 = avatarMimicryFragment;
    }

    @Override // p000X.E7I
    public final void Bqh() {
        ThreadKey threadKeyA0a;
        AvatarMimicryFragment avatarMimicryFragment = this.A00;
        Context context = avatarMimicryFragment.getContext();
        if (context != null) {
            C9ZC c9zcA06 = AvatarMimicryFragment.A06(avatarMimicryFragment);
            BWS bwsA0B = AvatarMimicryFragment.A0B(avatarMimicryFragment);
            Bundle bundle = avatarMimicryFragment.mArguments;
            if (bundle == null || (threadKeyA0a = AbstractC22352AkD.A0a(bundle, "ArgThreadKey")) == null) {
                threadKeyA0a = null;
            }
            AvatarMimicryFragment.A0D(c9zcA06, avatarMimicryFragment, threadKeyA0a, bwsA0B);
            AvatarMimicryFragment.A0C(context, avatarMimicryFragment);
            avatarMimicryFragment.A0z();
        }
    }
}
