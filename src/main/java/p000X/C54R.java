package p000X;

import android.graphics.drawable.Drawable;

/* renamed from: X.54R, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C54R implements InterfaceC163537kc {
    @Override // p000X.InterfaceC163537kc
    public Drawable AK8(C4LQ c4lq) {
        Drawable drawable = ((C32N) c4lq).A00;
        if (drawable == null) {
            return null;
        }
        return drawable.getConstantState().newDrawable();
    }

    @Override // p000X.InterfaceC163537kc
    public boolean DEH(C4LQ c4lq) {
        return c4lq instanceof C32N;
    }
}
