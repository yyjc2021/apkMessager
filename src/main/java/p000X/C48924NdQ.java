package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.NdQ */
/* loaded from: classes9.dex */
public final class C48924NdQ implements InterfaceC102574qc {
    public C79B A00;

    public static void A00(C06A c06a, InterfaceC50857OfT interfaceC50857OfT, C48924NdQ c48924NdQ) {
        Set setKeySet = c06a.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (c06a.size() > 999) {
            AbstractC155937Tf.A00(c06a, new C50239OHz(interfaceC50857OfT, c48924NdQ, 0));
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(AbstractC93724aA.A00(836));
        AbstractC123895sO.A00(sbA0k, setKeySet.size());
        InterfaceC44831L7o interfaceC44831L7oCiQ = interfaceC50857OfT.CiQ(AnonymousClass001.A0e(")", sbA0k));
        Iterator it = setKeySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            interfaceC44831L7oCiQ.ABy(i, AnonymousClass001.A0h(it));
            i++;
        }
        try {
            C24750yX.A0G(interfaceC44831L7oCiQ, 0);
            int iA00 = AbstractC103224s9.A00(interfaceC44831L7oCiQ, "work_spec_id");
            if (iA00 != -1) {
                while (interfaceC44831L7oCiQ.DD4()) {
                    ArrayList arrayList = (ArrayList) c06a.get(interfaceC44831L7oCiQ.BIV(iA00));
                    if (arrayList != null) {
                        byte[] blob = interfaceC44831L7oCiQ.getBlob(0);
                        C101854pJ c101854pJ = C101854pJ.A01;
                        arrayList.add(AbstractC101874pL.A00(blob));
                    }
                }
            }
        } finally {
            interfaceC44831L7oCiQ.close();
        }
    }

    public static void A01(C06A c06a, InterfaceC50857OfT interfaceC50857OfT, C48924NdQ c48924NdQ) {
        Set setKeySet = c06a.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (c06a.size() > 999) {
            AbstractC155937Tf.A00(c06a, new C50239OHz(interfaceC50857OfT, c48924NdQ, 1));
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(AbstractC93724aA.A00(837));
        AbstractC123895sO.A00(sbA0k, setKeySet.size());
        InterfaceC44831L7o interfaceC44831L7oCiQ = interfaceC50857OfT.CiQ(AnonymousClass001.A0e(")", sbA0k));
        Iterator it = setKeySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            interfaceC44831L7oCiQ.ABy(i, AnonymousClass001.A0h(it));
            i++;
        }
        try {
            C24750yX.A0G(interfaceC44831L7oCiQ, 0);
            int iA00 = AbstractC103224s9.A00(interfaceC44831L7oCiQ, "work_spec_id");
            if (iA00 != -1) {
                while (interfaceC44831L7oCiQ.DD4()) {
                    ArrayList arrayList = (ArrayList) c06a.get(interfaceC44831L7oCiQ.BIV(iA00));
                    if (arrayList != null) {
                        arrayList.add(interfaceC44831L7oCiQ.BIV(0));
                    }
                }
            }
        } finally {
            interfaceC44831L7oCiQ.close();
        }
    }
}
