package p000X;

import java.util.ArrayList;
import java.util.Map;

/* renamed from: X.53x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1077053x {
    public static final NullPointerException A00 = new NullPointerException("No image request was specified!");
    public static final InterfaceC90384Js A01 = C1077153y.A00;

    public static final InterfaceC90384Js A00(AnonymousClass431 anonymousClass431, C1076453r c1076453r, C53F c53f, InterfaceC162197iL interfaceC162197iL, C2DT c2dt, InterfaceC90054Ia interfaceC90054Ia, Object obj, String str, Map map) {
        InterfaceC90384Js c6f6;
        C24750yX.A0G(interfaceC162197iL, 0);
        C24750yX.A0G(str, 6);
        if (interfaceC162197iL instanceof InterfaceC1077253z) {
            return new C36449HTh(anonymousClass431, c1076453r, c53f, interfaceC162197iL, c2dt, interfaceC90054Ia, obj, str, map, 0);
        }
        if (interfaceC162197iL instanceof C53Z) {
            return new C36449HTh(anonymousClass431, c1076453r, c53f, interfaceC162197iL, c2dt, interfaceC90054Ia, obj, str, map, 1);
        }
        if (!(interfaceC162197iL instanceof AnonymousClass540)) {
            if (interfaceC162197iL instanceof AnonymousClass541) {
                InterfaceC162197iL[] interfaceC162197iLArr = ((AnonymousClass541) interfaceC162197iL).A00;
                ArrayList arrayList = new ArrayList(interfaceC162197iLArr.length);
                for (InterfaceC162197iL interfaceC162197iL2 : interfaceC162197iLArr) {
                    arrayList.add(A00(anonymousClass431, c1076453r, c53f, interfaceC162197iL2, c2dt, interfaceC90054Ia, obj, str, map));
                }
                c6f6 = new C131136Ey(arrayList);
            } else if (interfaceC162197iL instanceof C1076953w) {
                C1076953w c1076953w = (C1076953w) interfaceC162197iL;
                c6f6 = new C6F6(AbstractC16250gj.A1D(A00(anonymousClass431, c1076453r, c53f, c1076953w.A00, c2dt, interfaceC90054Ia, obj, str, map), A00(anonymousClass431, c1076453r, c53f, c1076953w.A01, c2dt, interfaceC90054Ia, obj, str, map)), false);
            }
            return c6f6;
        }
        return A01;
    }

    public static final AbstractC29761Kr A01(AnonymousClass431 anonymousClass431, C53F c53f, C2DT c2dt, InterfaceC90054Ia interfaceC90054Ia, EnumC49242Fa enumC49242Fa, C2CD c2cd, Object obj, String str, Map map) {
        C24750yX.A0G(enumC49242Fa, 5);
        if (anonymousClass431 != null) {
            map.put("viewport", anonymousClass431);
        }
        map.put("scaletype", ((HTG) c53f).A01);
        try {
            return C2DT.A01(c2dt, interfaceC90054Ia, c2dt.A06.A0A(c2cd), enumC49242Fa, c2cd, obj, str, map);
        } catch (Exception e) {
            C113515Ue c113515Ue = new C113515Ue();
            c113515Ue.A07(e);
            return c113515Ue;
        }
    }

    public static final C2CD A02(C1076453r c1076453r, C53F c53f, InterfaceC162197iL interfaceC162197iL) {
        C24750yX.A0G(interfaceC162197iL, 0);
        if (interfaceC162197iL instanceof InterfaceC1077253z) {
            InterfaceC165267ne interfaceC165267ne = (InterfaceC165267ne) interfaceC162197iL;
            C24750yX.A0G(interfaceC165267ne, 0);
            return c1076453r.A01(interfaceC165267ne.AsZ(), c53f);
        }
        if (interfaceC162197iL instanceof AnonymousClass540) {
            return null;
        }
        if (!(interfaceC162197iL instanceof AnonymousClass541)) {
            if (interfaceC162197iL instanceof C1076953w) {
                return A02(c1076453r, c53f, ((C1076953w) interfaceC162197iL).A00);
            }
            if (interfaceC162197iL instanceof C53Z) {
                return ((C53Z) interfaceC162197iL).A00(c1076453r, c53f);
            }
            return null;
        }
        AnonymousClass541 anonymousClass541 = (AnonymousClass541) interfaceC162197iL;
        C24750yX.A0G(anonymousClass541, 0);
        for (InterfaceC162197iL interfaceC162197iL2 : anonymousClass541.A00) {
            C2CD c2cdA02 = A02(c1076453r, c53f, interfaceC162197iL2);
            if (c2cdA02 != null) {
                return c2cdA02;
            }
        }
        return null;
    }
}
