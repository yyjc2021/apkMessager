package p000X;

import android.graphics.drawable.ColorDrawable;
import android.widget.ImageView;

/* renamed from: X.2Rb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C51772Rb extends C1H4 {
    public final float A00;
    public final int A01;

    public C51772Rb(float f, int i) {
        this.A01 = i;
        this.A00 = f;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        return new C49342Fk(new ColorDrawable(((Number) C2J4.A00(c479229a, new C2r6(this, 25), new Object[]{Integer.valueOf(this.A01), Float.valueOf(this.A00)})).intValue()), ImageView.ScaleType.FIT_XY, null, true);
    }
}
