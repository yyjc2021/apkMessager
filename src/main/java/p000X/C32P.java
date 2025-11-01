package p000X;

import android.graphics.Bitmap;

/* renamed from: X.32P, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C32P extends AbstractC89634Gc implements InterfaceC88494Ak {
    @Override // p000X.AbstractC89634Gc
    public int A01(int i) {
        return i;
    }

    @Override // p000X.AbstractC89634Gc
    public /* bridge */ /* synthetic */ int A02(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        C24750yX.A0G(bitmap, 0);
        return bitmap.getAllocationByteCount();
    }

    @Override // p000X.AbstractC89634Gc
    public /* bridge */ /* synthetic */ Object A03(int i) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, (int) Math.ceil(i / 2.0d), Bitmap.Config.RGB_565);
        C24750yX.A0C(bitmapCreateBitmap);
        return bitmapCreateBitmap;
    }

    @Override // p000X.AbstractC89634Gc
    public /* bridge */ /* synthetic */ Object A04(C2DV c2dv) {
        Bitmap bitmap = (Bitmap) super.A04(c2dv);
        if (bitmap != null) {
            bitmap.eraseColor(0);
        }
        return bitmap;
    }

    @Override // p000X.AbstractC89634Gc
    public /* bridge */ /* synthetic */ void A05(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        C24750yX.A0G(bitmap, 0);
        bitmap.recycle();
    }

    @Override // p000X.AbstractC89634Gc
    public /* bridge */ /* synthetic */ boolean A06(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        C24750yX.A0G(bitmap, 0);
        return !bitmap.isRecycled() && bitmap.isMutable();
    }
}
