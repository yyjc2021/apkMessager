package p000X;

/* loaded from: classes10.dex */
public abstract class QI5 {
    public final int[] A00;
    public final /* synthetic */ AbstractTextureViewSurfaceTextureListenerC51384Os9 A01;

    public QI5(AbstractTextureViewSurfaceTextureListenerC51384Os9 abstractTextureViewSurfaceTextureListenerC51384Os9, int[] iArr) {
        this.A01 = abstractTextureViewSurfaceTextureListenerC51384Os9;
        int i = abstractTextureViewSurfaceTextureListenerC51384Os9.A00;
        if (i == 2 || i == 3) {
            int[] iArr2 = new int[15];
            System.arraycopy(iArr, 0, iArr2, 0, 12);
            iArr2[12] = 12352;
            iArr2[13] = abstractTextureViewSurfaceTextureListenerC51384Os9.A00 == 2 ? 4 : 64;
            iArr2[14] = 12344;
            iArr = iArr2;
        }
        this.A00 = iArr;
    }
}
