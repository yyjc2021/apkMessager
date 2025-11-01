package p000X;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* renamed from: X.R4g, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54404R4g implements InterfaceC88984Cy {
    public InterfaceC90384Js A00;
    public C52881Pv3 A01;
    public C4C6 A02;
    public C2DR A03;
    public long A04;

    private synchronized void A00() {
        if (this.A04 + this.A03.A05 <= SystemClock.uptimeMillis()) {
            this.A04 = SystemClock.uptimeMillis();
            C2DR c2dr = (C2DR) this.A00.get();
            C0CO.A03(c2dr, "supplier returned null");
            this.A03 = c2dr;
            C52881Pv3 c52881Pv3 = this.A01;
            int i = c2dr.A02;
            synchronized (c52881Pv3) {
                c52881Pv3.A02 = i;
            }
        }
    }

    @Override // p000X.InterfaceC88864Cj
    public C2D2 ACv(C2D2 c2d2, Object obj) {
        A00();
        ACw(c2d2, null, obj);
        return c2d2;
    }

    @Override // p000X.InterfaceC88984Cy
    public C2D2 ACw(C2D2 c2d2, InterfaceC88644Bd interfaceC88644Bd, Object obj) {
        int sizeInBytes = ((C4LQ) c2d2.A09()).getSizeInBytes();
        C52881Pv3 c52881Pv3 = this.A01;
        BTF btf = new BTF(c2d2, sizeInBytes);
        if (obj == null) {
            throw AnonymousClass001.A0R(AnonymousClass000.A00(245));
        }
        synchronized (c52881Pv3) {
            c52881Pv3.A03++;
            c52881Pv3.A01 += c52881Pv3.A00(obj, btf);
            Object objPut = c52881Pv3.A04.put(obj, btf);
            if (objPut != null) {
                c52881Pv3.A01 -= c52881Pv3.A00(obj, objPut);
            }
        }
        c52881Pv3.A02(c52881Pv3.A02);
        return c2d2;
    }

    @Override // p000X.InterfaceC88864Cj
    public boolean AI2(InterfaceC75593dJ interfaceC75593dJ) {
        C52881Pv3 c52881Pv3 = this.A01;
        synchronized (c52881Pv3) {
            Iterator itA0t = C18O.A0t(c52881Pv3.A04);
            while (itA0t.hasNext()) {
                if (interfaceC75593dJ.apply(itA0t.next())) {
                    return true;
                }
            }
            return false;
        }
    }

    @Override // p000X.InterfaceC88864Cj
    public C2D2 AW5(Object obj) {
        A00();
        BTF btf = (BTF) this.A01.A01(obj);
        if (btf == null) {
            return null;
        }
        return (C2D2) btf.A01;
    }

    @Override // p000X.InterfaceC88984Cy
    public int An4() {
        return 0;
    }

    @Override // p000X.InterfaceC88984Cy
    public int An5() {
        return 0;
    }

    @Override // p000X.InterfaceC88984Cy
    public int Asj() {
        int i;
        C52881Pv3 c52881Pv3 = this.A01;
        synchronized (c52881Pv3) {
            i = c52881Pv3.A01;
        }
        return i;
    }

    @Override // p000X.InterfaceC88984Cy
    public C2DR Ayo() {
        return this.A03;
    }

    @Override // p000X.InterfaceC88864Cj
    public int Co9(InterfaceC75593dJ interfaceC75593dJ) {
        LinkedHashMap linkedHashMap;
        A00();
        C52881Pv3 c52881Pv3 = this.A01;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        synchronized (c52881Pv3) {
            linkedHashMap = c52881Pv3.A04;
            Iterator itA0t = C18O.A0t(linkedHashMap);
            while (itA0t.hasNext()) {
                Object next = itA0t.next();
                if (interfaceC75593dJ.apply(next)) {
                    arrayListA0t.add(next);
                }
            }
        }
        Iterator it = arrayListA0t.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next2 = it.next();
            synchronized (c52881Pv3) {
                BTF btf = (BTF) linkedHashMap.remove(next2);
                if (btf != null) {
                    c52881Pv3.A01 -= c52881Pv3.A00(next2, btf);
                    c52881Pv3.A00++;
                    i++;
                }
            }
        }
        return i;
    }

    @Override // p000X.InterfaceC88984Cy
    public C2D2 Csn(Object obj) {
        return AW5(obj);
    }

    @Override // p000X.C4EC
    public void DG0(C4K0 c4k0) {
        int i;
        A00();
        double dBLC = this.A02.BLC(c4k0);
        C52881Pv3 c52881Pv3 = this.A01;
        synchronized (c52881Pv3) {
            i = c52881Pv3.A01;
        }
        c52881Pv3.A02((int) (i * (1.0d - dBLC)));
    }

    @Override // p000X.InterfaceC88864Cj
    public boolean contains(Object obj) {
        return this.A01.A01(obj) != null;
    }

    @Override // p000X.InterfaceC88864Cj
    public synchronized int getCount() {
        int i;
        C52881Pv3 c52881Pv3 = this.A01;
        synchronized (c52881Pv3) {
            try {
                i = c52881Pv3.A03 - c52881Pv3.A00;
            } finally {
            }
        }
        return i;
    }

    @Override // p000X.InterfaceC88864Cj
    public int getSizeInBytes() {
        int i;
        C52881Pv3 c52881Pv3 = this.A01;
        synchronized (c52881Pv3) {
            i = c52881Pv3.A01;
        }
        return i;
    }
}
