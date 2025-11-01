package p000X;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public abstract class RDS implements InterfaceC55746Rnq {
    public static QOF A00(QOF qof, List list) {
        return new QOF(qof.A02, A01(list), qof.A00);
    }

    public static ArrayList A01(List list) {
        int i;
        HashSet hashSetA0x = AnonymousClass001.A0x();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            QXX qxxA0Z = AbstractC50863Ofy.A0Z(it);
            if (qxxA0Z != null && qxxA0Z.A05 == 2) {
                hashSetA0x.add(Integer.toString(qxxA0Z.A04));
            }
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            QXX qxxA0Z2 = AbstractC50863Ofy.A0Z(it2);
            if (qxxA0Z2 == null || (i = qxxA0Z2.A05) != 2) {
                arrayListA0t.add(qxxA0Z2);
            } else {
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                for (C52821Pu0 c52821Pu0 : qxxA0Z2.A0E) {
                    if (c52821Pu0 != null && hashSetA0x.contains(c52821Pu0.A02)) {
                        arrayListA0t2.add(c52821Pu0);
                    }
                }
                int i2 = qxxA0Z2.A04;
                List list2 = qxxA0Z2.A0D;
                List list3 = qxxA0Z2.A0B;
                List list4 = qxxA0Z2.A0C;
                String str = qxxA0Z2.A09;
                String str2 = qxxA0Z2.A0A;
                String str3 = qxxA0Z2.A08;
                boolean z = qxxA0Z2.A0F;
                boolean z2 = qxxA0Z2.A0G;
                arrayListA0t.add(new QXX(str, str2, str3, qxxA0Z2.A07, qxxA0Z2.A06, list2, list3, list4, arrayListA0t2, qxxA0Z2.A01, qxxA0Z2.A00, i2, i, qxxA0Z2.A03, qxxA0Z2.A02, z, z2));
            }
        }
        return arrayListA0t;
    }

    public static void A02(QXX qxx, AbstractCollection abstractCollection, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        int i = qxx.A04;
        List list = qxx.A0B;
        List list2 = qxx.A0C;
        List list3 = qxx.A0E;
        String str = qxx.A09;
        String str2 = qxx.A0A;
        String str3 = qxx.A08;
        boolean z = qxx.A0F;
        boolean z2 = qxx.A0G;
        int i2 = qxx.A03;
        int i3 = qxx.A02;
        abstractCollection.add(new QXX(str, str2, str3, qxx.A07, qxx.A06, arrayList, list, list2, list3, qxx.A01, qxx.A00, i, 2, i2, i3, z, z2));
    }
}
