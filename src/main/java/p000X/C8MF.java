package p000X;

import com.facebook.webrtc.common.RtcUserCapabilitiesField;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8MF */
/* loaded from: classes5.dex */
public abstract class C8MF {
    public static String A00(C8MC c8mc) {
        String str = c8mc.A08;
        return AbstractC29281Ij.A0A(str) ? c8mc.A07 : str;
    }

    public static String A01(C8MC c8mc) {
        String str = c8mc.A08;
        return AbstractC29281Ij.A0A(str) ? c8mc.A09 : str;
    }

    @NeverInline
    public static boolean A02(EnumC177128Rd enumC177128Rd, C8MC c8mc) {
        Boolean bool;
        RtcUserCapabilitiesField rtcUserCapabilitiesField = (RtcUserCapabilitiesField) c8mc.A04.get(enumC177128Rd);
        return (rtcUserCapabilitiesField == null || (bool = rtcUserCapabilitiesField.A00) == null || !bool.booleanValue()) ? false : true;
    }

    public static boolean A03(C8MC c8mc) {
        return c8mc.A03.A00() == C1q6.CONNECTED;
    }
}
