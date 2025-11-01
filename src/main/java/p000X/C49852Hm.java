package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.yoga.YogaNodeJNIBase;

/* renamed from: X.2Hm */
/* loaded from: classes2.dex */
public final class C49852Hm {
    public final Drawable A00;
    public final boolean A01;
    public final C2H2 A02;

    public C49852Hm(Drawable drawable, C2H2 c2h2, boolean z) {
        this.A02 = c2h2;
        this.A01 = z;
        this.A00 = drawable;
    }

    public int A00() {
        float[] fArr = ((YogaNodeJNIBase) this.A02.A0M).arr;
        return (int) (fArr != null ? fArr[2] : 0.0f);
    }

    public int A01() {
        return C27L.A00(this.A02.A0M.getLayoutPadding(AnonymousClass277.BOTTOM));
    }

    public int A02() {
        return C27L.A00(this.A02.A0M.getLayoutPadding(AnonymousClass277.LEFT));
    }

    public int A03() {
        return C27L.A00(this.A02.A0M.getLayoutPadding(AnonymousClass277.RIGHT));
    }

    public int A04() {
        return C27L.A00(this.A02.A0M.getLayoutPadding(AnonymousClass277.TOP));
    }

    public int A05() {
        float[] fArr = ((YogaNodeJNIBase) this.A02.A0M).arr;
        return (int) (fArr != null ? fArr[1] : 0.0f);
    }

    public C2H0 A06() {
        C2H0 layoutDirection = this.A02.A0M.getLayoutDirection();
        C24750yX.A0C(layoutDirection);
        return AbstractC49732Gz.A01(AbstractC49732Gz.A00(layoutDirection));
    }
}
