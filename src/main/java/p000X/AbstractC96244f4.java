package p000X;

import android.content.Context;
import com.facebook.stash.core.Stash;
import java.util.List;

/* renamed from: X.4f4 */
/* loaded from: classes4.dex */
public abstract class AbstractC96244f4 {
    public static final C96514fa A00(Context context, C96224f2 c96224f2) {
        C24750yX.A0G(context, 0);
        C96254f5 c96254f5 = (C96254f5) C27791Ba.A00(context, 131349).A00.get();
        C5K5 c5k5 = c96254f5.A03;
        if (c5k5 != null) {
            QXV qxvA00 = QXV.A0H.A00(c96254f5.A00);
            if (qxvA00 != null) {
                qxvA00.A05 = c5k5;
                C52832PuB c52832PuB = c5k5.A00;
                if (c52832PuB != null) {
                    c52832PuB.A00.post(new RSM(qxvA00, c52832PuB));
                }
            }
        } else {
            List listA00 = C96254f5.A00(c96254f5);
            Stash stash = c96254f5.A01;
            if (stash != null) {
                C5K5 c5k52 = new C5K5(stash, c96254f5.A02, listA00);
                c96254f5.A03 = c5k52;
                QXV qxvA002 = QXV.A0H.A00(c96254f5.A00);
                if (qxvA002 != null) {
                    qxvA002.A05 = c5k52;
                    C52832PuB c52832PuB2 = c5k52.A00;
                    if (c52832PuB2 != null) {
                        c52832PuB2.A00.post(new RSM(qxvA002, c52832PuB2));
                    }
                }
                c5k5 = c96254f5.A03;
            } else {
                c5k5 = null;
            }
        }
        return new C96514fa(c96224f2, c5k5);
    }
}
