package p000X;

import com.facebook.proxygen.TraceFieldType;
import java.util.Map;

/* renamed from: X.3qR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C81533qR extends AbstractC90454Kb {
    public final InterfaceC12540aG A00;

    public C81533qR() {
        InterfaceC12540aG interfaceC12540aG = JJP.A00;
        C24750yX.A0C(interfaceC12540aG);
        this.A00 = interfaceC12540aG;
    }

    public static final void A00(C81533qR c81533qR, String str, String str2, Map map) {
        if (str.length() != 0) {
            C56332fO c56332fOA03 = c81533qR.A03();
            if (c56332fOA03.A00.isSampled()) {
                c56332fOA03.A0C(TraceFieldType.AdhocEventName, str);
                c56332fOA03.A0C("use_case", str2);
                c56332fOA03.A0D("services", null);
                c56332fOA03.A00.A6Z("debug_data", map);
                c56332fOA03.Beo();
            }
        }
    }

    @Override // p000X.AbstractC90454Kb
    public void A09(String str, Map map, Map map2, double d, boolean z) {
        map2.put("UsePlatformizedClientCache", "true");
        super.A09(str, map, map2, d, z);
    }
}
