package p000X;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.view.View;

/* renamed from: X.Fdw */
/* loaded from: classes7.dex */
public final class C32882Fdw {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;

    public final void A00(Context context, String str) {
        View viewFindViewById;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (activity.getWindow() == null || (viewFindViewById = activity.getWindow().getDecorView().findViewById(R.id.content)) == null) {
                return;
            }
            ((C93834aM) C273418w.A0D(this.A02)).A04(viewFindViewById, AbstractC165627oS.A0o(this.A01), str);
        }
    }
}
