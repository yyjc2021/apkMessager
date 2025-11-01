package p000X;

import android.content.Context;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0Ho */
/* loaded from: classes.dex */
public abstract class AbstractC08920Ho {
    public static final boolean A00(Context context, C08890Hl c08890Hl, C08850Hh c08850Hh) {
        C061604x c061604x;
        switch (c08890Hl.A00().ordinal()) {
            case 0:
                return false;
            case 1:
                List list = c08890Hl.A00;
                List list2 = c08890Hl.A01;
                c061604x = new C061604x();
                c061604x.A03.addAll(list);
                if (!list2.isEmpty()) {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        c061604x.A05(AnonymousClass001.A0h(it));
                    }
                    break;
                } else {
                    throw new IllegalArgumentException();
                }
            case 2:
                List list3 = c08890Hl.A00;
                if (list3.isEmpty()) {
                    c061604x = new C061604x();
                } else {
                    c061604x = new C061604x();
                    c061604x.A03.addAll(list3);
                }
                c061604x.A01();
                break;
            case 3:
                List list4 = c08890Hl.A00;
                if (list4.isEmpty()) {
                    c061604x = new C061604x();
                } else {
                    c061604x = new C061604x();
                    c061604x.A03.addAll(list4);
                }
                c061604x.A01();
                HashSet hashSet = new HashSet();
                hashSet.add(C0DR.A02(context, context.getPackageName()));
                c061604x.A01 = AbstractC061404v.A02(Collections.unmodifiableSet(hashSet));
                break;
            case 4:
                return true;
            case 5:
                List list5 = c08890Hl.A00;
                c061604x = new C061604x();
                c061604x.A01();
                c061604x.A01 = AbstractC061404v.A00();
                if (!list5.isEmpty()) {
                    c061604x.A03.addAll(list5);
                    break;
                }
                break;
            default:
                throw new C0zg();
        }
        return c061604x.A00().A04(context, c08850Hh.A00, null);
    }

    public static final boolean A01(C08890Hl c08890Hl, C18540mQ c18540mQ) {
        boolean z;
        EnumC83853uz enumC83853uzA00 = c08890Hl.A00();
        EnumC83853uz enumC83853uzA002 = c18540mQ.A00();
        List list = c08890Hl.A00;
        List list2 = ((AbstractC19670oU) c18540mQ).A00;
        if (list.isEmpty()) {
            z = true;
            break;
        }
        if (!list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (list.contains(it.next())) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        return z && (2 - enumC83853uzA002.ordinal() == 0 || enumC83853uzA00 == EnumC83853uz.A04);
    }
}
