package p000X;

import android.view.View;
import com.facebook.auth.login.p006ui.GenericLoginApprovalViewGroup;

/* loaded from: classes9.dex */
public final class O75 implements Runnable {
    public static final String __redex_internal_original_name = "GenericLoginApprovalViewGroup$3";
    public final /* synthetic */ GenericLoginApprovalViewGroup A00;

    public O75(GenericLoginApprovalViewGroup genericLoginApprovalViewGroup) {
        this.A00 = genericLoginApprovalViewGroup;
    }

    @Override // java.lang.Runnable
    public void run() {
        View view = this.A00.mResendCodeButton;
        if (view != null) {
            view.setEnabled(true);
        }
    }
}
