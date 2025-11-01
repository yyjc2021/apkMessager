package p000X;

import android.app.Activity;
import android.content.Context;
import android.widget.Toast;

/* loaded from: classes9.dex */
public final class OEF implements Runnable {
    public static final String __redex_internal_original_name = "ToastThreadUtil$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C46939MXd A01;
    public final /* synthetic */ String A02;

    public OEF(C46939MXd c46939MXd, String str, int i) {
        this.A01 = c46939MXd;
        this.A02 = str;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        C46939MXd c46939MXd = this.A01;
        Context context = c46939MXd.A00;
        if (context != null) {
            if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
                return;
            }
            Toast toastMakeText = Toast.makeText(context.getApplicationContext(), this.A02, this.A00);
            c46939MXd.A02 = toastMakeText;
            toastMakeText.show();
        }
    }
}
