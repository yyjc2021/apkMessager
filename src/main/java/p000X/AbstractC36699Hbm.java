package p000X;

import java.util.Map;

/* renamed from: X.Hbm */
/* loaded from: classes8.dex */
public abstract class AbstractC36699Hbm {
    public static HYN A00(C36624HaZ c36624HaZ) {
        HYN hyn = c36624HaZ.A04;
        if (hyn != null) {
            return hyn;
        }
        C118825ig c118825ig = c36624HaZ.A03;
        if (c118825ig != null) {
            return HYL.A04(c118825ig).A06();
        }
        throw AnonymousClass001.A0R("No tree resources available in the Scripting Environment. This is an infra error that you should post in the Bloks Q&A group about.");
    }

    public static HY9 A01(C36624HaZ c36624HaZ, String str) {
        HYE hye = A00(c36624HaZ).A01;
        C24750yX.A0G(str, 1);
        HY9 hy9 = (HY9) hye.A00.get(str);
        if (hy9 == null) {
            throw AbstractC10760Rg.A04("Expression for Script ID not found!", AbstractC44809L6o.A00(164));
        }
        HY9 hy9A00 = hy9.A00(c36624HaZ.A02, c36624HaZ.A0D);
        hy9A00.A02();
        return hy9A00;
    }

    public static Object A02(C36624HaZ c36624HaZ, String str, boolean z) {
        Map map = A00(c36624HaZ).A09;
        if (z && c36624HaZ.A0G && !map.containsKey(str)) {
            AbstractC36971HgL.A01(null, "BloksTreeResourcesUtils", AbstractC10760Rg.A0Z("Variable id not found in tree manager, variableId: ", str), new C43280KcA(c36624HaZ.A02, new Exception("Variable id not found in tree manager")), 0, true);
        }
        Object obj = map.get(str);
        InterfaceC44483KxP interfaceC44483KxP = c36624HaZ.A06;
        if (interfaceC44483KxP != null) {
            interfaceC44483KxP.A50(str);
        }
        return obj;
    }
}
