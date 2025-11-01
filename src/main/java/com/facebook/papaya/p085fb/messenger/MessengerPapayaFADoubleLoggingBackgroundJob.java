package com.facebook.papaya.p085fb.messenger;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.privacy.acs.falco.FalcoACSProvider;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.Random;
import p000X.AbstractC10760Rg;
import p000X.AbstractC48530N8x;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass002;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C62112rg;
import p000X.InterfaceC12540aG;
import p000X.InterfaceC90164Io;

/* loaded from: classes9.dex */
public final class MessengerPapayaFADoubleLoggingBackgroundJob {
    public static void A00() {
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        InterfaceC12540aG interfaceC12540aGA0K = AbstractC93754aD.A0K();
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        long jAxI = mobileConfigUnsafeContext.AxI(36598365520728602L);
        String strBGD = mobileConfigUnsafeContext.BGD(36879840497566700L);
        C24750yX.A0G(interfaceC12540aGA0K, 1);
        Random random = AbstractC48530N8x.A00;
        if (random.nextInt(100) < jAxI) {
            C62112rg c62112rgA0A = C18O.A0A(interfaceC12540aGA0K, C18M.A00(1273));
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("app_name", "Messenger");
                c62112rgA0A.A7f("platform", "Android");
                c62112rgA0A.A6X("timestamp_ms", AnonymousClass002.A06());
                c62112rgA0A.A5N("boolean_property_1", Boolean.valueOf(AbstractC48530N8x.A00()));
                c62112rgA0A.A6X("int_property_1", C18N.A0l(random.nextInt(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE)));
                c62112rgA0A.A5g("float_property_1", Double.valueOf(random.nextDouble() * 1000.0d));
                int iNextInt = random.nextInt(100);
                c62112rgA0A.A7f("string_property_1", iNextInt <= 58 ? "event_1" : iNextInt <= 74 ? "event_2" : iNextInt <= 81 ? "event_3" : iNextInt <= 93 ? "event_4" : iNextInt <= 98 ? "event_5" : "event_6");
                c62112rgA0A.A5N("boolean_property_2", AbstractC48530N8x.A00() ? null : Boolean.valueOf(AbstractC48530N8x.A00()));
                c62112rgA0A.A6X("int_property_2", AbstractC48530N8x.A00() ? null : C18N.A0l(random.nextInt(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE)));
                c62112rgA0A.A5g("float_property_2", AbstractC48530N8x.A00() ? null : Double.valueOf(random.nextDouble() * 1000.0d));
                c62112rgA0A.A7f("string_property_2", AbstractC48530N8x.A00() ? null : AbstractC10760Rg.A0V("random_string_", random.nextInt(100)));
                c62112rgA0A.A7f(FalcoACSProvider.TAG, strBGD);
                c62112rgA0A.Beo();
            }
        }
    }
}
