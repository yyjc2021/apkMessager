package p000X;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import redex.C$StoreFenceHelper;

/* renamed from: X.JFu */
/* loaded from: classes8.dex */
public abstract class AbstractC40475JFu {
    /* JADX WARN: Multi-variable type inference failed */
    public static final InterfaceC44540KyM A00(Resources resources, Drawable drawable, int i) {
        C42692KHk c42692KHk;
        C24750yX.A0G(resources, 0);
        C24750yX.A0G(drawable, 1);
        if (drawable instanceof BitmapDrawable) {
            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
            C24750yX.A0C(bitmap);
            C42693KHl c42693KHl = new C42693KHl();
            c42693KHl.A04 = bitmap;
            c42693KHl.A02 = i;
            c42693KHl.A03 = 1;
            c42693KHl.A01 = bitmap.getScaledWidth(resources.getDisplayMetrics()) / i;
            c42693KHl.A00 = bitmap.getScaledHeight(resources.getDisplayMetrics()) / 1.0f;
            c42693KHl.A05 = new Rect(0, 0, bitmap.getWidth() / i, bitmap.getHeight() / 1);
            c42692KHk = c42693KHl;
        } else {
            C42692KHk c42692KHk2 = new C42692KHk();
            c42692KHk2.A02 = drawable;
            c42692KHk2.A00 = i;
            c42692KHk2.A01 = 1;
            drawable.mutate();
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            c42692KHk = c42692KHk2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c42692KHk;
    }
}
