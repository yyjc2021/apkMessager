package p000X;

import android.content.Context;
import android.provider.Settings;
import com.facebook.quicklog.QuickPerformanceLogger;

/* renamed from: X.6eT */
/* loaded from: classes4.dex */
public final class C138636eT {
    public String A00;
    public final C273418w A01 = C273518x.A00(16494);

    public static final void A00(Context context, C138636eT c138636eT, int i) {
        C0M4 c0m4 = c138636eT.A01.A00;
        C18N.A0W(c0m4).markerStart(i);
        String string = Settings.Secure.getString(context.getContentResolver(), "default_input_method");
        String str = c138636eT.A00;
        if (str != null && str.length() != 0) {
            C18N.A0W(c0m4).markerAnnotate(i, "previous_keyboard", c138636eT.A00);
        }
        if (string == null || string.length() == 0) {
            return;
        }
        C18N.A0W(c0m4).markerAnnotate(i, "default_input_method", string);
    }

    public final void A01() {
        C0M4 c0m4 = this.A01.A00;
        ((QuickPerformanceLogger) c0m4.get()).markerEnd(5505234, (short) 4);
        ((QuickPerformanceLogger) c0m4.get()).markerEnd(5509037, (short) 4);
    }
}
