package p000X;

import android.graphics.Bitmap;

/* renamed from: X.32T, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C32T extends C4L0 {
    public int A00;
    public int A01;

    @Override // p000X.C4EF
    public /* bridge */ /* synthetic */ void A05(Object obj, int i) {
        C4LQ c4lq;
        Bitmap bitmap;
        int rowBytes;
        C2D2 c2d2 = (C2D2) obj;
        if (c2d2 != null && c2d2.A0A() && (c4lq = (C4LQ) c2d2.A09()) != null && !c4lq.isClosed() && (c4lq instanceof C2D5) && (bitmap = ((C2D5) c4lq).A04) != null && (rowBytes = bitmap.getRowBytes() * bitmap.getHeight()) >= this.A01 && rowBytes <= this.A00) {
            bitmap.prepareToDraw();
        }
        ((C4L0) this).A00.CHQ(c2d2, i);
    }
}
