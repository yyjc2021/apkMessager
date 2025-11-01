package p000X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import java.util.Set;

/* renamed from: X.TDb */
/* loaded from: classes11.dex */
public final class C58399TDb {
    public Rect A00;
    public WindowManager A01;
    public S3T A02;
    public S3U A03;
    public Object A04;
    public Set A05;

    public static final void A00(View view, WindowManager.LayoutParams layoutParams, C58399TDb c58399TDb) {
        try {
            c58399TDb.A01.addView(view, layoutParams);
        } catch (RuntimeException e) {
            C18960nH.A0K("ScreenInsetsManager", "Failed to add detector (width=%d, height=%d). Ensuring removal.", e, Integer.valueOf(((ViewGroup.LayoutParams) layoutParams).width), Integer.valueOf(((ViewGroup.LayoutParams) layoutParams).height));
            try {
                c58399TDb.A01.removeView(view);
                throw e;
            } catch (IllegalArgumentException e2) {
                C18960nH.A0Q("ScreenInsetsManager", e2, "Detector could not be removed.");
                throw e;
            }
        }
    }
}
