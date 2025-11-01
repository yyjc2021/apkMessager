package p000X;

import android.view.View;

/* renamed from: X.2Gg */
/* loaded from: classes2.dex */
public abstract class AbstractC49552Gg {
    public static final long A00(int i, int i2) {
        C4A7 c4a7;
        int i3;
        C4A7 c4a72;
        int mode = View.MeasureSpec.getMode(i);
        if (mode == Integer.MIN_VALUE || mode == 0) {
            c4a7 = C49532Ge.A00;
        } else {
            if (mode != 1073741824) {
                throw AnonymousClass001.A0P("Unknown width spec mode.");
            }
            c4a7 = C49562Gh.A00;
        }
        int i4 = c4a7.A01.A01;
        int mode2 = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int i5 = 0;
        if (0 > i4) {
            AbstractC066207a.A02(size, 0, i4);
            throw C0RU.createAndThrow();
        }
        if (size < 0) {
            size = 0;
        } else if (size > i4) {
            size = i4;
        }
        int i6 = Integer.MAX_VALUE;
        if (mode2 == Integer.MIN_VALUE) {
            i3 = size;
            size = 0;
        } else if (mode2 == 0) {
            size = 0;
            i3 = Integer.MAX_VALUE;
        } else {
            if (mode2 != 1073741824) {
                throw AnonymousClass001.A0P("Unknown width spec mode.");
            }
            i3 = size;
        }
        int mode3 = View.MeasureSpec.getMode(i2);
        if (mode3 == Integer.MIN_VALUE || mode3 == 0) {
            c4a72 = C49532Ge.A00;
        } else {
            if (mode3 != 1073741824) {
                throw AnonymousClass001.A0P("Unknown width spec mode.");
            }
            c4a72 = C49562Gh.A00;
        }
        int i7 = c4a72.A01.A01;
        int mode4 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (0 > i7) {
            AbstractC066207a.A02(size2, 0, i7);
            throw C0RU.createAndThrow();
        }
        if (size2 < 0) {
            size2 = 0;
        } else if (size2 > i7) {
            size2 = i7;
        }
        if (mode4 == Integer.MIN_VALUE) {
            i6 = size2;
        } else if (mode4 != 0) {
            if (mode4 != 1073741824) {
                throw AnonymousClass001.A0P("Unknown height spec mode.");
            }
            i6 = size2;
            i5 = size2;
        }
        return C49522Gd.A00.A00(size, i3, i5, i6);
    }
}
