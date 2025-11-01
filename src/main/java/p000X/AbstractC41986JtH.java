package p000X;

/* renamed from: X.JtH, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41986JtH {
    public static float A00(InterfaceC881248q interfaceC881248q, EnumC39837Ivi enumC39837Ivi) {
        InterfaceC44222Kt4 interfaceC44222Kt4A03 = A03(interfaceC881248q);
        return C41837JqI.A00(interfaceC44222Kt4A03).Cf8(enumC39837Ivi, interfaceC44222Kt4A03.BWM());
    }

    public static C2I2 A01(InterfaceC881248q interfaceC881248q, Object obj) {
        return C41837JqI.A00(A03(interfaceC881248q)).DGH(obj);
    }

    public static InterfaceC44222Kt4 A02(InterfaceC881248q interfaceC881248q) {
        C24750yX.A0G(interfaceC881248q, 0);
        return A03(interfaceC881248q);
    }

    public static final InterfaceC44222Kt4 A03(InterfaceC881248q interfaceC881248q) {
        C24750yX.A0G(interfaceC881248q, 0);
        Object objA0M = interfaceC881248q.AgU().A0M(InterfaceC44222Kt4.class);
        if (objA0M != null) {
            return (InterfaceC44222Kt4) objA0M;
        }
        throw AnonymousClass001.A0O();
    }

    public static final Object A04(C479229a c479229a, InterfaceC44386Kvp interfaceC44386Kvp) {
        C24750yX.A0G(interfaceC44386Kvp, 1);
        InterfaceC44222Kt4 interfaceC44222Kt4A03 = A03(c479229a);
        return C2J4.A00(c479229a, new HU8(28, interfaceC44222Kt4A03, c479229a, interfaceC44386Kvp), new Object[]{interfaceC44386Kvp, interfaceC44222Kt4A03});
    }
}
