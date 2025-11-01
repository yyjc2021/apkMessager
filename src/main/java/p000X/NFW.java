package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.darts.SignalConfig;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes9.dex */
public final class NFW {
    public static final C5I4 A0E = C5IA.A00(C50371OPc.A00, C5I4.A03);
    public FbUserSession A00;
    public C0K4 A01;
    public C0K4 A02;
    public C0K4 A03;
    public C0K4 A04;
    public C0K4 A05;
    public C0K4 A06;
    public C0K4 A07;
    public C0K4 A08;
    public C0K4 A09;
    public C0K4 A0A;
    public C0K4 A0B;
    public C0K4 A0C;
    public C0K4 A0D;

    public static final ImmutableMap A00(NFW nfw, String str) {
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        Iterator itA10 = AbstractC22353AkE.A10(nfw.A04.getValue());
        while (itA10.hasNext()) {
            Iterator itA12 = AnonymousClass001.A12((Map) itA10.next());
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                Object key = entryA13.getKey();
                SignalConfig signalConfig = (SignalConfig) entryA13.getValue();
                if (signalConfig.A08.contains(str)) {
                    linkedHashMapA10.put(key, signalConfig);
                }
            }
        }
        return AbstractC165607oQ.A0y(linkedHashMapA10);
    }

    public final ImmutableMap A01() {
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        if (mobileConfigUnsafeContext.Ac4(36320317929963748L)) {
            linkedHashMapA10.putAll((Map) this.A03.getValue());
        }
        if (mobileConfigUnsafeContext.Ac4(36324342309541378L)) {
            linkedHashMapA10.putAll((ImmutableMap) this.A02.getValue());
        }
        linkedHashMapA10.putAll((ImmutableMap) this.A05.getValue());
        ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf((Map) linkedHashMapA10);
        if (immutableMapCopyOf != null) {
            return immutableMapCopyOf;
        }
        ImmutableMap immutableMap = RegularImmutableMap.A03;
        C24750yX.A0C(immutableMap);
        return immutableMap;
    }
}
