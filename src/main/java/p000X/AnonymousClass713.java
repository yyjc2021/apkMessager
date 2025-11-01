package p000X;

/* renamed from: X.713 */
/* loaded from: classes4.dex */
public final class AnonymousClass713 {
    public final C273418w A00 = C273518x.A00(131160);

    public long A00(InterfaceC164647mX interfaceC164647mX) {
        C6DY c6dy;
        if (interfaceC164647mX == null || A01(interfaceC164647mX) || (c6dy = (C6DY) interfaceC164647mX.B09(C68I.A00)) == null) {
            return 2147483647L;
        }
        Long l = c6dy.A01;
        if (l != null) {
            long jLongValue = l.longValue();
            if (jLongValue > 0) {
                return jLongValue - C273418w.A00(this.A00);
            }
        }
        Long l2 = c6dy.A02;
        if (l2 != null) {
            return l2.longValue();
        }
        return 0L;
    }

    public boolean A01(InterfaceC164647mX interfaceC164647mX) {
        Long lA0Z;
        if (interfaceC164647mX == null || !A03(interfaceC164647mX)) {
            return true;
        }
        if ((C6E4.A02(interfaceC164647mX) && ((C6DY) interfaceC164647mX.B09(C68I.A00)) == null) || C6E4.A00(interfaceC164647mX)) {
            return true;
        }
        C6DY c6dy = (C6DY) interfaceC164647mX.B09(C68I.A00);
        if (c6dy == null) {
            lA0Z = C18O.A0Z();
        } else {
            lA0Z = c6dy.A02;
            if (lA0Z == null) {
                return false;
            }
        }
        return lA0Z.longValue() == 1;
    }

    public boolean A02(InterfaceC164647mX interfaceC164647mX) {
        return !A01(interfaceC164647mX) && A00(interfaceC164647mX) <= 0;
    }

    public boolean A03(InterfaceC164647mX interfaceC164647mX) {
        Long l;
        C24750yX.A0G(interfaceC164647mX, 0);
        C6DY c6dy = (C6DY) interfaceC164647mX.B09(C68I.A00);
        if (c6dy == null) {
            l = 0L;
        } else {
            l = c6dy.A02;
            if (l == null) {
                return false;
            }
        }
        return l.longValue() != 0;
    }
}
