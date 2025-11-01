package p000X;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;

/* renamed from: X.HZw */
/* loaded from: classes8.dex */
public final class C36586HZw {
    public int A00;
    public int A01;
    public Canvas A02;
    public final /* synthetic */ C36585HZv A03;

    public C36586HZw(C36585HZv c36585HZv) {
        this.A03 = c36585HZv;
    }

    public final void A00() {
        int i;
        Canvas canvas;
        if (this.A02 != null) {
            int i2 = this.A00;
            C36585HZv c36585HZv = this.A03;
            int length = c36585HZv.A04.length;
            while (true) {
                if (i2 >= length) {
                    i = this.A01;
                    break;
                }
                C50372Jt c50372Jt = c36585HZv.A04[i2];
                if (c50372Jt != null) {
                    if (c50372Jt.A01.A07.A04 == C0RG.A01) {
                        i = i2 + 1;
                        break;
                    } else if (c50372Jt.A02 && (canvas = this.A02) != null) {
                        Object obj = c50372Jt.A04;
                        C24750yX.A0K(obj, "null cannot be cast to non-null type android.graphics.drawable.Drawable");
                        ((Drawable) obj).draw(canvas);
                    }
                }
                i2++;
            }
            this.A00 = i;
        }
    }
}
