package p000X;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.6g3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C139536g3 implements InterfaceC165187nV {
    public List A00 = new ArrayList();
    public final InterfaceC161377h1 A01 = new C139546g4(this);
    public final boolean A02;

    public C139536g3(boolean z) {
        this.A02 = z;
    }

    public final void A00(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        this.A00 = arrayList;
    }

    @Override // p000X.InterfaceC55897Rrz
    public void BsL(InterfaceC56106Rw6 interfaceC56106Rw6, C6OB c6ob, int i, boolean z) {
        C24750yX.A0G(interfaceC56106Rw6, 0);
        C24750yX.A0G(c6ob, 1);
        if (this.A02) {
            Iterator it = this.A00.iterator();
            while (it.hasNext()) {
                ((InterfaceC55897Rrz) it.next()).BsL(interfaceC56106Rw6, c6ob, i, z);
            }
        } else {
            synchronized (this) {
                Iterator it2 = this.A00.iterator();
                while (it2.hasNext()) {
                    ((InterfaceC165187nV) it2.next()).BsL(interfaceC56106Rw6, c6ob, i, z);
                }
            }
        }
    }

    @Override // p000X.InterfaceC165187nV
    public void C64(EnumC139586g8 enumC139586g8, long j, long j2, long j3) {
        C24750yX.A0G(enumC139586g8, 0);
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((InterfaceC165187nV) it.next()).C64(enumC139586g8, j, j2, j3);
        }
    }

    @Override // p000X.InterfaceC165187nV
    public void C65(long j, long j2) {
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((InterfaceC165187nV) it.next()).C65(j, j2);
        }
    }

    @Override // p000X.InterfaceC165187nV
    public void CPp() {
        if (this.A02) {
            Iterator it = this.A00.iterator();
            while (it.hasNext()) {
                ((InterfaceC165187nV) it.next()).CPp();
            }
        } else {
            synchronized (this) {
                Iterator it2 = this.A00.iterator();
                while (it2.hasNext()) {
                    ((InterfaceC165187nV) it2.next()).CPp();
                }
            }
        }
    }

    @Override // p000X.InterfaceC165187nV
    public void CbC() {
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((InterfaceC165187nV) it.next()).CbC();
        }
    }

    @Override // p000X.InterfaceC55897Rrz
    public void CbD(InterfaceC56106Rw6 interfaceC56106Rw6, C6OB c6ob, boolean z) {
        C24750yX.A0G(interfaceC56106Rw6, 0);
        C24750yX.A0G(c6ob, 1);
        if (this.A02) {
            Iterator it = this.A00.iterator();
            while (it.hasNext()) {
                ((InterfaceC55897Rrz) it.next()).CbD(interfaceC56106Rw6, c6ob, z);
            }
        } else {
            synchronized (this) {
                Iterator it2 = this.A00.iterator();
                while (it2.hasNext()) {
                    ((InterfaceC165187nV) it2.next()).CbD(interfaceC56106Rw6, c6ob, z);
                }
            }
        }
    }

    @Override // p000X.InterfaceC165187nV
    public void CbE(IOException iOException) {
        C24750yX.A0G(iOException, 0);
        if (this.A02) {
            Iterator it = this.A00.iterator();
            while (it.hasNext()) {
                ((InterfaceC165187nV) it.next()).CbE(iOException);
            }
        } else {
            synchronized (this) {
                Iterator it2 = this.A00.iterator();
                while (it2.hasNext()) {
                    ((InterfaceC165187nV) it2.next()).CbE(iOException);
                }
            }
        }
    }

    @Override // p000X.InterfaceC162857jV
    public void CbH(String str, Object obj) {
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((InterfaceC162857jV) it.next()).CbH(str, obj);
        }
    }

    @Override // p000X.InterfaceC55897Rrz
    public void CbI(InterfaceC56106Rw6 interfaceC56106Rw6, C6OB c6ob, boolean z) {
    }

    @Override // p000X.InterfaceC165187nV
    public void CbJ(C6OB c6ob, EnumC139586g8 enumC139586g8) {
        C24750yX.A0G(c6ob, 0);
        C24750yX.A0G(enumC139586g8, 1);
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((InterfaceC165187nV) it.next()).CbJ(c6ob, enumC139586g8);
        }
    }

    @Override // p000X.InterfaceC55897Rrz
    public void CbL(InterfaceC56106Rw6 interfaceC56106Rw6, C6OB c6ob, boolean z) {
        C24750yX.A0G(interfaceC56106Rw6, 0);
        C24750yX.A0G(c6ob, 1);
        if (this.A02) {
            Iterator it = this.A00.iterator();
            while (it.hasNext()) {
                ((InterfaceC55897Rrz) it.next()).CbL(interfaceC56106Rw6, c6ob, z);
            }
        } else {
            synchronized (this) {
                Iterator it2 = this.A00.iterator();
                while (it2.hasNext()) {
                    ((InterfaceC165187nV) it2.next()).CbL(interfaceC56106Rw6, c6ob, z);
                }
            }
        }
    }

    @Override // p000X.InterfaceC165187nV
    public void Cxk(long j) {
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((InterfaceC165187nV) it.next()).Cxk(j);
        }
    }

    @Override // p000X.InterfaceC165187nV
    public void Cyb(String str) {
        C24750yX.A0G(str, 0);
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((InterfaceC165187nV) it.next()).Cyb(str);
        }
    }

    @Override // p000X.InterfaceC165187nV
    public void D5W(int i) {
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((InterfaceC165187nV) it.next()).D5W(i);
        }
    }
}
