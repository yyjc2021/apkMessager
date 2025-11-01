package p000X;

import java.util.Arrays;

/* renamed from: X.0l3 */
/* loaded from: classes.dex */
public final class C17810l3 {
    public static InterfaceC15560fU A00(InterfaceC15560fU interfaceC15560fU, C17820l4 c17820l4, Object[] objArr, boolean z) {
        Class<?> cls;
        InterfaceC15560fU interfaceC15560fU2 = interfaceC15560fU;
        C17820l4 c17820l42 = c17820l4;
        if (z) {
            AnonymousClass066.A00(interfaceC15560fU);
            c17820l42 = null;
        } else {
            AnonymousClass066.A00(c17820l42);
            interfaceC15560fU2 = null;
        }
        int length = objArr.length;
        int i = 0;
        Class<?> cls2 = c17820l42 != null ? c17820l42.A04 : interfaceC15560fU2 != null ? interfaceC15560fU2.getClass() : null;
        Arrays.toString(objArr);
        Object obj = null;
        Object obj2 = null;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < length; i5++) {
            Object obj3 = objArr[i5];
            if (obj3 != null) {
                cls = obj3.getClass();
                if (cls != null) {
                    if (cls.isPrimitive()) {
                        cls.isPrimitive();
                        if (cls == Integer.TYPE || (cls != Long.TYPE && (cls == Character.TYPE || cls == Boolean.TYPE || cls == Byte.TYPE || cls == Short.TYPE || cls == Float.TYPE))) {
                            int i6 = i3 + 1;
                            int iA01 = AnonymousClass001.A01(obj3);
                            if (i3 == 0) {
                                i = iA01;
                            } else {
                                if (i3 != 1) {
                                    C17740kv c17740kv = AbstractC17770ky.A00;
                                    throw AnonymousClass001.A0P(AbstractC10760Rg.A18("Cannot construct ", c17740kv.A04(cls2), " arg[idx:", Integer.toString(i5), "]: ", c17740kv.A04(cls), " with val ", Integer.toString(iA01), "because it has too many int type params!"));
                                }
                                i2 = iA01;
                            }
                            i3 = i6;
                        }
                    }
                    if (cls.isPrimitive()) {
                    }
                }
                C17740kv c17740kv2 = AbstractC17770ky.A00;
                throw AnonymousClass001.A0P(AbstractC10760Rg.A15("Cannot construct ", c17740kv2.A04(cls2), " arg[idx:", Integer.toString(i5), "]: ", c17740kv2.A04(cls), " because because we don't understand the class"));
            }
            cls = null;
            int i7 = i4 + 1;
            if (i4 == 0) {
                obj = obj3;
            } else {
                if (i4 != 1) {
                    C17740kv c17740kv3 = AbstractC17770ky.A00;
                    throw AnonymousClass001.A0P(AbstractC10760Rg.A15("Cannot construct ", c17740kv3.A04(cls2), " arg[idx:", Integer.toString(i5), "]: ", c17740kv3.A04(cls), " because it has too many obj params!"));
                }
                obj2 = obj3;
            }
            i4 = i7;
        }
        if (!z) {
            AnonymousClass066.A00(c17820l42);
            return C17820l4.A01(c17820l42, obj, obj2, i, i2);
        }
        AnonymousClass066.A00(interfaceC15560fU2);
        interfaceC15560fU2.CHY(i, obj, obj2);
        return interfaceC15560fU2;
    }
}
