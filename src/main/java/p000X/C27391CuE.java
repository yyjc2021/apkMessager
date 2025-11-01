package p000X;

import android.os.Bundle;
import com.facebook.messaging.communitymessaging.communitynickname.SetCommunityNicknameDialogFragment;

/* renamed from: X.CuE, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27391CuE {
    public final void A00(C0X0 c0x0, long j) {
        Bundle bundleA0C = AbstractC22356AkH.A0C(c0x0, 1);
        bundleA0C.putLong("arg_community_id", j);
        SetCommunityNicknameDialogFragment setCommunityNicknameDialogFragment = new SetCommunityNicknameDialogFragment();
        setCommunityNicknameDialogFragment.setArguments(bundleA0C);
        setCommunityNicknameDialogFragment.A0x(c0x0, "SetCommunityNicknameDialogFragment");
    }
}
