package p000X;

/* loaded from: classes11.dex */
public abstract class TKE {
    public static final char[] A00 = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ $%*+-./:".toCharArray();

    public static char A00(int i) throws SSZ {
        char[] cArr = A00;
        if (i < cArr.length) {
            return cArr[i];
        }
        throw SSZ.A00();
    }
}
