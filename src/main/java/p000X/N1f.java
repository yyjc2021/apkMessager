package p000X;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.LinkedBlockingDeque;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class N1f {
    public final C47998Mro A00 = new C47998Mro();

    public C46776MPi A00() {
        C48151Muk c48151Muk;
        C48151Muk c48151Muk2;
        C46819MRj c46819MRj = this.A00.A00;
        LinkedBlockingDeque linkedBlockingDeque = new LinkedBlockingDeque();
        C48151Muk c48151Muk3 = c46819MRj.A00;
        Iterator itA0u = C18O.A0u(c48151Muk3.A01);
        while (itA0u.hasNext()) {
            C48151Muk c48151Muk4 = (C48151Muk) itA0u.next();
            c48151Muk4.A03 = c48151Muk3;
            linkedBlockingDeque.add(c48151Muk4);
        }
        while (!linkedBlockingDeque.isEmpty()) {
            C48151Muk c48151Muk5 = (C48151Muk) linkedBlockingDeque.remove();
            Iterator itA0v = C18O.A0v(c48151Muk5.A01);
            while (itA0v.hasNext()) {
                Object next = itA0v.next();
                C48151Muk c48151Muk6 = (C48151Muk) c48151Muk5.A01.get(next);
                if (c48151Muk6 == null && (c48151Muk2 = c48151Muk5.A04) != null) {
                    c48151Muk6 = c48151Muk2;
                }
                linkedBlockingDeque.add(c48151Muk6);
                C48151Muk c48151Muk7 = c48151Muk5.A03;
                while (c48151Muk7.A01.get(next) == null && c48151Muk7.A04 == null) {
                    c48151Muk7 = c48151Muk7.A03;
                }
                C48151Muk c48151Muk8 = (C48151Muk) c48151Muk7.A01.get(next);
                if (c48151Muk8 == null && (c48151Muk = c48151Muk7.A04) != null) {
                    c48151Muk8 = c48151Muk;
                }
                c48151Muk6.A03 = c48151Muk8;
                Collection collectionEmptyList = c48151Muk8.A02;
                if (collectionEmptyList == null) {
                    collectionEmptyList = Collections.emptyList();
                }
                for (Object obj : collectionEmptyList) {
                    Set treeSet = c48151Muk6.A02;
                    if (treeSet == null) {
                        treeSet = new TreeSet();
                        c48151Muk6.A02 = treeSet;
                    }
                    treeSet.add(obj);
                }
            }
        }
        C46776MPi c46776MPi = new C46776MPi();
        c46776MPi.A00 = c46819MRj;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c46776MPi;
    }

    public void A01(String str) {
        C46819MRj c46819MRj = this.A00.A00;
        if (str.isEmpty()) {
            return;
        }
        C48151Muk c48151Muk = c46819MRj.A00;
        C48151Muk c48151Muk2 = c48151Muk;
        for (char lowerCase : str.toCharArray()) {
            if (c46819MRj.A01.A00) {
                lowerCase = Character.toLowerCase(lowerCase);
            }
            Character chValueOf = Character.valueOf(lowerCase);
            c48151Muk = (C48151Muk) c48151Muk.A01.get(chValueOf);
            if (c48151Muk == null) {
                int i = c48151Muk2.A00 + 1;
                c48151Muk = new C48151Muk();
                c48151Muk.A01 = AnonymousClass001.A0w();
                c48151Muk.A00 = i;
                c48151Muk.A04 = i == 0 ? c48151Muk : null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c48151Muk2.A01.put(chValueOf, c48151Muk);
            }
            c48151Muk2 = c48151Muk;
        }
        O6H o6h = new O6H();
        o6h.A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Set treeSet = c48151Muk.A02;
        if (treeSet == null) {
            treeSet = new TreeSet();
            c48151Muk.A02 = treeSet;
        }
        treeSet.add(o6h);
    }
}
