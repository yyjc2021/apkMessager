package p000X;

import android.graphics.Paint;
import android.graphics.drawable.Drawable;

/* renamed from: X.49x, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C49x extends Drawable.ConstantState {
    public int A00;
    public final Paint A01;
    public final C49E A02;

    public C49x(C49x c49x) {
        C24750yX.A0G(c49x, 1);
        this.A02 = c49x.A02;
        this.A01 = new Paint(c49x.A01);
        this.A00 = c49x.A00;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return 0;
    }

    public C49x(C49E c49e) {
        this.A02 = c49e;
        this.A01 = new Paint(6);
        this.A00 = 119;
    }
}
