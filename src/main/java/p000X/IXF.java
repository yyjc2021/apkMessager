package p000X;

import android.graphics.drawable.Drawable;

/* loaded from: classes8.dex */
public final class IXF extends AbstractC37117Hio {
    public Drawable[] A00;

    @Override // p000X.C4BZ
    /* renamed from: BX4 */
    public boolean isEquivalentTo(C4E4 c4e4) {
        if (this != c4e4) {
            if (c4e4 instanceof IXF) {
                Drawable[] drawableArr = ((IXF) c4e4).A00;
                Drawable[] drawableArr2 = this.A00;
                int length = drawableArr2.length;
                if (length == drawableArr.length) {
                    for (int i = 0; i < length; i++) {
                        if (AbstractC77023hq.A00(drawableArr2[i], drawableArr[i])) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }
}
