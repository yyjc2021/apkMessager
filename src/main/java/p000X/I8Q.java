package p000X;

import com.google.common.collect.ImmutableList;

/* loaded from: classes8.dex */
public final class I8Q extends HT4 implements L0X {
    public I8Q(int i, int[] iArr) {
        super(i, iArr);
    }

    @Override // p000X.L0X
    public ImmutableList B2b() {
        Class cls;
        int i;
        switch (this.mTypeTag) {
            case -1495038476:
                cls = I8P.class;
                i = -452562835;
                break;
            case -532470406:
                cls = I8P.class;
                i = 898336194;
                break;
            case 1365506065:
                cls = I8O.class;
                i = -465254823;
                break;
            case 1510958600:
                cls = I8M.class;
                i = -1196085924;
                break;
            default:
                return null;
        }
        return A0c(2078677755, cls, i);
    }
}
