package p000X;

import android.os.Bundle;
import com.facebook.messaging.publicchats.banuser.banuserconfirmation.BanUserConfirmationFragment;
import com.facebook.user.model.User;

/* renamed from: X.FmM, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33246FmM {
    public static final BanUserConfirmationFragment A00(User user, long j) {
        C24750yX.A0G(user, 0);
        BanUserConfirmationFragment banUserConfirmationFragment = new BanUserConfirmationFragment();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("user", user);
        bundleA0G.putLong("thread_id", j);
        banUserConfirmationFragment.setArguments(bundleA0G);
        return banUserConfirmationFragment;
    }
}
