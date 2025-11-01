package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.7vW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC169187vW {
    public static final ArrayList A00(List list) {
        Integer numValueOf;
        Long l;
        String str;
        if (list == null) {
            str = "Received null message list";
        } else {
            if (!list.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    InterfaceC164647mX interfaceC164647mX = ((C131016Ek) ((InterfaceC21908AcS) it.next())).A00;
                    if (C6EN.A00(interfaceC164647mX)) {
                        C6EP c6ep = (C6EP) interfaceC164647mX.B09(C69P.A00);
                        arrayList.add(Integer.valueOf((c6ep == null || (l = c6ep.A01) == null) ? ((AbstractC187088rA) interfaceC164647mX).A08.hashCode() : (int) l.longValue()));
                    }
                    C24750yX.A0G(interfaceC164647mX, 0);
                    String str2 = ((AbstractC187088rA) interfaceC164647mX).A0A;
                    if (str2 != null && str2.length() != 0 && (numValueOf = Integer.valueOf(str2.hashCode())) != null) {
                        arrayList.add(numValueOf);
                    }
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                return arrayList;
            }
            str = "Received empty message list";
        }
        C18960nH.A0G("SendSpeedLogger", str);
        return null;
    }

    public static final void A01(C4H5 c4h5, String str, String str2, String str3, boolean z) {
        C24750yX.A0G(c4h5, 1);
        if (str == null || str.length() == 0) {
            return;
        }
        int iHashCode = str.hashCode();
        C170907yP c170907yP = new C170907yP();
        c170907yP.A01(iHashCode);
        new C186808qe(str2, 2).invoke(c170907yP);
        c170907yP.A02 = z;
        new C186808qe(str3, 1).invoke(c170907yP);
        c4h5.ARf(new C72k(c170907yP));
    }
}
