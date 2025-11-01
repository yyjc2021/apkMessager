package p000X;

import android.app.ProgressDialog;
import android.content.Context;
import com.facebook.orca.R;

/* loaded from: classes9.dex */
public final class O7T implements Runnable {
    public static final String __redex_internal_original_name = "ReportExtensionController$handleReportStart$1";
    public final /* synthetic */ C45175LUt A00;

    public O7T(C45175LUt c45175LUt) {
        this.A00 = c45175LUt;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        C45175LUt c45175LUt = this.A00;
        if (c45175LUt.A00 != null || (context = c45175LUt.mContext) == null) {
            return;
        }
        c45175LUt.A00 = ProgressDialog.show(context, null, context.getString(R.string._name_removed__res_0x7f140066), false, true);
    }
}
