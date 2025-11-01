package p000X;

import android.content.res.Resources;
import com.facebook.litho.LithoView;

/* renamed from: X.Ewm, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31982Ewm extends LithoView {
    public C273418w A00;
    public C273418w A01;

    public static final String A05(C31982Ewm c31982Ewm, int i) {
        Resources resources;
        int i2;
        if (i == 1) {
            resources = c31982Ewm.getResources();
            i2 = 2132032316;
        } else if (i == 2) {
            resources = c31982Ewm.getResources();
            i2 = 2132032328;
        } else {
            if (i != 3) {
                return null;
            }
            resources = c31982Ewm.getResources();
            i2 = 2132031973;
        }
        return resources.getString(i2);
    }
}
