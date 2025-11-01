package p000X;

import java.util.HashMap;

/* renamed from: X.4fV */
/* loaded from: classes4.dex */
public final class C96474fV {
    public static boolean A03;
    public final C0M4 A02 = C271818c.A00(114698);
    public final C0M4 A00 = C271818c.A00(65570);
    public final C0M4 A01 = C271918d.A00(98420);

    public static String A00(C96474fV c96474fV, HashMap map) {
        map.put("device_id", ((C30851Pw) c96474fV.A02.get()).A03());
        String strA04 = ((C30841Pv) c96474fV.A00.get()).A04(C1QL.A0t);
        if (strA04 != null) {
            map.put("family_device_id", strA04);
        }
        try {
            return ((C47P) c96474fV.A01.get()).A0T(map);
        } catch (AbstractC79203mA e) {
            C18960nH.A0Q("PrivacyFlowTriggerClientData", e, "Failed to format PrivacyFlowTriggerClientData");
            return "";
        }
    }
}
