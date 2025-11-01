package p000X;

import java.io.Serializable;
import redex.C$StoreFenceHelper;

/* renamed from: X.4XO, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4XO implements Serializable {
    public static final C4XO A00;
    public static final long serialVersionUID = 1;
    public Object[] _hashArea;
    public int _hashMask;
    public int _spillCount;

    static {
        C4XO c4xo = new C4XO();
        c4xo._hashMask = 1;
        c4xo._spillCount = 0;
        c4xo._hashArea = new Object[4];
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00 = c4xo;
    }

    public Object A00(String str) {
        int iHashCode = str.hashCode();
        int i = this._hashMask;
        int i2 = iHashCode & i;
        int i3 = i2 << 1;
        Object[] objArr = this._hashArea;
        Object obj = objArr[i3];
        if (obj != str && !str.equals(obj)) {
            if (obj != null) {
                int i4 = i + 1;
                i3 = ((i2 >> 1) + i4) << 1;
                Object obj2 = objArr[i3];
                if (!str.equals(obj2)) {
                    if (obj2 != null) {
                        i3 = (i4 + (i4 >> 1)) << 1;
                        int i5 = this._spillCount + i3;
                        while (i3 < i5) {
                            Object obj3 = objArr[i3];
                            if (obj3 != str && !str.equals(obj3)) {
                                i3 += 2;
                            }
                        }
                    }
                }
            }
            return null;
        }
        return objArr[i3 + 1];
    }
}
