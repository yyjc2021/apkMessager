package p000X;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes9.dex */
public abstract class NHT {
    public static C47993Mrj A00(OVE ove, Set set) {
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            C48643NDz c48643NDz = (C48643NDz) it.next();
            mapA0w.put(c48643NDz.A02 == C0RG.A00 ? c48643NDz.A06 : AbstractC10760Rg.A0Z("RSA::", c48643NDz.A06), c48643NDz);
        }
        return new C47993Mrj(ove, mapA0w);
    }

    public static HashSet A01(Set set) {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            C48643NDz c48643NDz = (C48643NDz) it.next();
            hashSetA0x.add(c48643NDz.A02 == C0RG.A00 ? c48643NDz.A06 : AbstractC10760Rg.A0Z("RSA::", c48643NDz.A06));
        }
        return hashSetA0x;
    }

    public static void A02(C47862MpX c47862MpX, C48116Mu1 c48116Mu1, Iterator it, Map map, Map map2) {
        if (!it.hasNext()) {
            c48116Mu1.A01.A06.execute(new OCW(c48116Mu1, map2));
            return;
        }
        String strA0h = AnonymousClass001.A0h(it);
        Object obj = map.get(strA0h);
        C06D.A02(obj);
        C48365N0g c48365N0g = new C48365N0g(c47862MpX, c48116Mu1, strA0h, it, map2, map);
        C47993Mrj c47993Mrj = c47862MpX.A00;
        OVE ove = c47993Mrj.A00;
        Object obj2 = c47993Mrj.A01.get(strA0h);
        C06D.A02(obj2);
        ove.DAp((C48643NDz) obj2, c48365N0g, (byte[]) obj);
    }
}
