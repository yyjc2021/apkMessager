package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.profilo.core.TraceEvents;
import com.facebook.profilo.provider.constants.ExternalProvider;
import com.facebook.profilo.provider.constants.ExternalProviders;
import com.facebook.systrace.Systrace;
import java.util.IllegalFormatException;

/* renamed from: X.02M */
/* loaded from: classes.dex */
public abstract class C02M {
    public static void A00(int i) {
        ExternalProvider externalProvider = ExternalProviders.A07;
        externalProvider.A00().A01(6, 22, i, 0, 0L);
        if (TraceEvents.isEnabled(externalProvider.A01)) {
            return;
        }
        Systrace.A01(32L);
    }

    public static void A01(int i) {
        ExternalProvider externalProvider = ExternalProviders.A07;
        externalProvider.A00().A01(6, 22, i, 0, 0L);
        if (TraceEvents.isEnabled(externalProvider.A01)) {
            return;
        }
        Systrace.A01(32L);
    }

    public static void A02(int i) {
        ExternalProvider externalProvider = ExternalProviders.A07;
        AbstractC24870yj.A02(externalProvider, i);
        if (TraceEvents.isEnabled(externalProvider.A01)) {
            return;
        }
        Systrace.A01(32L);
    }

    public static void A03(Object obj, Object obj2, Object obj3, String str, int i) {
        if (TraceEvents.isEnabled(ExternalProviders.A07.A01)) {
            A06(StringFormatUtil.formatStrLocaleSafe(str, obj, obj2, obj3), i);
            return;
        }
        if (Systrace.A0F(32L)) {
            try {
                String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(str, obj, obj2, obj3);
                C24750yX.A0F(strLocaleSafe);
                str = strLocaleSafe;
            } catch (IllegalFormatException e) {
                C18960nH.A0J("Tracer", "Bad format string", e);
            }
            Systrace.A02(32L, str);
        }
    }

    public static void A04(Object obj, Object obj2, String str, int i) {
        if (TraceEvents.isEnabled(ExternalProviders.A07.A01)) {
            A06(StringFormatUtil.formatStrLocaleSafe(str, obj, obj2), i);
            return;
        }
        if (Systrace.A0F(32L)) {
            try {
                String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(str, obj, obj2);
                C24750yX.A0F(strLocaleSafe);
                str = strLocaleSafe;
            } catch (IllegalFormatException e) {
                C18960nH.A0J("Tracer", "Bad format string", e);
            }
            Systrace.A02(32L, str);
        }
    }

    public static void A05(String str, int i) {
        if (TraceEvents.isEnabled(ExternalProviders.A07.A01)) {
            A06(str, i);
            return;
        }
        C24750yX.A0G(str, 0);
        if (Systrace.A0F(32L)) {
            try {
                String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(str);
                C24750yX.A0F(strLocaleSafe);
                str = strLocaleSafe;
            } catch (IllegalFormatException e) {
                C18960nH.A0J("Tracer", "Bad format string", e);
            }
            Systrace.A02(32L, str);
        }
    }

    public static void A06(String str, int i) {
        ExternalProvider externalProvider = ExternalProviders.A07;
        if (TraceEvents.isEnabled(externalProvider.A01)) {
            int iA01 = externalProvider.A00().A01(7, 21, i, 0, 0L);
            if (str != null) {
                externalProvider.A00().A02(1, 83, iA01, str);
            }
        }
    }

    public static void A07(String str, Object obj, int i) {
        if (TraceEvents.isEnabled(ExternalProviders.A07.A01)) {
            A06(StringFormatUtil.formatStrLocaleSafe(str, obj), i);
            return;
        }
        if (Systrace.A0F(32L)) {
            try {
                String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(str, obj);
                C24750yX.A0F(strLocaleSafe);
                str = strLocaleSafe;
            } catch (IllegalFormatException e) {
                C18960nH.A0J("Tracer", "Bad format string", e);
            }
            Systrace.A02(32L, str);
        }
    }
}
