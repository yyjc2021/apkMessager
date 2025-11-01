package p000X;

import android.os.Build;

/* renamed from: X.0A3 */
/* loaded from: classes.dex */
public final class C0A3 {
    public final AbstractC09330Kc A00;

    public C0A3(C0A1 c0a1) {
        AbstractC09330Kc c08270El;
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            c08270El = new C0A4(c0a1);
        } else if (i >= 29) {
            c08270El = new C08270El(c0a1);
        } else {
            C0VX c0vx = new C0VX(c0a1);
            c0vx.A00 = c0a1.A02();
            c08270El = c0vx;
        }
        this.A00 = c08270El;
    }

    public C0A3() {
        AbstractC09330Kc c0vx;
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            c0vx = new C0A4();
        } else if (i >= 29) {
            c0vx = new C08270El();
        } else {
            c0vx = new C0VX();
        }
        this.A00 = c0vx;
    }
}
