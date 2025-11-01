package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* renamed from: X.2qB */
/* loaded from: classes2.dex */
public final class C61272qB {
    public final String A00;
    public final Map A01;
    public final boolean A02;
    public final boolean A03;

    public C61272qB(String str, Map map, boolean z, boolean z2) {
        List listA0p;
        this.A03 = z;
        this.A02 = z2;
        this.A00 = str;
        this.A01 = new HashMap();
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            C24750yX.A0G(strA0h, 0);
            List listA04 = new C03L(":").A04(strA0h, 0);
            if (listA04.isEmpty()) {
                listA0p = C17700kr.A00;
            } else {
                ListIterator listIterator = listA04.listIterator(listA04.size());
                while (listIterator.hasPrevious()) {
                    if (((String) listIterator.previous()).length() != 0) {
                        listA0p = AbstractC12100Xa.A0p(listA04, listIterator.nextIndex() + 1);
                        break;
                    }
                }
                listA0p = C17700kr.A00;
            }
            String[] strArr = (String[]) listA0p.toArray(new String[0]);
            int length = strArr.length;
            if (length >= 3 && length <= 4 && strArr[0].length() == 2) {
                String str2 = strArr[1];
                if (str2.length() != 0) {
                    String str3 = strArr[2];
                    if (str3.length() != 0) {
                        C4M1 c4m1 = new C4M1(str2, str3, length > 3 ? strArr[3] : "");
                        c4m1.A00 = strArr[0].charAt(0) == "ET".charAt(0);
                        c4m1.A01 = strArr[0].charAt(1) == "ET".charAt(1);
                        this.A01.put(c4m1.A04, c4m1);
                    }
                }
            }
        }
    }

    @NeverInline
    public C61272qB() {
        this.A01 = AnonymousClass001.A0w();
        this.A03 = false;
        this.A02 = false;
        this.A00 = new String();
    }
}
