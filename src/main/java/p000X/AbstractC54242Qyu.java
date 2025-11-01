package p000X;

import android.net.Uri;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.Qyu, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC54242Qyu implements InterfaceC56106Rw6, InterfaceC165167nT {
    public int A00;
    public int A01;
    public InterfaceC165157nS A02;
    public byte[] A03;

    public static void A01(InterfaceC162857jV interfaceC162857jV, String str, Map map) {
        List list = (List) map.get(str);
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC162857jV.CbH(str, list.get(0));
    }

    public final void A02(InterfaceC165187nV interfaceC165187nV) {
        InterfaceC165157nS interfaceC165157nS = this.A02;
        if (interfaceC165157nS == null || interfaceC165187nV == null) {
            return;
        }
        Map mapBAo = interfaceC165157nS.BAo();
        C24750yX.A0C(mapBAo);
        String strA00 = AbstractC93724aA.A00(1723);
        List listA0y = AbstractC44810L6p.A0y(strA00, mapBAo);
        if (listA0y != null && !listA0y.isEmpty()) {
            interfaceC165187nV.CbH(strA00, listA0y.get(0));
        }
        A01(interfaceC165187nV, AbstractC93724aA.A00(1722), mapBAo);
        List listA01 = AbstractC142016kf.A01("X-FB-Connection-Quality", mapBAo, true);
        if (listA01 != null && !listA01.isEmpty()) {
            interfaceC165187nV.CbH("X-FB-Connection-Quality", listA01.get(0));
        }
        A01(interfaceC165187nV, AbstractC93724aA.A00(501), mapBAo);
        A01(interfaceC165187nV, "x-bwe-mean", mapBAo);
        A01(interfaceC165187nV, "x-bwe-std-dev", mapBAo);
        A01(interfaceC165187nV, "x-fb-next-valid-segment-id", mapBAo);
        A01(interfaceC165187nV, AbstractC93724aA.A00(500), mapBAo);
        Iterator itA12 = AnonymousClass001.A12(mapBAo);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            Object key = entryA13.getKey();
            C24750yX.A0C(key);
            String str = (String) key;
            Object value = entryA13.getValue();
            C24750yX.A0C(value);
            List list = (List) value;
            if (!list.isEmpty() && (AbstractC18140lj.A0d(str, "x-fb-dynamic-", false) || AbstractC18140lj.A0d(str, "x-fb-ull-", false))) {
                interfaceC165187nV.CbH(str, list.get(0));
            }
        }
        String strA002 = AbstractC93724aA.A00(1721);
        List listA0y2 = AbstractC44810L6p.A0y(strA002, mapBAo);
        if (listA0y2 == null || listA0y2.isEmpty()) {
            return;
        }
        interfaceC165187nV.CbH(strA002, listA0y2.get(0));
    }

    public boolean A03() {
        int i = this.A01;
        return i >= 0 && i == this.A00;
    }

    @Override // p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
    public /* synthetic */ Map BAo() {
        return Collections.emptyMap();
    }

    @Override // p000X.InterfaceC56106Rw6
    public Uri BME() {
        InterfaceC165157nS interfaceC165157nS = this.A02;
        if (interfaceC165157nS == null) {
            return null;
        }
        return interfaceC165157nS.BME();
    }

    @Override // p000X.InterfaceC165167nT
    public void D68() {
    }

    @Override // p000X.InterfaceC165167nT
    public void D69() {
    }
}
