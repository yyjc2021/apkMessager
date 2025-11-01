package p000X;

import android.app.Activity;
import android.graphics.Rect;
import android.view.WindowManager;

/* renamed from: X.3NM, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3NM implements InterfaceC76583fa {
    public static final C3NM A00 = new C3NM();

    @Override // p000X.InterfaceC76583fa
    public Rect AMV(Activity activity) {
        return ((WindowManager) activity.getSystemService(WindowManager.class)).getCurrentWindowMetrics().getBounds();
    }
}
