package p000X;

/* renamed from: X.Tbg, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC58729Tbg implements U9G {
    public String A00;
    public final int[] A01 = AbstractC36435HSq.A1Z();

    public static int A01(AbstractC58729Tbg abstractC58729Tbg) {
        return abstractC58729Tbg.A02().length();
    }

    public final String A02() {
        String str = this.A00;
        if (str != null) {
            return str;
        }
        C24750yX.A0O("text");
        throw C0RU.createAndThrow();
    }

    public final int[] A03(int i, int i2) {
        if (i < 0 || i2 < 0 || i == i2) {
            return null;
        }
        int[] iArr = this.A01;
        iArr[0] = i;
        iArr[1] = i2;
        return iArr;
    }
}
