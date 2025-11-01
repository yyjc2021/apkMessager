package p000X;

import com.facebook.videolite.transcoder.base.composition.MediaEffect;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* renamed from: X.Qaa */
/* loaded from: classes10.dex */
public final class C53763Qaa {
    public HashMap A03 = AnonymousClass001.A0w();
    public HashMap A00 = AnonymousClass001.A0w();
    public HashMap A01 = AnonymousClass001.A0w();
    public HashMap A02 = AnonymousClass001.A0w();

    public static void A00(C51764P1g c51764P1g, PfR pfR, C53763Qaa c53763Qaa, MediaEffect mediaEffect, String str) {
        mediaEffect.A03(c51764P1g);
        mediaEffect.A00 = (Map) c53763Qaa.A02.get(pfR);
        C53906QiN c53906QiN = new C53906QiN(c51764P1g, mediaEffect);
        HashMap map = c53763Qaa.A01;
        AbstractMap abstractMapA10 = map.containsKey(pfR) ? AbstractC50863Ofy.A10(pfR, map) : C18N.A10();
        if (C54044Qmv.A04(pfR, str, map, c53763Qaa.A03)) {
            throw C18O.A0S("Effect id ", str, " already exists");
        }
        abstractMapA10.getClass();
        abstractMapA10.put(str, c53906QiN);
        map.put(pfR, abstractMapA10);
        List listA0t = AnonymousClass001.A0t();
        HashMap map2 = c53763Qaa.A00;
        if (!map2.containsKey(pfR) || (listA0t = AbstractC50863Ofy.A14(pfR, map2)) != null) {
            listA0t.add(c53906QiN);
        }
        map2.put(pfR, listA0t);
    }

    public void A01(C51764P1g c51764P1g, PfR pfR, MediaEffect mediaEffect) {
        A00(c51764P1g, pfR, this, mediaEffect, C18O.A0e());
    }

    public void A02(PfR pfR, MediaEffect mediaEffect) {
        A00(new C51764P1g(TimeUnit.MILLISECONDS, -1L, -1L), pfR, this, mediaEffect, C18O.A0e());
    }

    public void A03(PfR pfR, MediaEffect mediaEffect, String str) {
        A00(new C51764P1g(TimeUnit.MILLISECONDS, -1L, -1L), pfR, this, mediaEffect, str);
    }

    public void A04(C53778Qax c53778Qax) {
        int size;
        AbstractC54086QoK.A09(AbstractC50863Ofy.A1T(AnonymousClass001.A0v(c53778Qax.A04)), null);
        PfR pfR = c53778Qax.A01;
        Iterator itA1E = AbstractC50864Ofz.A1E(c53778Qax.A03.keySet());
        while (itA1E.hasNext()) {
            String strA0h = AnonymousClass001.A0h(itA1E);
            if (C54044Qmv.A04(pfR, strA0h, this.A01, this.A03)) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Effect id ");
                sbA0k.append(strA0h);
                sbA0k.append(" with track type ");
                sbA0k.append(pfR);
                sbA0k.append(" and track name ");
                sbA0k.append(c53778Qax.A02);
                throw AnonymousClass001.A0M(" already exists", sbA0k);
            }
        }
        HashMap map = this.A03;
        AbstractMap abstractMapA10 = AbstractC50863Ofy.A10(pfR, map);
        if (abstractMapA10 == null) {
            abstractMapA10 = AnonymousClass001.A0w();
            size = 0;
        } else {
            size = abstractMapA10.size();
        }
        Collection collectionValues = abstractMapA10.values();
        String str = c53778Qax.A02;
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            if (str.equals(((C53778Qax) it.next()).A02)) {
                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                sbA0k2.append("Track Name ");
                sbA0k2.append(str);
                sbA0k2.append(" with track type ");
                sbA0k2.append(pfR);
                throw AnonymousClass001.A0M(" already exists", sbA0k2);
            }
        }
        Integer numValueOf = Integer.valueOf(size);
        abstractMapA10.put(numValueOf, c53778Qax);
        map.put(pfR, abstractMapA10);
        HashMap map2 = this.A02;
        AbstractMap abstractMapA102 = AbstractC50863Ofy.A10(pfR, map2);
        if (abstractMapA102 == null) {
            abstractMapA102 = AnonymousClass001.A0w();
        }
        abstractMapA102.put(str, numValueOf);
        map2.put(pfR, abstractMapA102);
        Iterator it2 = c53778Qax.A07.iterator();
        while (it2.hasNext()) {
            C53906QiN.A00(it2).A00 = abstractMapA102;
        }
    }
}
