package p000X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;

/* renamed from: X.Ozi */
/* loaded from: classes10.dex */
public final class C51740Ozi extends QPw {
    public final QPw A00;

    public C51740Ozi() {
        String str = C53841Qh7.A01;
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str);
        if (bitmapDecodeFile == null) {
            throw AbstractC10760Rg.A06("bitmap read failed: ", str);
        }
        Matrix matrixA0T = AbstractC36435HSq.A0T();
        matrixA0T.setRotate(C53841Qh7.A00);
        int width = bitmapDecodeFile.getWidth();
        int height = bitmapDecodeFile.getHeight();
        AbstractC11090Sv.A00(bitmapDecodeFile);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeFile, 0, 0, width, height, matrixA0T, true);
        bitmapDecodeFile.recycle();
        C53901QiH c53901QiH = new C53901QiH();
        c53901QiH.A05 = bitmapCreateBitmap;
        c53901QiH.A06 = false;
        super(c53901QiH);
        this.A00 = C53901QiH.A00();
    }

    @Override // p000X.QPw
    public void A00(int i, int i2) {
        this.A00.A00(i, i2);
        super.A00(i, i2);
    }
}
