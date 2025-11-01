package p000X;

import android.view.View;
import com.facebook.systrace.Systrace;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.KQb */
/* loaded from: classes8.dex */
public final class RunnableC42898KQb implements Runnable {
    public static final String __redex_internal_original_name = "ViewAccessibilityHelper$3";
    public final /* synthetic */ View A00;

    public RunnableC42898KQb(View view) {
        this.A00 = view;
    }

    @Override // java.lang.Runnable
    public void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        AutoCloseable c20540q4;
        if (Systrace.A0F(1L)) {
            c20540q4 = new C20540q4();
            AbstractC19600oL.A01("ViewAccessibilityHelper.setAccessibilityFocusRunnable");
        } else {
            c20540q4 = AbstractC19600oL.A00;
        }
        try {
            AbstractC49542Gf.A03(AbstractC49542Gf.A01(this.A00));
            c20540q4.close();
        } catch (Throwable th) {
            try {
                c20540q4.close();
                throw th;
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                throw th;
            }
        }
    }
}
