package p000X;

import android.media.CamcorderProfile;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class Q6L {
    public static List A00(int i) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int i2 = 0;
        do {
            if (CamcorderProfile.hasProfile(i, i2)) {
                C52752Psn c52752Psn = new C52752Psn();
                c52752Psn.A01 = i;
                c52752Psn.A00 = i2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0t.add(c52752Psn);
            }
            i2++;
        } while (i2 < 13);
        int i3 = 2000;
        do {
            if (CamcorderProfile.hasProfile(i, i3)) {
                C52752Psn c52752Psn2 = new C52752Psn();
                c52752Psn2.A01 = i;
                c52752Psn2.A00 = i3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0t.add(c52752Psn2);
            }
            i3++;
        } while (i3 < 2008);
        return Collections.unmodifiableList(arrayListA0t);
    }
}
