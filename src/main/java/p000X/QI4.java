package p000X;

/* loaded from: classes10.dex */
public abstract class QI4 {
    public final int[] A00;
    public final /* synthetic */ AbstractC51382Os7 A01;

    public QI4(AbstractC51382Os7 abstractC51382Os7, int[] iArr) {
        this.A01 = abstractC51382Os7;
        if (abstractC51382Os7.A00 == 2) {
            int[] iArr2 = new int[15];
            System.arraycopy(iArr, 0, iArr2, 0, 12);
            iArr2[12] = 12352;
            iArr2[13] = abstractC51382Os7.A00 == 2 ? 4 : 64;
            iArr2[14] = 12344;
            iArr = iArr2;
        }
        this.A00 = iArr;
    }
}
