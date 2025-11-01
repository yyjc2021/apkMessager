package p000X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* renamed from: X.HYp, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36562HYp implements InterfaceC44630Kzo {
    public final int A00;
    public final int A01;

    public C36562HYp(int i, int i2) {
        this.A01 = i;
        this.A00 = i2;
    }

    @Override // p000X.InterfaceC44630Kzo
    public Drawable Akc(Resources resources, C45801zo c45801zo) {
        int i = this.A00;
        return (i == 0 || c45801zo == null) ? resources.getDrawable(this.A01, null) : c45801zo.A01(this.A01, i);
    }
}
