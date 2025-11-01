package p000X;

/* renamed from: X.0mR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC18550mR {
    public static final void A00(int i, int i2) {
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(AbstractC10760Rg.A0C(i, i2, "index: ", ", size: "));
        }
    }

    public static final void A01(int i, int i2) {
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(AbstractC10760Rg.A0C(i, i2, "index: ", ", size: "));
        }
    }

    public static final void A02(int i, int i2, int i3) {
        if (i2 > i3) {
            throw new IndexOutOfBoundsException(AbstractC10760Rg.A0s("startIndex: ", ", endIndex: ", ", size: ", i, i2, i3));
        }
        if (i > i2) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0C(i, i2, "startIndex: ", " > endIndex: "));
        }
    }

    public static final void A03(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            throw new IndexOutOfBoundsException(AbstractC10760Rg.A0s("fromIndex: ", ", toIndex: ", ", size: ", i, i2, i3));
        }
        if (i > i2) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0C(i, i2, "fromIndex: ", " > toIndex: "));
        }
    }
}
