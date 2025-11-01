package p000X;

import android.os.Bundle;
import com.facebook.messaging.wellbeing.selfremediation.restrict.nux.RestrictNuxFragment;
import com.facebook.user.model.User;

/* loaded from: classes6.dex */
public abstract class Cf8 {
    public static final RestrictNuxFragment A00(User user) {
        RestrictNuxFragment restrictNuxFragment = new RestrictNuxFragment();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("args_user", user);
        bundleA0G.putBoolean("args_link_to_privacy_settings", false);
        restrictNuxFragment.setArguments(bundleA0G);
        return restrictNuxFragment;
    }
}
