package p000X;

import android.content.Context;
import android.view.View;
import com.google.android.material.snackbar.SnackbarContentLayout;
import redex.C$StoreFenceHelper;

/* renamed from: X.JFp */
/* loaded from: classes8.dex */
public abstract class AbstractC40470JFp {
    public static final C40986JaG A00(Context context, View view, CharSequence charSequence, int i) {
        C24750yX.A0G(charSequence, 2);
        if (context == null) {
            context = null;
        }
        C39319Imt c39319ImtA00 = C39319Imt.A00(context, view, charSequence, i);
        C24750yX.A0F(c39319ImtA00);
        ((SnackbarContentLayout) AbstractC36436HSr.A0N(c39319ImtA00.A0C)).A01.setText(charSequence);
        ((AbstractC41920Jrl) c39319ImtA00).A00 = i;
        C40986JaG c40986JaG = new C40986JaG();
        c40986JaG.A02 = c39319ImtA00;
        c40986JaG.A00 = AbstractC93734aB.A0B(c39319ImtA00.A0C);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c40986JaG;
    }
}
