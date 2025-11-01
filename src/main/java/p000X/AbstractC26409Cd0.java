package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Cd0, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26409Cd0 {
    public static final void A00(View view, View view2, C22614AoY c22614AoY, MigColorScheme migColorScheme) {
        C93834aM c93834aM;
        int i;
        AbstractC93764aE.A13(view, c22614AoY, migColorScheme);
        Context contextA0B = AbstractC93734aB.A0B(view);
        C271918d c271918dA0J = AbstractC22352AkD.A0J(contextA0B, 67082);
        C1CQ c1cq = c22614AoY.A01;
        if (c1cq == C1CQ.CAN_REQUEST) {
            c93834aM = (C93834aM) c271918dA0J.get();
            i = 2132022893;
        } else {
            if (c1cq != C1CQ.OUTGOING_REQUEST) {
                return;
            }
            c93834aM = (C93834aM) c271918dA0J.get();
            i = 2132022880;
        }
        c93834aM.A02(view, view2, migColorScheme, C18N.A0t(contextA0B, i), -1);
    }
}
