package p000X;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.OqF, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51314OqF implements InterfaceC56120RwL {
    public final Iterable A00;
    public final AtomicBoolean A01 = AbstractC93744aC.A10();

    public C51314OqF(Iterable iterable) {
        this.A00 = iterable;
    }

    @Override // p000X.InterfaceC56120RwL
    public void BsM(long j) {
        for (InterfaceC55930Rsg interfaceC55930Rsg : this.A00) {
            if (interfaceC55930Rsg instanceof InterfaceC56120RwL) {
                ((InterfaceC56120RwL) interfaceC55930Rsg).BsM(j);
            }
        }
    }

    @Override // p000X.InterfaceC55930Rsg
    public void BtI() {
        if (AbstractC50863Ofy.A1V(this.A01)) {
            return;
        }
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((InterfaceC55930Rsg) it.next()).BtI();
        }
    }

    @Override // p000X.InterfaceC55930Rsg
    public void Bwf(C53928Qj7 c53928Qj7) {
        C24750yX.A0G(c53928Qj7, 0);
        if (AbstractC50863Ofy.A1V(this.A01)) {
            return;
        }
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((InterfaceC55930Rsg) it.next()).Bwf(c53928Qj7);
        }
    }

    @Override // p000X.InterfaceC56120RwL
    public void C4J(Exception exc, String str, String str2, Map map, int i, long j, boolean z) {
        AbstractC22360AkL.A1N(str, str2);
        for (InterfaceC55930Rsg interfaceC55930Rsg : this.A00) {
            if (interfaceC55930Rsg instanceof InterfaceC56120RwL) {
                ((InterfaceC56120RwL) interfaceC55930Rsg).C4J(exc, str, str2, map, i, j, z);
            }
        }
    }

    @Override // p000X.InterfaceC55930Rsg
    public void C4V(C52312PkR c52312PkR) {
        C24750yX.A0G(c52312PkR, 0);
        if (AbstractC50863Ofy.A1V(this.A01)) {
            return;
        }
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((InterfaceC55930Rsg) it.next()).C4V(c52312PkR);
        }
    }

    @Override // p000X.InterfaceC56120RwL
    public void C5t(String str, Map map) {
        for (InterfaceC55930Rsg interfaceC55930Rsg : this.A00) {
            if (interfaceC55930Rsg instanceof InterfaceC56120RwL) {
                ((InterfaceC56120RwL) interfaceC55930Rsg).C5t(str, map);
            }
        }
    }

    @Override // p000X.InterfaceC56120RwL
    public void C5u(String str, Map map, boolean z) {
        for (InterfaceC55930Rsg interfaceC55930Rsg : this.A00) {
            if (interfaceC55930Rsg instanceof InterfaceC56120RwL) {
                ((InterfaceC56120RwL) interfaceC55930Rsg).C5u(str, map, z);
            }
        }
    }

    @Override // p000X.InterfaceC55930Rsg
    public void CMr(float f) {
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((InterfaceC55930Rsg) it.next()).CMr(f);
        }
    }

    @Override // p000X.InterfaceC56120RwL
    public void CTI(long j, boolean z) {
        for (InterfaceC55930Rsg interfaceC55930Rsg : this.A00) {
            if (interfaceC55930Rsg instanceof InterfaceC56120RwL) {
                ((InterfaceC56120RwL) interfaceC55930Rsg).CTI(j, z);
            }
        }
    }

    @Override // p000X.InterfaceC56120RwL
    public void CTN(String str, Map map) {
        for (InterfaceC55930Rsg interfaceC55930Rsg : this.A00) {
            if (interfaceC55930Rsg instanceof InterfaceC56120RwL) {
                ((InterfaceC56120RwL) interfaceC55930Rsg).CTN(str, map);
            }
        }
    }

    @Override // p000X.InterfaceC56120RwL
    public void CbM(QPH qph) {
        for (InterfaceC55930Rsg interfaceC55930Rsg : this.A00) {
            if (interfaceC55930Rsg instanceof InterfaceC56120RwL) {
                ((InterfaceC56120RwL) interfaceC55930Rsg).CbM(qph);
            }
        }
    }

    @Override // p000X.InterfaceC55930Rsg
    public void onStart() {
        this.A01.set(false);
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((InterfaceC55930Rsg) it.next()).onStart();
        }
    }
}
