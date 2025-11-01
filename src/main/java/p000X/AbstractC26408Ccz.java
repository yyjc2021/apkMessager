package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Ccz, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26408Ccz {
    public static final void A00(View view, MigColorScheme migColorScheme, C1CQ c1cq) {
        int i;
        C24750yX.A0G(migColorScheme, 2);
        Context contextA0B = AbstractC93734aB.A0B(view);
        C93834aM c93834aM = (C93834aM) AbstractC272018e.A07(contextA0B, 67082);
        int iOrdinal = c1cq.ordinal();
        if (iOrdinal == 2) {
            i = 2132017751;
        } else if (iOrdinal != 5) {
            return;
        } else {
            i = 2132021563;
        }
        c93834aM.A02(view, null, migColorScheme, C18N.A0t(contextA0B, i), -1);
    }
}
