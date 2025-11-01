package p000X;

import android.os.Bundle;
import com.facebook.messaging.graph.usercontrols.hidecontact.confirmationview.nux.HideContactNuxFragment;
import com.facebook.user.model.User;

/* renamed from: X.Cd4, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26413Cd4 {
    public static final HideContactNuxFragment A00(C2w4 c2w4, User user, String str, int i) {
        HideContactNuxFragment hideContactNuxFragment = new HideContactNuxFragment();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("args_user", user);
        bundleA0G.putInt("args_active_now_position", i);
        bundleA0G.putSerializable("args_presence_type", c2w4);
        bundleA0G.putSerializable("args_entry_point", str);
        hideContactNuxFragment.setArguments(bundleA0G);
        return hideContactNuxFragment;
    }
}
