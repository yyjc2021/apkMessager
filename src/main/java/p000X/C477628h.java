package p000X;

import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.28h */
/* loaded from: classes2.dex */
public final class C477628h {
    public C26W A00(int i) {
        if (i != 11 && i != 12) {
            if (i == 14) {
                return C26W.A0E;
            }
            if (i == 16) {
                return C26W.A08;
            }
            if (i != 22) {
                switch (i) {
                    case 1:
                    case 2:
                    case 3:
                        break;
                    case 4:
                        return C26W.A0D;
                    case 5:
                    case 6:
                        return C26W.A0C;
                    case 7:
                        break;
                    default:
                        return C26W.A0H;
                }
            }
            return C26W.A0I;
        }
        return C26W.A09;
    }

    public ImmutableList A01(Collection collection) {
        int[] iArr;
        ImmutableList.Builder builder = new ImmutableList.Builder();
        if (collection != null) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                C26W c26w = (C26W) it.next();
                AbstractC477728j abstractC477728j = AbstractC477728j.$redex_init_class;
                int i = 4;
                switch (c26w.ordinal()) {
                    case 0:
                        iArr = new int[]{1, 2, 3, 22};
                        break;
                    case 1:
                        iArr = new int[]{0};
                        break;
                    case 2:
                        iArr = new int[]{5, 6};
                        break;
                    case 3:
                    case 4:
                    default:
                        iArr = new int[0];
                        break;
                    case 5:
                        iArr = new int[1];
                        iArr[0] = i;
                        break;
                    case 6:
                        iArr = new int[]{7, 11, 12};
                        break;
                    case 7:
                        iArr = new int[1];
                        i = 14;
                        iArr[0] = i;
                        break;
                    case 8:
                        iArr = new int[1];
                        i = 16;
                        iArr[0] = i;
                        break;
                }
                for (int i2 : iArr) {
                    builder.add((Object) Integer.valueOf(i2));
                }
            }
        }
        return builder.build();
    }
}
