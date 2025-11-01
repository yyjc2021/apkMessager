package p000X;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public final class CwM {
    public final /* synthetic */ C104704vN A00;
    public final /* synthetic */ Map A01;

    public CwM(C104704vN c104704vN, Map map) {
        this.A00 = c104704vN;
        this.A01 = map;
    }

    public void A00() {
        C104704vN c104704vN = this.A00;
        C104524v2 c104524v2 = c104704vN.A02;
        Map map = this.A01;
        C24750yX.A0G(map, 0);
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(MJX.A07.value, "Mock purchase failed");
        AbstractC157517aA.A00(c104524v2, linkedHashMap);
        c104704vN.A06(MI9.A0V, null);
    }
}
