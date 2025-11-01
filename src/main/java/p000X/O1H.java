package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebookpay.expresscheckout.logging.ComponentLoggingData;
import com.facebookpay.logging.LoggingContext;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final class O1H implements InterfaceC50570OZf {
    public InterfaceC12540aG A00;
    public QuickPerformanceLogger A01;

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A00(InterfaceC09810Mu interfaceC09810Mu, LoggingContext loggingContext, Function1 function1) {
        if (!C0JZ.A00((C0Ma) interfaceC09810Mu) || loggingContext.A05) {
            return;
        }
        N6V.A01(loggingContext.A02);
        N6V.A00(EnumC56835SXy.A01);
        ((C0K7) function1.invoke(interfaceC09810Mu)).Beo();
    }

    public void A01(LoggingContext loggingContext, String str, long j) {
        A00(ECF.A0I(C18O.A0A(this.A00, "user_click_ecppaypalconversion_atomic"), 220), loggingContext, new C29729DxM(loggingContext, null, str, 2, j));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01aa  */
    @Override // p000X.InterfaceC50570OZf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Beu(String str, Map map) {
        C62112rg c62112rgA0A;
        Object obj;
        MKL mkl;
        LOR lor;
        C24750yX.A0G(str, 0);
        if (map == null) {
            throw AnonymousClass001.A0O();
        }
        LoggingContext loggingContext = (LoggingContext) map.get("logging_context");
        if (loggingContext == null || loggingContext.A05 || loggingContext.A03.contains(str)) {
            return;
        }
        N6V.A01(loggingContext.A02);
        EnumC56835SXy enumC56835SXy = EnumC56835SXy.A01;
        N6V.A00(enumC56835SXy);
        Set set = loggingContext.A04;
        C24750yX.A0G(set, 1);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            Object key = entryA13.getKey();
            Object value = entryA13.getValue();
            if (set.contains(key)) {
                if (value instanceof String) {
                    value = "";
                }
            }
            linkedHashMapA10.put(key, value);
        }
        switch (str.hashCode()) {
            case -1227870331:
                if (str.equals("user_focus_fbpayui_atomic")) {
                    return;
                }
                throw AbstractC10760Rg.A04("Invalid event name: ", str);
            case 738211679:
                if (str.equals("client_load_fbpayui_success")) {
                    c62112rgA0A = C18O.A0A(this.A00, "client_load_fbpayui_success");
                    if (c62112rgA0A.isSampled()) {
                        obj = linkedHashMapA10.get("component_logging_data");
                        if (obj == null) {
                            throw AnonymousClass001.A0O();
                        }
                        ComponentLoggingData componentLoggingData = (ComponentLoggingData) obj;
                        lor = new LOR();
                        lor.A07("context_component_name", componentLoggingData.A01);
                        AbstractC44815L6u.A1B(lor, loggingContext);
                        lor.A02(AbstractC47402MhX.A00(loggingContext), "logging_policy");
                        String str2 = componentLoggingData.A02;
                        AbstractC44810L6p.A1B(lor, str2);
                        lor.A07("target_name", str2);
                        AbstractC44810L6p.A1A(lor, c62112rgA0A);
                        if (linkedHashMapA10.get("extra_data") != null) {
                            Object obj2 = linkedHashMapA10.get("extra_data");
                            if (obj2 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            c62112rgA0A.A6Z("extra_data", (Map) obj2);
                        }
                        c62112rgA0A.A7f("session_id", AbstractC47526Mjo.A00);
                        c62112rgA0A.A7f("product_type", AbstractC47525Mjn.A00);
                        AbstractC93764aE.A0t(c62112rgA0A);
                        return;
                    }
                    return;
                }
                throw AbstractC10760Rg.A04("Invalid event name: ", str);
            case 1190396159:
                if (str.equals("user_click_ecpentry_atomic")) {
                    C62112rg c62112rgA0A2 = C18O.A0A(this.A00, "user_click_ecpentry_atomic");
                    if (c62112rgA0A2.isSampled()) {
                        AbstractC93734aB.A1L(c62112rgA0A2, loggingContext.A02);
                        c62112rgA0A2.A5q(enumC56835SXy, "product_type");
                        Object obj3 = linkedHashMapA10.get("platform");
                        if (!(obj3 instanceof MKL) || (mkl = (MKL) obj3) == null) {
                            mkl = MKL.ANDROID;
                        }
                        String strName = mkl.name();
                        Locale locale = Locale.US;
                        C24750yX.A0D(locale);
                        c62112rgA0A2.A5q(MKL.valueOf(AbstractC44810L6p.A0u(locale, strName)), "platform");
                        c62112rgA0A2.A6X("actual_event_time", AnonymousClass002.A06());
                        LOP lop = new LOP();
                        AbstractC44815L6u.A1B(lop, loggingContext);
                        lop.A02(AbstractC47402MhX.A00(loggingContext), "logging_policy");
                        lop.A07("target_name", "ecp_checkout");
                        AbstractC44810L6p.A1A(lop, c62112rgA0A2);
                        if (linkedHashMapA10.get("extra_data") != null) {
                            Object obj4 = linkedHashMapA10.get("extra_data");
                            if (obj4 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            c62112rgA0A2.A6Z("extra_data", (Map) obj4);
                        }
                        c62112rgA0A2.Beo();
                        return;
                    }
                    return;
                }
                throw AbstractC10760Rg.A04("Invalid event name: ", str);
            case 1317866292:
                if (str.equals("client_load_fbpayui_init")) {
                    c62112rgA0A = C18O.A0A(this.A00, "client_load_fbpayui_init");
                    if (c62112rgA0A.isSampled()) {
                        obj = linkedHashMapA10.get("component_logging_data");
                        if (obj == null) {
                            throw AnonymousClass001.A0O();
                        }
                        ComponentLoggingData componentLoggingData2 = (ComponentLoggingData) obj;
                        lor = new LOR();
                        lor.A07("context_component_name", componentLoggingData2.A01);
                        AbstractC44815L6u.A1B(lor, loggingContext);
                        lor.A02(AbstractC47402MhX.A00(loggingContext), "logging_policy");
                        String str22 = componentLoggingData2.A02;
                        AbstractC44810L6p.A1B(lor, str22);
                        lor.A07("target_name", str22);
                        AbstractC44810L6p.A1A(lor, c62112rgA0A);
                        if (linkedHashMapA10.get("extra_data") != null) {
                        }
                        c62112rgA0A.A7f("session_id", AbstractC47526Mjo.A00);
                        c62112rgA0A.A7f("product_type", AbstractC47525Mjn.A00);
                        AbstractC93764aE.A0t(c62112rgA0A);
                        return;
                    }
                    return;
                }
                throw AbstractC10760Rg.A04("Invalid event name: ", str);
            case 2044086485:
                if (str.equals("user_click_fbpayui_atomic")) {
                    Object obj5 = linkedHashMapA10.get("component_logging_data");
                    if (obj5 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    ComponentLoggingData componentLoggingData3 = (ComponentLoggingData) obj5;
                    lor = new LOR();
                    lor.A07("context_component_name", componentLoggingData3.A01);
                    AbstractC44815L6u.A1B(lor, loggingContext);
                    lor.A02(AbstractC47402MhX.A00(loggingContext), "logging_policy");
                    lor.A07("target_name", componentLoggingData3.A02);
                    c62112rgA0A = C18O.A0A(this.A00, "user_click_fbpayui_atomic");
                    if (!c62112rgA0A.isSampled()) {
                        return;
                    }
                    AbstractC44810L6p.A1A(lor, c62112rgA0A);
                    if (linkedHashMapA10.get("extra_data") != null) {
                    }
                    c62112rgA0A.A7f("session_id", AbstractC47526Mjo.A00);
                    c62112rgA0A.A7f("product_type", AbstractC47525Mjn.A00);
                    AbstractC93764aE.A0t(c62112rgA0A);
                    return;
                }
                throw AbstractC10760Rg.A04("Invalid event name: ", str);
            default:
                throw AbstractC10760Rg.A04("Invalid event name: ", str);
        }
    }
}
