package p000X;

import android.os.Trace;
import com.facebook.profilo.core.TraceEvents;
import com.facebook.profilo.provider.constants.ExternalProvider;
import com.facebook.profilo.provider.constants.ExternalProviders;
import java.lang.reflect.Method;

/* renamed from: X.0Te */
/* loaded from: classes.dex */
public abstract class AbstractC11170Te {
    public static void A00(int i) {
        ExternalProvider externalProvider = ExternalProviders.A07;
        externalProvider.A00().A01(6, 22, i, 0, 0L);
        if (TraceEvents.isEnabled(externalProvider.A01)) {
            return;
        }
        Method method = AbstractC11350Tz.A01;
        Trace.endSection();
    }

    public static void A02(String str, int i) {
        ExternalProvider externalProvider = ExternalProviders.A07;
        if (TraceEvents.isEnabled(externalProvider.A01)) {
            externalProvider.A00().A02(1, 83, externalProvider.A00().A01(7, 21, i, 0, 0L), str);
        } else {
            Method method = AbstractC11350Tz.A01;
            Trace.beginSection(str);
        }
    }

    public static void A01(C20970qr c20970qr, C0r3 c0r3, C21710s6 c21710s6, Integer num, int i) {
        A00(i);
        c21710s6.A00(c20970qr, num);
        c0r3.A02(c20970qr.A04());
    }
}
