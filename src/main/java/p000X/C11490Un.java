package p000X;

import android.os.Build;
import android.view.View;
import android.view.WindowInsetsController;

/* renamed from: X.0Un */
/* loaded from: classes.dex */
public final class C11490Un {
    public final AbstractC11450Uj A00;

    public C11490Un(View view) {
        this.A00 = Build.VERSION.SDK_INT >= 30 ? new C11480Um(view) : new C11460Uk(view);
    }

    @Deprecated
    public C11490Un(WindowInsetsController windowInsetsController) {
        this.A00 = new C11480Um(windowInsetsController);
    }
}
