package p000X;

import android.app.AlertDialog;

/* loaded from: classes8.dex */
public final class KY1 implements Runnable {
    public static final String __redex_internal_original_name = "FBNTExceptionHandler$1";
    public final /* synthetic */ KER A00;
    public final /* synthetic */ Exception A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ boolean A03;

    public KY1(KER ker, Exception exc, String str, boolean z) {
        this.A00 = ker;
        this.A03 = z;
        this.A01 = exc;
        this.A02 = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            KER ker = this.A00;
            AlertDialog.Builder title = new AlertDialog.Builder(ker.A00).setTitle(this.A03 ? "[FB-Only] NT User Exception" : "[FB-Only] NT Infra Exception");
            Exception exc = this.A01;
            title.setMessage(exc.getCause() == null ? exc.getMessage() : exc.getCause().getMessage()).setPositiveButton("ok", DialogInterfaceOnClickListenerC42096JvP.A00(ker, 22)).setNeutralButton("more info", DialogInterfaceOnClickListenerC42096JvP.A00(this, 21)).setNegativeButton("skip all", DialogInterfaceOnClickListenerC42096JvP.A00(this, 20)).show();
        } catch (Exception e) {
            C18960nH.A08(KER.class, "NativeTemplates|%s", e, this.A02);
        }
    }
}
