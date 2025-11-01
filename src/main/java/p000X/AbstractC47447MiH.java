package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.bloks.messenger.activity.MSGBloksActivity;

/* renamed from: X.MiH, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47447MiH {
    public static Intent A00(Context context, NH1 nh1) {
        C24750yX.A0G(nh1, 2);
        Intent intentA0E = C18N.A0E(context, MSGBloksActivity.class);
        intentA0E.putExtra("target_fragment", 3);
        intentA0E.putExtra("screen_id", "unspecified_screen_id");
        intentA0E.putExtra("new_full_screen_activity", true);
        intentA0E.putExtra("initial_keyboard_mode", AbstractC48468N6i.A01(nh1.A0K));
        if (nh1.A0P) {
            intentA0E.putExtra(AnonymousClass000.A00(21), true);
        }
        return intentA0E;
    }
}
