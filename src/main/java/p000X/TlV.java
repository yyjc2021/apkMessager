package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TlV implements U8V {

    /* renamed from: $t */
    public final int f3415$t;
    public final Object A00;

    public TlV(Object obj, int i) {
        this.f3415$t = i;
        this.A00 = obj;
    }

    @Override // p000X.U8V
    public InterfaceC78003jp ARb(InterfaceC78003jp interfaceC78003jp) {
        InterfaceC60128U9s c59284TlT;
        switch (this.f3415$t) {
            case 0:
                InterfaceC78003jp interfaceC78003jpARb = interfaceC78003jp;
                U8V[] u8vArr = (U8V[]) this.A00;
                int length = u8vArr.length;
                while (true) {
                    length--;
                    if (length < 0) {
                        return interfaceC78003jpARb;
                    }
                    interfaceC78003jpARb = u8vArr[length].ARb(interfaceC78003jpARb);
                }
            case 1:
                UAN[] uanArr = (UAN[]) this.A00;
                C59291Tlf c59291Tlf = new C59291Tlf();
                c59291Tlf.A01 = interfaceC78003jp;
                InterfaceC60128U9s c59283TlS = new C59283TlS(c59291Tlf);
                int i = 2;
                do {
                    c59284TlT = new C59284TlT(c59283TlS, c59291Tlf, uanArr[i]);
                    i--;
                    c59283TlS = c59284TlT;
                } while (i >= 0);
                c59291Tlf.A00 = c59284TlT;
                int i2 = 0;
                do {
                    uanArr[i2].BxT(c59291Tlf);
                    i2++;
                } while (i2 < 3);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c59291Tlf;
            default:
                TM3 tm3 = (TM3) this.A00;
                C59290Tle c59290Tle = new C59290Tle();
                c59290Tle.A00 = interfaceC78003jp;
                c59290Tle.A01 = tm3;
                return c59290Tle;
        }
    }
}
