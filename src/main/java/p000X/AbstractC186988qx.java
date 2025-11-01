package p000X;

import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.state.gen.State;

/* renamed from: X.8qx */
/* loaded from: classes5.dex */
public abstract class AbstractC186988qx {
    public static CallModel A00(C0M4 c0m4) {
        AbstractC186988qx abstractC186988qxA01 = ((C40561pr) c0m4.get()).A01();
        InterfaceC881448s interfaceC881448s = CallModel.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        return (CallModel) abstractC186988qxA01.A05(interfaceC881448s);
    }

    public static CallModel A01(AbstractC186988qx abstractC186988qx) {
        InterfaceC881448s interfaceC881448s = CallModel.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        return (CallModel) abstractC186988qx.A05(interfaceC881448s);
    }

    public static State A02(AbstractC186988qx abstractC186988qx) {
        InterfaceC881448s interfaceC881448s = State.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        return (State) abstractC186988qx.A06(interfaceC881448s);
    }

    public static State A03(Object obj) {
        AbstractC186988qx abstractC186988qxA01 = ((C40561pr) obj).A01();
        InterfaceC881448s interfaceC881448s = State.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        return (State) abstractC186988qxA01.A06(interfaceC881448s);
    }

    public static Object A04(InterfaceC881448s interfaceC881448s, AbstractC186988qx abstractC186988qx) {
        C24750yX.A0D(interfaceC881448s);
        return abstractC186988qx.A05(interfaceC881448s);
    }

    public Object A05(InterfaceC881448s interfaceC881448s) {
        return ((C176888Pk) this).A00.A01(interfaceC881448s);
    }

    public final Object A06(InterfaceC881448s interfaceC881448s) {
        Object objA05 = A05(interfaceC881448s);
        if (objA05 != null) {
            return objA05;
        }
        throw AnonymousClass001.A0O();
    }
}
