package p000X;

import com.facebook.messaging.send.trigger.NavigationTrigger;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* renamed from: X.84p, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C84p {
    public static final NavigationTrigger A00(InterfaceC877646s interfaceC877646s, C51R c51r, String str) {
        C24750yX.A0G(interfaceC877646s, 0);
        return A01(interfaceC877646s, c51r, str, "thread_list", interfaceC877646s.AxD().A08);
    }

    public static final NavigationTrigger A01(InterfaceC877646s interfaceC877646s, C51R c51r, String str, String str2, Map map) {
        C51R c51r2 = c51r;
        String str3 = str;
        C24750yX.A0G(map, 3);
        AbstractC877946x abstractC877946x = (AbstractC877946x) interfaceC877646s;
        Map mapA0D = C05A.A0D(new C03R("rp", String.valueOf(abstractC877946x.AxD().A02)), new C03R("anrp", String.valueOf(abstractC877946x.AxD().A00)), new C03R("ap", String.valueOf(abstractC877946x.AxD().A01)));
        String lowerCase = interfaceC877646s.Auj().name().toLowerCase(Locale.ROOT);
        C24750yX.A0C(lowerCase);
        if (str == null) {
            str3 = interfaceC877646s.AxD().A0C;
        }
        LinkedHashMap linkedHashMapA05 = C05A.A05(map, mapA0D);
        if (c51r2 == null) {
            c51r2 = C51R.A9L;
        }
        return new NavigationTrigger(c51r2, null, str2, lowerCase, str3, null, null, null, linkedHashMapA05, false);
    }

    public static final NavigationTrigger A02(InterfaceC877646s interfaceC877646s, String str, String str2) {
        C24750yX.A0G(interfaceC877646s, 0);
        return A01(interfaceC877646s, null, str, str2, interfaceC877646s.AxD().A08);
    }
}
