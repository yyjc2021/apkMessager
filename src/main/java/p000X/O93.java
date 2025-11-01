package p000X;

import android.view.Window;
import com.facebook.common.dextricks.Constants;

/* loaded from: classes9.dex */
public final class O93 implements Runnable {
    public static final String __redex_internal_original_name = "SecureWindowUtils$1";
    public final /* synthetic */ Window A00;

    public O93(Window window) {
        this.A00 = window;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A00.setFlags(Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED, Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED);
    }
}
