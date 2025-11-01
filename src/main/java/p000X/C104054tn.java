package p000X;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Future;

/* renamed from: X.4tn */
/* loaded from: classes4.dex */
public final class C104054tn implements InterfaceC55860RrE {
    public final C104064to A00;
    public final Map A01 = new HashMap();

    public C104054tn(C104044tm c104044tm) {
        this.A00 = new C104064to(c104044tm);
    }

    public static final void A00(C51315OqG c51315OqG, C104054tn c104054tn, C52312PkR c52312PkR) {
        Map map = c104054tn.A01;
        C7Bq c7Bq = (C7Bq) map.get(c51315OqG);
        if (c7Bq != null) {
            c7Bq.A01 = null;
            c7Bq.A00 = c52312PkR;
            c7Bq.A02 = true;
            synchronized (c7Bq) {
                c7Bq.notify();
            }
            map.remove(c51315OqG);
        }
    }

    @Override // p000X.InterfaceC55860RrE
    public void AE0(InterfaceC50405ORe interfaceC50405ORe) {
        C61402qR c61402qR;
        C24750yX.A0G(interfaceC50405ORe, 0);
        C51309Oq8 c51309Oq8 = ((C7Bq) interfaceC50405ORe).A03;
        if (c51309Oq8.A0B == null) {
            C51309Oq8.A03(c51309Oq8);
            c51309Oq8.A02.BtI();
            return;
        }
        C104044tm c104044tm = c51309Oq8.A09;
        C7N4 c7n4 = c51309Oq8.A0B;
        if (c7n4 == null) {
            throw AnonymousClass001.A0O();
        }
        if (c7n4 instanceof C7EB) {
            C7EB c7eb = (C7EB) c7n4;
            Future future = c7eb.A01;
            C65532xw c65532xw = c7eb.A00;
            if (future != null && !future.isDone()) {
                future.cancel(true);
            }
            if (c65532xw != null) {
                C1UK c1uk = c104044tm.A00;
                synchronized (c65532xw) {
                    c61402qR = c65532xw.A00;
                }
                if (c61402qR != null) {
                    ((C60192oE) c1uk.A08.get()).A02(c61402qR);
                }
            }
        }
        Object obj = c51309Oq8.A0A;
        synchronized (obj) {
            c51309Oq8.A04 = true;
            obj.notifyAll();
        }
    }

    @Override // p000X.InterfaceC55860RrE
    public InterfaceC50405ORe DBu(C51316OqH c51316OqH, C44926LCt c44926LCt, InterfaceC55930Rsg interfaceC55930Rsg) {
        String str;
        InterfaceC55795Rpp interfaceC55795Rpp;
        C24750yX.A0G(c44926LCt, 0);
        C24750yX.A0G(c51316OqH, 1);
        String str2 = c44926LCt.A03;
        if ((str2 == null || str2.length() == 0) && ((str = c51316OqH.A0A) == null || str.length() == 0)) {
            throw new C52312PkR(null, null, "Empty file key", Collections.emptyMap(), 0, 0L, false, false);
        }
        C51315OqG c51315OqG = new C51315OqG(this);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(c51315OqG);
        if (interfaceC55930Rsg != null) {
            arrayListA0t.add(interfaceC55930Rsg);
        }
        C7Bq c7Bq = new C7Bq(new C51309Oq8(c51316OqH, c44926LCt, new C51314OqF(arrayListA0t), this.A00.A00));
        this.A01.put(c51315OqG, c7Bq);
        C51309Oq8 c51309Oq8 = c7Bq.A03;
        if (!c51309Oq8.A0C && (interfaceC55795Rpp = c51309Oq8.A05) != null) {
            interfaceC55795Rpp.A6u(new RMO(c51309Oq8));
            c51309Oq8.A0C = true;
        }
        c51309Oq8.A02.onStart();
        C51316OqH c51316OqH2 = c51309Oq8.A06;
        OqJ oqJ = c51316OqH2.A08;
        oqJ.A01 = 0;
        oqJ.A00 = oqJ.A02.A02;
        if (c51316OqH2.A0G) {
            C51309Oq8.A04(c51309Oq8);
            return c7Bq;
        }
        C51309Oq8.A05(c51309Oq8, c51316OqH2.A01, false);
        return c7Bq;
    }

    @Override // p000X.InterfaceC55860RrE
    public C53928Qj7 DLF(InterfaceC50405ORe interfaceC50405ORe) throws C52312PkR {
        C7Bq c7Bq;
        C24750yX.A0G(interfaceC50405ORe, 0);
        while (true) {
            c7Bq = (C7Bq) interfaceC50405ORe;
            if (c7Bq.A02) {
                break;
            }
            synchronized (interfaceC50405ORe) {
                try {
                    interfaceC50405ORe.wait();
                } catch (InterruptedException unused) {
                    AnonymousClass001.A16();
                }
            }
        }
        C52312PkR c52312PkR = c7Bq.A00;
        if (c52312PkR != null) {
            throw c52312PkR;
        }
        C53928Qj7 c53928Qj7 = c7Bq.A01;
        if (c53928Qj7 != null) {
            return c53928Qj7;
        }
        throw AnonymousClass001.A0O();
    }
}
