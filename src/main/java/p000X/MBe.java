package p000X;

/* loaded from: classes9.dex */
public final class MBe extends AbstractC46503MBg {
    public char A00;

    public final String toString() {
        char[] cArr = {'\\', 'u', 0, 0, 0, 0};
        int i = this.A00;
        for (int i2 = 0; i2 < 4; i2++) {
            cArr[5 - i2] = "0123456789ABCDEF".charAt(i & 15);
            i >>= 4;
        }
        return AbstractC10760Rg.A0k(C18M.A00(690), String.copyValueOf(cArr), "')");
    }
}
