package p000X;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import com.facebook.orca.R;

/* renamed from: X.OAd */
/* loaded from: classes9.dex */
public final class RunnableC50039OAd implements Runnable {
    public static final String __redex_internal_original_name = "ReportExtensionController$handleReportResult$1";
    public final /* synthetic */ C45175LUt A00;
    public final /* synthetic */ boolean A01;

    public RunnableC50039OAd(C45175LUt c45175LUt, boolean z) {
        this.A00 = c45175LUt;
        this.A01 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        C45175LUt c45175LUt = this.A00;
        ProgressDialog progressDialog = c45175LUt.A00;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        c45175LUt.A00 = null;
        if (this.A01 || (context = c45175LUt.mContext) == null) {
            return;
        }
        new AlertDialog.Builder(context).setTitle(R.string._name_removed__res_0x7f140058).setMessage(R.string._name_removed__res_0x7f140057).setPositiveButton(R.string._name_removed__res_0x7f140065, (DialogInterface.OnClickListener) null).show();
    }
}
