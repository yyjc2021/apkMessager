package p000X;

import android.graphics.drawable.Drawable;

/* renamed from: X.5D0, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5D0 implements E7D {
    public static final C158027b5 A05 = new C158027b5();
    public int A00;
    public int A01;
    public Drawable A02;
    public String A03;
    public boolean A04;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.E7D
    public boolean Bap(E7D e7d) {
        int i;
        int i2;
        if (!C24750yX.areEqual(AbstractC93734aB.A0z(e7d, 0), C5D0.class)) {
            return false;
        }
        C5D0 c5d0 = (C5D0) e7d;
        int i3 = c5d0.A01;
        if (i3 == 0 && this.A01 == 0) {
            Drawable drawable = c5d0.A02;
            if (drawable.getConstantState() == null) {
                return false;
            }
            Drawable drawable2 = this.A02;
            if (drawable2.getConstantState() == null || !C24750yX.areEqual(drawable.getConstantState(), drawable2.getConstantState())) {
                return false;
            }
            boolean z = this.A04;
            i2 = c5d0.A04;
            i = z;
        } else {
            i2 = this.A01;
            i = i3;
        }
        return i == i2;
    }
}
