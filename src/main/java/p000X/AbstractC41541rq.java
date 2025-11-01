package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.orca.R;

/* renamed from: X.1rq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC41541rq {
    public static final int A00(Context context, Integer num) {
        C24750yX.A0I(context, num);
        boolean zA00 = AbstractC49292Ff.A00(context);
        switch (num.intValue()) {
            case 0:
                return zA00 ? R.anim._name_removed__res_0x7f01004e : R.anim._name_removed__res_0x7f01004d;
            case 1:
                return zA00 ? R.anim._name_removed__res_0x7f010050 : R.anim._name_removed__res_0x7f01004f;
            case 2:
                return zA00 ? R.anim._name_removed__res_0x7f01004a : R.anim._name_removed__res_0x7f010049;
            case 3:
                return zA00 ? R.anim._name_removed__res_0x7f01004c : R.anim._name_removed__res_0x7f01004b;
            case 4:
                return R.anim._name_removed__res_0x7f010047;
            case 5:
                return R.anim._name_removed__res_0x7f010048;
            case 6:
                return R.anim._name_removed__res_0x7f010045;
            default:
                return R.anim._name_removed__res_0x7f010046;
        }
    }

    public static final void A01(Activity activity, Intent intent) {
        if (intent != null) {
            if (intent.getBooleanExtra("postpone_navigation_animation", false)) {
                activity.postponeEnterTransition();
            }
            if (intent.getExtras() == null || !intent.hasExtra("activity_transition_animation_mode")) {
                return;
            }
            Bundle extras = intent.getExtras();
            int[] iArr = {0, 0};
            if (extras != null) {
                extras.getSerializable("activity_transition_animation_mode");
            }
            activity.overridePendingTransition(iArr[0], iArr[1]);
        }
    }
}
