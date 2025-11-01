package p000X;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class K7Z implements InterfaceC60151UAv {
    public Function1 A00;

    @Override // p000X.InterfaceC60151UAv
    public void C4k(Drawable drawable, Throwable th, long j) {
    }

    @Override // p000X.InterfaceC60151UAv
    public void C5g(Drawable drawable, C4LF c4lf, int i, long j) {
        BitmapDrawable bitmapDrawable;
        C37951I1v c37951I1v;
        Bitmap bitmap = null;
        if (drawable instanceof C37127Hiy) {
            AbstractC40272J7r abstractC40272J7r = ((C37127Hiy) drawable).A0L.A05;
            if ((abstractC40272J7r instanceof C37951I1v) && (c37951I1v = (C37951I1v) abstractC40272J7r) != null) {
                bitmap = c37951I1v.A02;
            }
        } else if ((drawable instanceof BitmapDrawable) && (bitmapDrawable = (BitmapDrawable) drawable) != null) {
            bitmap = bitmapDrawable.getBitmap();
        }
        this.A00.invoke(bitmap);
    }

    @Override // p000X.InterfaceC60151UAv
    public void C9r(long j, Throwable th) {
    }

    @Override // p000X.InterfaceC60151UAv
    public void C9w(C4LF c4lf, long j) {
    }

    @Override // p000X.InterfaceC60151UAv
    public void CKE(Drawable drawable, long j) {
    }

    @Override // p000X.InterfaceC60151UAv
    public void COj(long j) {
    }

    @Override // p000X.InterfaceC60151UAv
    public void CXS(long j, Object obj) {
    }
}
