package p000X;

/* renamed from: X.1vZ */
/* loaded from: classes2.dex */
public abstract class AbstractC43451vZ {
    public static final long A00(long j) {
        if (j > 0) {
            return C065606s.A04(C065606s.A06(j, AbstractC065506r.A03(C06q.A07, 999999L)));
        }
        return 0L;
    }

    public static final Object A01(InterfaceC09350Kg interfaceC09350Kg, long j) {
        if (j > 0) {
            String str = C42811uK.__redex_internal_original_name;
            C42811uK c42811uK = new C42811uK(1, C0AV.A02(interfaceC09350Kg));
            c42811uK.A0G();
            if (j < Long.MAX_VALUE) {
                A04(c42811uK.A01).Cu4(c42811uK, j);
            }
            Object objA0F = c42811uK.A0F();
            if (objA0F == C0AY.A02) {
                return objA0F;
            }
        }
        return C0Es.A00;
    }

    public static final Object A02(InterfaceC09350Kg interfaceC09350Kg, long j) {
        Object objA01 = A01(interfaceC09350Kg, A00(j));
        return objA01 != C0AY.A02 ? C0Es.A00 : objA01;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C0AY A03(InterfaceC09350Kg interfaceC09350Kg) {
        C28994Dkk c28994Dkk;
        if (C28994Dkk.A00(3, interfaceC09350Kg)) {
            c28994Dkk = (C28994Dkk) interfaceC09350Kg;
            int i = c28994Dkk.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28994Dkk.A00 = i - Integer.MIN_VALUE;
            } else {
                c28994Dkk = new C28994Dkk(3, interfaceC09350Kg);
            }
        }
        Object obj = c28994Dkk.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c28994Dkk.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            c28994Dkk.A00 = 1;
            String str = C42811uK.__redex_internal_original_name;
            C42811uK c42811uK = new C42811uK(1, C0AV.A02(c28994Dkk));
            c42811uK.A0G();
            if (c42811uK.A0F() == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        throw new C20440pp();
    }

    public static final InterfaceC22154Age A04(InterfaceC09530Lf interfaceC09530Lf) {
        InterfaceC22154Age interfaceC22154Age;
        C0LZ c0lz = interfaceC09530Lf.get(C17K.A00);
        return (!(c0lz instanceof InterfaceC22154Age) || (interfaceC22154Age = (InterfaceC22154Age) c0lz) == null) ? AbstractC119315jt.A00 : interfaceC22154Age;
    }
}
