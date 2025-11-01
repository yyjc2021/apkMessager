package p000X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.D5r */
/* loaded from: classes6.dex */
public final class C27816D5r {
    public static final ImmutableList A00(List list) {
        C24750yX.A0G(list, 0);
        try {
            ArrayList arrayListA1R = AnonymousClass177.A1R(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String strA0r = AbstractC93744aC.A0r(AnonymousClass001.A0h(it));
                C24750yX.A0G(strA0r, 0);
                C0SZ c0szA01 = AbstractC17850l8.A01(strA0r, 16);
                if (c0szA01 == null) {
                    AbstractC18180ln.A0i(strA0r);
                    throw C0RU.createAndThrow();
                }
                AnonymousClass001.A1J(arrayListA1R, c0szA01.A00);
            }
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA1R);
            C24750yX.A0F(immutableListCopyOf);
            return immutableListCopyOf;
        } catch (Exception unused) {
            ImmutableList immutableListM410of = ImmutableList.m410of();
            C24750yX.A0F(immutableListM410of);
            return immutableListM410of;
        }
    }

    public static final boolean A01(List list) {
        C24750yX.A0G(list, 0);
        return list.size() == 2;
    }
}
