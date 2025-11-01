package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.Nq3 */
/* loaded from: classes9.dex */
public final class C49529Nq3 implements InterfaceC76453fL {
    public static final C48225MwP A05 = new C48225MwP();
    public C45923LmV A03 = null;
    public long A02 = 0;
    public String A04 = null;
    public int A01 = 0;
    public int A00 = 0;

    public C49529Nq3() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC76453fL
    public long AG8() {
        return this.A02;
    }

    @Override // p000X.InterfaceC76453fL
    public int Ay6() {
        return this.A00;
    }

    @Override // p000X.InterfaceC76453fL
    public String B2s() {
        return this.A04;
    }

    @Override // p000X.InterfaceC76453fL
    public int B8S() {
        return this.A01;
    }

    @Override // p000X.InterfaceC76453fL
    public void Cie(InterfaceC58382jU interfaceC58382jU, String str) {
        AbstractC120575mF abstractC120575mF;
        InterfaceC61012pg interfaceC61012pg;
        if (interfaceC58382jU instanceof InterfaceC50833Of3) {
            InterfaceC50833Of3 interfaceC50833Of3 = (InterfaceC50833Of3) interfaceC58382jU;
            Class clsAqU = interfaceC50833Of3.AqU();
            C45923LmV c45923LmV = this.A03;
            boolean z = interfaceC58382jU instanceof AbstractC120575mF;
            if (!clsAqU.isInstance(c45923LmV)) {
                interfaceC61012pg = null;
                if (!z) {
                    interfaceC50833Of3.Cig(null);
                    return;
                }
                abstractC120575mF = (AbstractC120575mF) interfaceC58382jU;
            } else if (!z) {
                interfaceC50833Of3.Cig(clsAqU.cast(c45923LmV));
                return;
            } else {
                abstractC120575mF = (AbstractC120575mF) interfaceC58382jU;
                interfaceC61012pg = (InterfaceC61012pg) clsAqU.cast(c45923LmV);
            }
            abstractC120575mF.A00.A07(interfaceC61012pg, str);
        }
    }

    @Override // p000X.InterfaceC76453fL
    public boolean isValid() {
        throw C0RU.createAndThrow();
    }
}
