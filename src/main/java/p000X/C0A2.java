package p000X;

import android.view.View;
import android.view.WindowInsets;

/* renamed from: X.0A2, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0A2 extends C08280En {
    public static final C0A1 A00 = C0A1.A01(null, WindowInsets.CONSUMED);

    @Override // p000X.C0NR, p000X.C08290Eo
    public C0PO A0C(int i) {
        return C0PO.A01(this.A04.getInsets(C0VZ.A00(i)));
    }

    @Override // p000X.C0NR, p000X.C08290Eo
    public C0PO A0D(int i) {
        return C0PO.A01(this.A04.getInsetsIgnoringVisibility(C0VZ.A00(i)));
    }

    @Override // p000X.C0NR, p000X.C08290Eo
    public boolean A0J(int i) {
        return this.A04.isVisible(C0VZ.A00(i));
    }

    public C0A2(C0A1 c0a1, WindowInsets windowInsets) {
        super(c0a1, windowInsets);
    }

    @Override // p000X.C0NR, p000X.C08290Eo
    public final void A0F(View view) {
    }
}
