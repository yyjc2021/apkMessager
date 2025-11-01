package p000X;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public final class HYN {
    public final S1F A00;
    public final HYE A01;
    public final Map A02;
    public final Map A03;
    public final Map A04;
    public final Map A05;
    public final Map A06;
    public final Map A07;
    public final Map A08;
    public final Map A09;

    public HYN(S1F s1f, HYE hye, Map map, Map map2, Map map3, Map map4, Map map5, Map map6, Map map7, Map map8) {
        this.A08 = map;
        this.A05 = map2;
        this.A09 = map3;
        this.A04 = map4;
        this.A03 = map5;
        this.A01 = hye;
        this.A06 = map6;
        this.A07 = map7;
        this.A02 = map8;
        this.A00 = s1f;
    }

    public HYN A00(HYE hye) {
        if (hye != null) {
            Map map = hye.A00;
            if (!map.isEmpty()) {
                HYE hye2 = this.A01;
                C24750yX.A0G(hye2, 0);
                return new HYN(this.A00, new HYE(C05A.A05(hye2.A00, map)), this.A08, this.A05, this.A09, this.A04, this.A03, this.A06, this.A07, this.A02);
            }
        }
        return this;
    }

    public HYN A01(List list) {
        if (list.isEmpty()) {
            return this;
        }
        HashMap map = new HashMap(this.A03);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C40750JQu c40750JQu = (C40750JQu) it.next();
            map.put(c40750JQu.A01, c40750JQu);
        }
        Map map2 = this.A08;
        Map map3 = this.A05;
        Map map4 = this.A09;
        Map map5 = this.A04;
        return new HYN(this.A00, this.A01, map2, map3, map4, map5, map, this.A06, this.A07, this.A02);
    }

    public HYN A02(List list) {
        if (list == null || list.isEmpty()) {
            return this;
        }
        HashMap map = new HashMap(this.A07);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            JSJ jsj = (JSJ) it.next();
            map.put(jsj.A02, jsj);
        }
        Map map2 = this.A08;
        Map map3 = this.A05;
        Map map4 = this.A09;
        Map map5 = this.A04;
        Map map6 = this.A03;
        return new HYN(this.A00, this.A01, map2, map3, map4, map5, map6, this.A06, map, this.A02);
    }

    public HYN A03(Map map) {
        if (map.isEmpty()) {
            return this;
        }
        HashMap map2 = new HashMap(this.A08);
        map2.putAll(map);
        Map map3 = this.A05;
        Map map4 = this.A09;
        Map map5 = this.A04;
        Map map6 = this.A03;
        return new HYN(this.A00, this.A01, map2, map3, map4, map5, map6, this.A06, this.A07, this.A02);
    }

    public HYN A04(Map map) {
        if (map.isEmpty()) {
            return this;
        }
        HashMap map2 = new HashMap(this.A02);
        map2.putAll(map);
        Map map3 = this.A08;
        Map map4 = this.A05;
        Map map5 = this.A09;
        Map map6 = this.A04;
        Map map7 = this.A03;
        return new HYN(this.A00, this.A01, map3, map4, map5, map6, map7, this.A06, this.A07, map2);
    }

    public HYN A05(Map map) {
        if (map.isEmpty()) {
            return this;
        }
        HashMap map2 = new HashMap(this.A05);
        map2.putAll(map);
        Map map3 = this.A08;
        Map map4 = this.A09;
        Map map5 = this.A04;
        Map map6 = this.A03;
        return new HYN(this.A00, this.A01, map3, map2, map4, map5, map6, this.A06, this.A07, this.A02);
    }

    public HYN A06(Map map) {
        if (map == null || map.isEmpty()) {
            return this;
        }
        HashMap map2 = new HashMap(this.A06);
        map2.putAll(map);
        Map map3 = this.A08;
        Map map4 = this.A05;
        Map map5 = this.A09;
        Map map6 = this.A04;
        Map map7 = this.A03;
        return new HYN(this.A00, this.A01, map3, map4, map5, map6, map7, map2, this.A07, this.A02);
    }

    public HYN A07(Map map) {
        HashMap map2 = new HashMap(this.A09);
        map2.putAll(map);
        Map map3 = this.A08;
        Map map4 = this.A05;
        Map map5 = this.A04;
        Map map6 = this.A03;
        return new HYN(this.A00, this.A01, map3, map4, map2, map5, map6, this.A06, this.A07, this.A02);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof HYN)) {
            return false;
        }
        HYN hyn = (HYN) obj;
        return this.A05 == hyn.A05 && this.A04 == hyn.A04 && this.A08 == hyn.A08 && this.A09.equals(hyn.A09) && this.A03.equals(hyn.A03) && this.A01.equals(hyn.A01) && this.A06 == hyn.A06 && this.A07 == hyn.A07 && this.A02 == hyn.A02 && this.A00 == hyn.A00;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A08, this.A05, this.A09, this.A04, this.A03, this.A01, this.A06, this.A07, this.A02, this.A00});
    }

    public HYN() {
        this.A08 = Collections.emptyMap();
        this.A05 = Collections.emptyMap();
        this.A09 = Collections.emptyMap();
        this.A04 = Collections.emptyMap();
        this.A03 = Collections.emptyMap();
        this.A01 = HYO.A00(Collections.emptyMap());
        this.A06 = Collections.emptyMap();
        this.A07 = Collections.emptyMap();
        this.A02 = Collections.emptyMap();
        this.A00 = new S1G(6);
    }
}
