package p000X;

import android.app.Activity;
import android.content.Context;

/* renamed from: X.FqB, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33472FqB {
    public static final void A00(Context context, C31727ErS c31727ErS) {
        Activity activity;
        if (context == null || c31727ErS == null) {
            return;
        }
        if ((context instanceof Activity) && (activity = (Activity) context) != null && activity.isFinishing()) {
            return;
        }
        C23061AwO c23061AwOA0b = AbstractC165637oT.A0b(context);
        c23061AwOA0b.A0P(c31727ErS.A01);
        c23061AwOA0b.A0J(c31727ErS.A00);
        c23061AwOA0b.A0A(GUO.A00);
        c23061AwOA0b.A03();
    }
}
