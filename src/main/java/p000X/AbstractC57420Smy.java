package p000X;

/* renamed from: X.Smy, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57420Smy {
    public static final long A00(long j, int i) {
        int iA0A = AbstractC56224RyX.A0A(j);
        int i2 = iA0A;
        if (iA0A < 0) {
            i2 = 0;
        }
        if (i2 > i) {
            i2 = i;
        }
        int iA07 = AbstractC36437HSs.A07(j);
        int i3 = iA07 >= 0 ? iA07 : 0;
        if (i3 <= i) {
            i = i3;
        }
        if (i2 == iA0A && i == iA07) {
            return j;
        }
        if (i2 < 0 || i < 0) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0g("start and end cannot be negative. [start: ", ", end: ", ']', i2, i));
        }
        return AbstractC56224RyX.A0K(i2, i);
    }
}
