package p000X;

import java.io.InputStream;
import redex.C$StoreFenceHelper;

/* renamed from: X.2Do */
/* loaded from: classes2.dex */
public final class C48882Do implements InterfaceC75693dT {
    @Override // p000X.InterfaceC75693dT
    public C4LQ AMc(C2C8 c2c8, C2CF c2cf, InterfaceC75343ct interfaceC75343ct, int i) {
        String str;
        C24750yX.A0G(c2cf, 0);
        InputStream inputStreamA06 = c2cf.A06();
        if (inputStreamA06 != null) {
            byte[] bArrA01 = AbstractC112445Ot.A01(inputStreamA06);
            C24750yX.A0C(bArrA01);
            str = new String(bArrA01, AnonymousClass062.A05);
        } else {
            str = null;
        }
        C32O c32o = new C32O();
        c32o.A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c32o;
    }
}
