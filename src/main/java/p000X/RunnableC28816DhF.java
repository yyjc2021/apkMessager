package p000X;

import android.view.View;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.DhF, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28816DhF implements Runnable {
    public static final String __redex_internal_original_name = "SnackBarUtils$displayErrorSnackBar$1";
    public final /* synthetic */ View A00;
    public final /* synthetic */ C27522Cwe A01;
    public final /* synthetic */ MigColorScheme A02;

    public RunnableC28816DhF(View view, C27522Cwe c27522Cwe, MigColorScheme migColorScheme) {
        this.A01 = c27522Cwe;
        this.A00 = view;
        this.A02 = migColorScheme;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C27522Cwe c27522Cwe = this.A01;
        C93834aM c93834aM = (C93834aM) C273418w.A0D(c27522Cwe.A02);
        AbstractC22359AkK.A17(c27522Cwe.A00, this.A00, this.A02, c93834aM, 2132034004);
    }
}
