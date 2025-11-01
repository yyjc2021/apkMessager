package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public final class LDS {
    public static final Object A00(C36624HaZ c36624HaZ, String str) {
        InterfaceC44483KxP interfaceC44483KxP = c36624HaZ.A06;
        if (interfaceC44483KxP != null) {
            interfaceC44483KxP.A50(str);
        }
        InterfaceC50490OVc interfaceC50490OVc = c36624HaZ.A05;
        if (interfaceC50490OVc != null) {
            return interfaceC50490OVc.AnJ(str);
        }
        Map mapA07 = c36624HaZ.A0E;
        if (mapA07 == null) {
            C118825ig c118825ig = c36624HaZ.A03;
            if (c118825ig == null) {
                throw AnonymousClass001.A0P("no BloksContext or variables override");
            }
            mapA07 = HYL.A04(c118825ig).A07();
        }
        return mapA07.get(str);
    }

    @NeverInline
    public static final String A01(Integer num, String str, List list, int i) {
        C24750yX.A0G(str, 1);
        C24750yX.A0G(num, 3);
        String strA01 = AbstractC36694Hbh.A01(str, list != null ? AbstractC36694Hbh.A00(num, list.subList(0, i)) : null);
        C24750yX.A0C(strA01);
        return strA01;
    }

    public final Object A02(C36624HaZ c36624HaZ, String str, int i) {
        C24750yX.A0G(str, 1);
        List list = c36624HaZ.A0D;
        if (list == null) {
            throw AnonymousClass001.A0L("Keypath must be set on environment if trying to getVariableWithScope on a depth larger than 0.");
        }
        if (i > list.size()) {
            throw AnonymousClass001.A0L("Depth supplied should never exceed the size of the key path.");
        }
        String strA01 = A01(C0RG.A00, str, list, i);
        Object objA02 = AbstractC36699Hbm.A02(c36624HaZ, strA01, false);
        return (objA02 != null || AbstractC36699Hbm.A00(c36624HaZ).A09.containsKey(strA01)) ? objA02 : AbstractC36699Hbm.A02(c36624HaZ, str, true);
    }
}
