package p000X;

import android.app.Dialog;
import android.graphics.Canvas;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.Fragment;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public final class NHK {
    public static final List A00(C0X0 c0x0) {
        try {
            Field declaredField = c0x0.getClass().getDeclaredField("mAdded");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(c0x0);
            C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.collections.List<androidx.fragment.app.Fragment>");
            List list = (List) obj;
            declaredField.setAccessible(false);
            return list;
        } catch (Exception e) {
            C18960nH.A0H("BasicScreenshotCaptureStrategy", "Could not access fragment list for screenshot.", e);
            return AnonymousClass001.A0t();
        }
    }

    public static final void A01(Canvas canvas, NHK nhk, List list) {
        Dialog dialog;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Fragment fragment = (Fragment) it.next();
            if (fragment instanceof C09Z) {
                C09Z c09z = (C09Z) fragment;
                if (!c09z.isHidden() && (dialog = c09z.mDialog) != null) {
                    Window window = dialog.getWindow();
                    C24750yX.A0F(window);
                    View decorView = window.getDecorView();
                    C24750yX.A0C(decorView);
                    decorView.getLocationOnScreen(new int[2]);
                    canvas.translate(r4[0], r4[1]);
                    decorView.draw(canvas);
                    canvas.translate(-r4[0], -r4[1]);
                }
            }
            C0X0 childFragmentManager = fragment.getChildFragmentManager();
            C24750yX.A0C(childFragmentManager);
            A01(canvas, nhk, A00(childFragmentManager));
        }
    }
}
