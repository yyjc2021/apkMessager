package p000X;

import android.util.SparseArray;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class K7R implements InterfaceC55966RtO {
    public SparseArray A00;
    public C40211J4z A01;
    public boolean A02;
    public C2D2 A03;

    public static final C2D2 A00(C2D2 c2d2) {
        try {
            if (C2D2.A06(c2d2)) {
                C24750yX.A0F(c2d2);
                if (c2d2.A09() instanceof C2D5) {
                    Object objA09 = c2d2.A09();
                    C24750yX.A0K(objA09, "null cannot be cast to non-null type com.facebook.imagepipeline.image.CloseableStaticBitmap");
                    C2D2 c2d2A00 = ((C2D5) objA09).A00();
                    c2d2.close();
                    return c2d2A00;
                }
            }
            C2D2.A04(c2d2);
            return null;
        } catch (Throwable th) {
            C2D2.A04(c2d2);
            throw th;
        }
    }

    @Override // p000X.InterfaceC55966RtO
    public synchronized boolean AI0(int i) {
        InterfaceC88984Cy interfaceC88984Cy;
        K42 k42;
        C40211J4z c40211J4z = this.A01;
        interfaceC88984Cy = c40211J4z.A02;
        InterfaceC90034Hy interfaceC90034Hy = c40211J4z.A00;
        k42 = new K42();
        k42.A01 = interfaceC90034Hy;
        k42.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return interfaceC88984Cy.contains(k42);
    }

    @Override // p000X.InterfaceC55966RtO
    public synchronized C2D2 Abc() {
        InterfaceC90034Hy interfaceC90034Hy;
        C2D2 c2d2Csn;
        if (!this.A02) {
            return null;
        }
        C40211J4z c40211J4z = this.A01;
        while (true) {
            synchronized (c40211J4z) {
                Iterator it = c40211J4z.A03.iterator();
                if (it.hasNext()) {
                    interfaceC90034Hy = (InterfaceC90034Hy) it.next();
                    it.remove();
                } else {
                    interfaceC90034Hy = null;
                }
            }
            if (interfaceC90034Hy == null) {
                c2d2Csn = null;
                break;
            }
            c2d2Csn = c40211J4z.A02.Csn(interfaceC90034Hy);
            if (c2d2Csn != null) {
                break;
            }
        }
        return A00(c2d2Csn);
    }

    @Override // p000X.InterfaceC55966RtO
    public synchronized C2D2 Ad9(int i) {
        InterfaceC88984Cy interfaceC88984Cy;
        K42 k42;
        C40211J4z c40211J4z = this.A01;
        interfaceC88984Cy = c40211J4z.A02;
        InterfaceC90034Hy interfaceC90034Hy = c40211J4z.A00;
        k42 = new K42();
        k42.A01 = interfaceC90034Hy;
        k42.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return A00(interfaceC88984Cy.AW5(k42));
    }

    @Override // p000X.InterfaceC55966RtO
    public synchronized C2D2 Ant() {
        return A00(C2D2.A02(this.A03));
    }

    @Override // p000X.InterfaceC55966RtO
    public synchronized void C6x(C2D2 c2d2, int i) {
        C2D2 c2d2A03 = null;
        try {
            c2d2A03 = C2D2.A03(AbstractC54852cS.A01(c2d2, C54572by.A03, 0, 0));
            if (c2d2A03 != null) {
                C40211J4z c40211J4z = this.A01;
                InterfaceC88984Cy interfaceC88984Cy = c40211J4z.A02;
                InterfaceC90034Hy interfaceC90034Hy = c40211J4z.A00;
                K42 k42 = new K42();
                k42.A01 = interfaceC90034Hy;
                k42.A00 = i;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C2D2 c2d2ACw = interfaceC88984Cy.ACw(c2d2A03, c40211J4z.A01, k42);
                if (C2D2.A06(c2d2ACw)) {
                    SparseArray sparseArray = this.A00;
                    C2D2.A04((C2D2) sparseArray.get(i));
                    sparseArray.put(i, c2d2ACw);
                }
            }
        } finally {
            C2D2.A04(c2d2A03);
        }
    }

    @Override // p000X.InterfaceC55966RtO
    public synchronized void C70(C2D2 c2d2, int i) {
        try {
            SparseArray sparseArray = this.A00;
            C2D2 c2d22 = (C2D2) sparseArray.get(i);
            if (c2d22 != null) {
                sparseArray.delete(i);
                c2d22.close();
            }
            C2D2 c2d2A03 = null;
            try {
                c2d2A03 = C2D2.A03(AbstractC54852cS.A01(c2d2, C54572by.A03, 0, 0));
                if (c2d2A03 != null) {
                    C2D2.A04(this.A03);
                    C40211J4z c40211J4z = this.A01;
                    InterfaceC88984Cy interfaceC88984Cy = c40211J4z.A02;
                    InterfaceC90034Hy interfaceC90034Hy = c40211J4z.A00;
                    K42 k42 = new K42();
                    k42.A01 = interfaceC90034Hy;
                    k42.A00 = i;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A03 = interfaceC88984Cy.ACw(c2d2A03, c40211J4z.A01, k42);
                }
                C2D2.A04(c2d2A03);
            } catch (Throwable th) {
                C2D2.A04(c2d2A03);
                throw th;
            }
        } catch (Throwable th2) {
        }
    }

    @Override // p000X.InterfaceC55966RtO
    public synchronized void clear() {
        C2D2.A04(this.A03);
        this.A03 = null;
        SparseArray sparseArray = this.A00;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            C2D2.A04((C2D2) sparseArray.valueAt(i));
        }
        sparseArray.clear();
    }
}
