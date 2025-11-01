package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.net.Proxy;
import java.util.HashSet;

/* renamed from: X.4tu */
/* loaded from: classes4.dex */
public final class C104114tu implements InterfaceC56075RvP {
    public static C111425Kk A00(String str) throws NumberFormatException {
        String property = System.getProperty(AbstractC10760Rg.A0Z(str, "Host"));
        String property2 = System.getProperty(AbstractC10760Rg.A0Z(str, "Port"));
        if (property2 == null) {
            return null;
        }
        try {
            int i = Integer.parseInt(property2);
            if (i <= 0 || i > 65535) {
                return null;
            }
            HashSet hashSetA0x = AnonymousClass001.A0x();
            return new C111425Kk(property, str.equalsIgnoreCase("socksProxy") ? Proxy.Type.SOCKS : Proxy.Type.HTTP, AbstractC93764aE.A0e("type", hashSetA0x, hashSetA0x), i);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    @Override // p000X.InterfaceC56075RvP
    public C4u5 Ckr() throws NumberFormatException {
        C4u4 c4u4;
        C111425Kk c111425KkA00 = A00("http.proxy");
        C111425Kk c111425KkA002 = A00("https.proxy");
        C111425Kk c111425KkA003 = A00("socksProxy");
        String property = System.getProperty(C18M.A00(455), "");
        Preconditions.checkNotNull(property);
        ImmutableList immutableListCopyOf = ImmutableList.copyOf(property.trim().split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1));
        if (c111425KkA00 != null || c111425KkA002 != null) {
            c4u4 = new C4u4();
            Integer num = C0RG.A0C;
            c4u4.A01(num);
            c4u4.A00(num);
            c4u4.A01 = c111425KkA002;
            c4u4.A00 = c111425KkA00;
        } else {
            if (c111425KkA003 == null) {
                return null;
            }
            c4u4 = new C4u4();
            Integer num2 = C0RG.A0C;
            c4u4.A01(num2);
            c4u4.A00(num2);
            c4u4.A01 = c111425KkA003;
            c4u4.A00 = c111425KkA003;
        }
        c4u4.A02 = immutableListCopyOf;
        C2N6.A07(immutableListCopyOf, "nonProxyHosts");
        return new C4u5(c4u4);
    }
}
