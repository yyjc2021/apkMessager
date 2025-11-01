package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* renamed from: X.70s, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C70s {
    public final List A00 = new ArrayList();

    public final List A00(String str, List list, Object[] objArr, boolean z) {
        C24750yX.A0G(objArr, 0);
        List list2 = this.A00;
        int iA00 = C03S.A00(AnonymousClass177.A1Q(list2, 10));
        if (iA00 < 16) {
            iA00 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA00);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            InterfaceC163077jr interfaceC163077jr = (InterfaceC163077jr) ((Function0) it.next()).invoke();
            linkedHashMap.put(interfaceC163077jr.AoT(), interfaceC163077jr);
        }
        int iA002 = C03S.A00(AnonymousClass177.A1Q(list, 10));
        if (iA002 < 16) {
            iA002 = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iA002);
        for (Object obj : list) {
            linkedHashMap2.put(((InterfaceC163077jr) obj).AoT(), obj);
        }
        LinkedHashMap linkedHashMapA04 = C05A.A04(C05A.A05(linkedHashMap, linkedHashMap2));
        int size = linkedHashMapA04.size();
        ArrayList arrayList = new ArrayList();
        int length = objArr.length;
        for (Object obj2 : objArr) {
            Object obj3 = linkedHashMapA04.get(obj2);
            linkedHashMapA04.remove(obj2);
            if (obj3 != null) {
                arrayList.add(obj3);
            }
        }
        String string = "";
        if (!linkedHashMapA04.isEmpty()) {
            Iterator itA10 = AnonymousClass001.A10(linkedHashMapA04);
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                StringBuilder sbA0n = AnonymousClass001.A0n(string);
                sbA0n.append(" key: ");
                sbA0n.append(entryA13.getKey());
                sbA0n.append(", value: ");
                string = AnonymousClass001.A0e(AnonymousClass001.A0X(entryA13.getValue()), sbA0n);
            }
            throw AnonymousClass001.A0P(AbstractC10760Rg.A0x("Not assigned order: ", string, ". ", str));
        }
        if (size != length) {
            List listA0D = AbstractC061004r.A0D(objArr);
            ArrayList arrayList2 = new ArrayList(AnonymousClass177.A1Q(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((InterfaceC163077jr) it2.next()).AoT());
            }
            for (Object obj4 : AbstractC12100Xa.A0q(listA0D, AbstractC12100Xa.A0x(arrayList2))) {
                StringBuilder sb = new StringBuilder();
                sb.append(string);
                sb.append(' ');
                sb.append(obj4);
                string = sb.toString();
            }
            String strA12 = AbstractC10760Rg.A12("Assigned order without being added to SurfaceRenderConfigBuilder: ", string, ".  Either remove from ", str, " or add in a FeatureConfig.");
            if (z) {
                throw AnonymousClass001.A0P(strA12);
            }
            C18960nH.A0F("OrderedListBuilder", strA12);
        }
        return arrayList;
    }
}
