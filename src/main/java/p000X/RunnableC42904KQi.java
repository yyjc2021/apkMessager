package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.orca.R;

/* renamed from: X.KQi, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC42904KQi implements Runnable {
    public static final String __redex_internal_original_name = "FullScreenModeToastMessageController$showSnackBar$1";
    public final /* synthetic */ C37802Hxj A00;

    public RunnableC42904KQi(C37802Hxj c37802Hxj) {
        this.A00 = c37802Hxj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        String string;
        C37802Hxj c37802Hxj = this.A00;
        View view2 = c37802Hxj.mRootView;
        if (view2 == null || !view2.hasWindowFocus() || c37802Hxj.A03 || (view = c37802Hxj.mRootView) == null) {
            return;
        }
        Context context = c37802Hxj.mContext;
        if (context == null || (string = context.getString(R.string._name_removed__res_0x7f1400c0)) == null) {
            string = "";
        }
        AbstractC40470JFp.A00(null, view, string, 0).A01();
        c37802Hxj.A03 = true;
        c37802Hxj.A02 = false;
        c37802Hxj.A01 = false;
    }
}
