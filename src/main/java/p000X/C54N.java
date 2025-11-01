package p000X;

import android.graphics.drawable.Drawable;

/* renamed from: X.54N, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C54N implements InterfaceC163537kc {
    @Override // p000X.InterfaceC163537kc
    public /* bridge */ /* synthetic */ Drawable AK8(C4LQ c4lq) {
        try {
            return new C36992Hgg(new C56266RzI(((C6QN) c4lq).A01));
        } catch (C79373mT e) {
            AbstractC19000nL.A04("KeyframesDrawableFactory", "Failed to create KeyframesDrawable", e);
            return null;
        }
    }

    @Override // p000X.InterfaceC163537kc
    public boolean DEH(C4LQ c4lq) {
        return c4lq instanceof C6QN;
    }
}
