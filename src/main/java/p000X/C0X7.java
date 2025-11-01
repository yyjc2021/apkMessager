package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.0X7 */
/* loaded from: classes.dex */
public abstract class C0X7 extends AbstractC11850Vz {
    public static final C22190sv A0B(List list) {
        C24750yX.A0G(list, 0);
        C22190sv c22190sv = new C22190sv();
        c22190sv.A00 = list;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c22190sv;
    }

    public static final int A09(List list, int i) {
        if (i >= 0 && i <= AnonymousClass001.A05(list)) {
            return AnonymousClass001.A05(list) - i;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Element index ");
        sbA0k.append(i);
        sbA0k.append(" must be in range [");
        sbA0k.append(new C066307b(0, AnonymousClass001.A05(list)));
        throw new IndexOutOfBoundsException(AnonymousClass001.A0e("].", sbA0k));
    }

    public static final int A0A(List list, int i) {
        if (i >= 0 && i <= list.size()) {
            return list.size() - i;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Position index ");
        sbA0k.append(i);
        sbA0k.append(" must be in range [");
        sbA0k.append(new C066307b(0, list.size()));
        throw new IndexOutOfBoundsException(AnonymousClass001.A0e("].", sbA0k));
    }
}
