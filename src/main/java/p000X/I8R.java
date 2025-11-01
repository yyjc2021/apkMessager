package p000X;

import com.google.common.collect.ImmutableList;

/* loaded from: classes8.dex */
public final class I8R extends HT4 implements L0X, InterfaceC39441nf {
    public I8R(int i, int[] iArr) {
        super(i, iArr);
    }

    @Override // p000X.L0X
    public ImmutableList B2b() {
        Class<I8M> cls;
        int i;
        switch (this.mTypeTag) {
            case -1384984663:
                cls = I8M.class;
                i = -131404097;
                break;
            case -962909262:
                cls = I8M.class;
                i = 1244452821;
                break;
            default:
                return null;
        }
        return A0c(2078677755, cls, i);
    }
}
