package p000X;

import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class TSj {
    public static final InterfaceC60216UDy A00(Iterable iterable) {
        InterfaceC60216UDy interfaceC60216UDy;
        C24750yX.A0G(iterable, 0);
        return (!(iterable instanceof InterfaceC60216UDy) || (interfaceC60216UDy = (InterfaceC60216UDy) iterable) == null) ? A01(iterable) : interfaceC60216UDy;
    }

    public static final InterfaceC60214UDw A01(Iterable iterable) {
        InterfaceC60217UDz interfaceC60217UDz;
        InterfaceC60214UDw interfaceC60214UDwACU;
        InterfaceC60214UDw interfaceC60214UDw;
        C24750yX.A0G(iterable, 0);
        if ((iterable instanceof InterfaceC60214UDw) && (interfaceC60214UDw = (InterfaceC60214UDw) iterable) != null) {
            return interfaceC60214UDw;
        }
        if ((iterable instanceof InterfaceC60217UDz) && (interfaceC60217UDz = (InterfaceC60217UDz) iterable) != null && (interfaceC60214UDwACU = interfaceC60217UDz.ACU()) != null) {
            return interfaceC60214UDwACU;
        }
        U5H u5h = U5H.A01;
        C24750yX.A0G(u5h, 0);
        if (iterable instanceof Collection) {
            return u5h.A09((Collection) iterable);
        }
        C59926Tzz c59926TzzA0A = u5h.A0A();
        AbstractC11850Vz.A05(iterable, c59926TzzA0A);
        return c59926TzzA0A.ACU();
    }

    public static final InterfaceC60214UDw A02(Object... objArr) {
        U5H u5h = U5H.A01;
        List listAsList = Arrays.asList(objArr);
        C24750yX.A0C(listAsList);
        return u5h.A09(listAsList);
    }

    public static final InterfaceC44807L6m A03(Map map) {
        U01 u01;
        InterfaceC44807L6m interfaceC44807L6mA04;
        C24750yX.A0G(map, 0);
        if (((map instanceof C59921Tzu) && (interfaceC44807L6mA04 = (C59921Tzu) map) != null) || ((map instanceof U01) && (u01 = (U01) map) != null && (interfaceC44807L6mA04 = u01.A04()) != null)) {
            return interfaceC44807L6mA04;
        }
        C59921Tzu c59921Tzu = C59921Tzu.A03;
        C24750yX.A0K(c59921Tzu, AbstractC36434HSp.A00(AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DELAY_MS));
        U01 u012 = new U01();
        u012.A03 = c59921Tzu;
        u012.A00 = c59921Tzu.A00;
        u012.A01 = c59921Tzu.A01;
        C59920Tzt c59920Tzt = c59921Tzu.A02;
        U02 u02 = new U02();
        u02.A03 = c59920Tzt;
        u02.A05 = new C57731SuC();
        u02.A04 = c59920Tzt.A01;
        u02.A01 = c59920Tzt.size();
        u012.A02 = u02;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        u012.putAll(map);
        return u012.A04();
    }
}
