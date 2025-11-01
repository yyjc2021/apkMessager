package p000X;

import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.TlR, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59282TlR implements U8U, UAN {
    public InterfaceC78003jp A00;
    public final TKz A03 = new TKz();
    public final TKz A04 = new TKz();
    public int A02 = 0;
    public final TCD A05 = new TCD();
    public int A01 = 1;

    public C57192SiO A00(InterfaceC60127U9r interfaceC60127U9r, C57192SiO c57192SiO) {
        this.A01++;
        C57192SiO c57192SiO2 = new C57192SiO();
        c57192SiO2.A06 = false;
        c57192SiO2.A02 = this;
        c57192SiO2.A04 = c57192SiO;
        c57192SiO2.A00 = interfaceC60127U9r;
        TEd tEd = new TEd(c57192SiO2);
        c57192SiO2.A03 = tEd;
        C59280TlP c59280TlP = new C59280TlP();
        c59280TlP.A00 = this;
        c57192SiO2.A01 = c59280TlP;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (c57192SiO2.A05 == null) {
            TL8 tl8 = new TL8();
            tl8.A03 = false;
            tl8.A02 = tEd;
            tl8.A00 = interfaceC60127U9r;
            TL8.A01(tl8, null);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c57192SiO2.A05 = tl8;
        }
        TKz.A00(this.A04).A00(c57192SiO2.A03);
        return c57192SiO2;
    }

    @Override // p000X.UAN
    public void A3g(InterfaceC60128U9s interfaceC60128U9s, Object obj) {
        TCD tcd;
        C58383TCj c58383TCj;
        this.A02++;
        interfaceC60128U9s.accept(obj);
        TKz tKz = this.A03;
        C30441Nv c30441Nv = tKz.A01;
        tKz.A00 = c30441Nv;
        Iterator it = c30441Nv.iterator();
        while (it.hasNext()) {
            C58379TCf c58379TCf = (C58379TCf) it.next();
            TmQ tmQ = c58379TCf.A02;
            if (tmQ.A00 != null && tmQ.A01.BYc(obj)) {
                TKz.A00(c58379TCf.A01.A00.A02.A03).A00.remove(c58379TCf);
                tmQ.A00 = null;
                c58379TCf.A00.C2c(obj);
            }
        }
        while (true) {
            int i = this.A02 - 1;
            this.A02 = i;
            if (i != 0 || (c58383TCj = (tcd = this.A05).A00) == null) {
                break;
            }
            this.A02 = 1;
            C58383TCj c58383TCj2 = c58383TCj.A00;
            tcd.A00 = c58383TCj2;
            if (c58383TCj2 == null) {
                tcd.A01 = null;
            }
            ((Runnable) c58383TCj.A01).run();
        }
        tKz.A00 = tKz.A01;
    }

    @Override // p000X.U8U
    public void AOu(Object obj) {
        this.A00.AOu(obj);
    }

    @Override // p000X.UAN
    public void BxT(InterfaceC78003jp interfaceC78003jp) {
        this.A00 = interfaceC78003jp;
    }

    @Override // p000X.UAN
    public void CXA() {
        TKz tKz = this.A04;
        C30441Nv c30441Nv = tKz.A01;
        tKz.A00 = c30441Nv;
        Iterator it = c30441Nv.iterator();
        while (it.hasNext()) {
            TEd tEd = (TEd) it.next();
            tEd.A00(tEd.A00);
        }
    }
}
