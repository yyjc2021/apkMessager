package p000X;

import android.graphics.Bitmap;

/* renamed from: X.2Ds, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C48922Ds implements InterfaceC88494Ak {
    @Override // p000X.C4F3, p000X.C4AP
    public /* bridge */ /* synthetic */ void Cml(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        C24750yX.A0G(bitmap, 0);
        bitmap.recycle();
    }

    @Override // p000X.C4EC
    public void DG0(C4K0 c4k0) {
    }

    @Override // p000X.C4F3
    public /* bridge */ /* synthetic */ Object get(int i) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, (int) Math.ceil(i / 2.0d), Bitmap.Config.RGB_565);
        C24750yX.A0C(bitmapCreateBitmap);
        return bitmapCreateBitmap;
    }
}
