package p000X;

import android.graphics.drawable.ColorDrawable;

/* renamed from: X.29l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C480229l extends ColorDrawable implements C4E4 {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4BZ
    /* renamed from: BX4 */
    public boolean isEquivalentTo(C4E4 c4e4) {
        C24750yX.A0G(c4e4, 0);
        return this == c4e4 || ((c4e4 instanceof C480229l) && getColor() == ((ColorDrawable) c4e4).getColor());
    }
}
