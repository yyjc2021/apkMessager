package p000X;

import java.io.IOException;

/* renamed from: X.6KF, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6KF implements InterfaceC55601RlO {
    public final C6KE A00;
    public final C6K7 A01;
    public final boolean A02;
    public final Object A03;

    public C6KF(C6KE c6ke, C6K7 c6k7, Object obj, boolean z) {
        this.A01 = c6k7;
        this.A00 = c6ke;
        this.A03 = obj;
        this.A02 = z;
    }

    @Override // p000X.InterfaceC55601RlO
    public InterfaceC56015RuL AJT(C6PI c6pi) throws Exception {
        C116975eZ c116975eZ = c6pi.A04;
        if (c116975eZ == null) {
            AbstractC116205dI.A01(c116975eZ);
            throw C0RU.createAndThrow();
        }
        String str = c116975eZ.A03;
        InterfaceC165207nX interfaceC165207nXA01 = null;
        try {
            C118085gw c118085gw = C118085gw.A06;
            boolean z = this.A02;
            interfaceC165207nXA01 = c118085gw.A01(this.A00.A00, this.A01, C0RG.A01, str, z);
            AbstractC115865ce.A01("configureCodec");
            interfaceC165207nXA01.AHZ(c6pi.A00, c6pi.A01, c6pi.A02, this.A03);
            AbstractC115865ce.A00();
            AbstractC115865ce.A01("startCodec");
            interfaceC165207nXA01.start();
            AbstractC115865ce.A00();
            C6PR c6pr = new C6PR();
            c6pr.A00 = interfaceC165207nXA01;
            c6pr.A02 = str;
            c6pr.A01 = this;
            return c6pr;
        } catch (C52306PkL e) {
            if (interfaceC165207nXA01 != null) {
                interfaceC165207nXA01.release();
            }
            throw new IOException(e);
        } catch (Exception e2) {
            if (interfaceC165207nXA01 != null) {
                interfaceC165207nXA01.release();
            }
            throw e2;
        }
    }
}
