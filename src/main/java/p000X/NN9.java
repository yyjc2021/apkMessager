package p000X;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public final class NN9 {
    public static final NN9 A00 = new NN9();

    public static final ArrayList A00(String[] strArr) {
        MJC mjc;
        int i;
        C24750yX.A0G(strArr, 0);
        ArrayList arrayListA0u = AnonymousClass001.A0u(strArr.length);
        for (String str : strArr) {
            if (str == null || str.length() == 0) {
                mjc = MJC.A0L;
            } else {
                MJC[] mjcArrValues = MJC.values();
                int length = mjcArrValues.length;
                while (i < length) {
                    mjc = mjcArrValues[i];
                    i = C24750yX.areEqual(mjc.value, str) ? 0 : i + 1;
                }
                mjc = MJC.A0L;
            }
            arrayListA0u.add(mjc);
        }
        return arrayListA0u;
    }

    public static final String[] A01(List list) {
        C24750yX.A0G(list, 0);
        String[] strArr = new String[list.size()];
        int size = list.size();
        for (int i = 0; i < size; i++) {
            strArr[i] = ((MJC) list.get(i)).value;
        }
        return strArr;
    }

    public final HashSet A02(List list) {
        EnumC46664MKq enumC46664MKq;
        HashSet hashSetA0x = AnonymousClass001.A0x();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                switch (((MJC) it.next()).ordinal()) {
                    case 1:
                        enumC46664MKq = EnumC46664MKq.A08;
                        hashSetA0x.add(enumC46664MKq);
                        break;
                    case 2:
                        enumC46664MKq = EnumC46664MKq.A07;
                        hashSetA0x.add(enumC46664MKq);
                        break;
                    case 3:
                        enumC46664MKq = EnumC46664MKq.A05;
                        hashSetA0x.add(enumC46664MKq);
                        break;
                    case 4:
                        enumC46664MKq = EnumC46664MKq.A0B;
                        hashSetA0x.add(enumC46664MKq);
                        break;
                    case 5:
                        enumC46664MKq = EnumC46664MKq.A06;
                        hashSetA0x.add(enumC46664MKq);
                        break;
                    case 6:
                        enumC46664MKq = EnumC46664MKq.A0C;
                        hashSetA0x.add(enumC46664MKq);
                        break;
                    case 7:
                        enumC46664MKq = EnumC46664MKq.A09;
                        hashSetA0x.add(enumC46664MKq);
                        break;
                    case 8:
                        enumC46664MKq = EnumC46664MKq.A02;
                        hashSetA0x.add(enumC46664MKq);
                        break;
                    case 10:
                        enumC46664MKq = EnumC46664MKq.A0A;
                        hashSetA0x.add(enumC46664MKq);
                        break;
                    case 14:
                        enumC46664MKq = EnumC46664MKq.A04;
                        hashSetA0x.add(enumC46664MKq);
                        break;
                    case 15:
                        enumC46664MKq = EnumC46664MKq.A03;
                        hashSetA0x.add(enumC46664MKq);
                        break;
                    case 17:
                        enumC46664MKq = EnumC46664MKq.A01;
                        hashSetA0x.add(enumC46664MKq);
                        break;
                }
            }
        }
        return hashSetA0x;
    }
}
