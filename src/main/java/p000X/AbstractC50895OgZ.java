package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* renamed from: X.OgZ, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC50895OgZ {
    public static final Integer A00(C4A5 c4a5, String str) {
        int i;
        C24750yX.A0G(c4a5, 1);
        if (str == null) {
            return null;
        }
        List listA07 = C24750yX.A07(C24750yX.A04(str));
        if (A01(c4a5, listA07)) {
            i = 259;
        } else if (A03(c4a5, listA07)) {
            i = 264;
        } else if (A05(listA07, C24750yX.A07("ray-ban stories"))) {
            i = 257;
        } else if (A02(c4a5, listA07)) {
            i = 258;
        } else {
            if (!A04(c4a5, listA07)) {
                return null;
            }
            i = 265;
        }
        return Integer.valueOf(i);
    }

    public static final boolean A01(C4A5 c4a5, List list) {
        C24750yX.A0G(c4a5, 1);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c4a5;
        return A05(list, AbstractC16250gj.A1H("greatwhite", mobileConfigUnsafeContext.BGD(72905725525033454L))) && mobileConfigUnsafeContext.Ac4(72342766981882975L);
    }

    public static final boolean A02(C4A5 c4a5, List list) {
        C24750yX.A0G(c4a5, 1);
        return A05(list, AbstractC16250gj.A1H("hammerhead", "ray-ban meta smart glasses", "ray-ban meta ai glasses", "ray-ban | meta", ((MobileConfigUnsafeContext) c4a5).BGD(72905725525230065L)));
    }

    public static final boolean A03(C4A5 c4a5, List list) {
        C24750yX.A0G(c4a5, 1);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c4a5;
        return A05(list, AbstractC16250gj.A1H("mako", mobileConfigUnsafeContext.BGD(72905725525164528L))) && mobileConfigUnsafeContext.Ac4(72342766981751901L);
    }

    public static final boolean A04(C4A5 c4a5, List list) {
        C24750yX.A0G(c4a5, 1);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c4a5;
        return A05(list, AbstractC16250gj.A1H("pylades", mobileConfigUnsafeContext.BGD(72905725525295602L))) && mobileConfigUnsafeContext.Ac4(72342766981555290L);
    }

    public static final boolean A05(List list, List list2) {
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        String str2 = (String) it2.next();
                        Locale locale = Locale.ROOT;
                        String lowerCase = str.toLowerCase(locale);
                        C24750yX.A0C(lowerCase);
                        String lowerCase2 = str2.toLowerCase(locale);
                        C24750yX.A0C(lowerCase2);
                        if (AbstractC18130li.A0V(lowerCase, lowerCase2, false)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
