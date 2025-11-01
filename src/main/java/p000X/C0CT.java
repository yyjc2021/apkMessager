package p000X;

import com.facebook.profilo.core.TraceEvents;
import com.facebook.profilo.provider.constants.ExternalProvider;
import com.facebook.profilo.provider.constants.ExternalProviders;
import com.facebook.systrace.Systrace;

/* renamed from: X.0CT, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0CT {
    public static void A00(long j, int i) {
        ExternalProvider externalProvider = ExternalProviders.A07;
        externalProvider.A00().A01(6, 22, i, 0, 0L);
        if (TraceEvents.isEnabled(externalProvider.A01)) {
            return;
        }
        Systrace.A01(j);
    }

    public static void A01(long j, String str, int i) {
        ExternalProvider externalProvider = ExternalProviders.A07;
        if (!TraceEvents.isEnabled(externalProvider.A01)) {
            Systrace.A02(j, str);
        } else {
            externalProvider.A00().A02(1, 83, externalProvider.A00().A01(7, 21, i, 0, 0L), str);
        }
    }
}
