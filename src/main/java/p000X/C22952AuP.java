package p000X;

import android.view.View;
import com.facebook.media.attachment.Kaleidoscope;

/* renamed from: X.AuP, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22952AuP {
    public final int A00;
    public final C0SZ A01;

    public C22952AuP(C0SZ c0sz, int i) {
        this.A00 = i;
        this.A01 = c0sz;
    }

    public final int A00() {
        int i;
        int i2;
        if (A02()) {
            i = this.A00;
            int i3 = AbstractC44311x6.A00;
            i2 = Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING;
        } else {
            C0SZ c0sz = this.A01;
            if (c0sz == null) {
                return AbstractC44311x6.A00;
            }
            i = c0sz.A00;
            int i4 = AbstractC44311x6.A00;
            i2 = Integer.MIN_VALUE;
        }
        return View.MeasureSpec.makeMeasureSpec(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int A01(int i) {
        C0SZ c0sz = new C0SZ(i);
        int i2 = this.A00;
        C0SZ c0sz2 = new C0SZ(i2);
        C0SZ c0sz3 = this.A01;
        if (c0sz3 != null) {
            int i3 = c0sz3.A00;
            int i4 = i2 ^ Integer.MIN_VALUE;
            int i5 = Integer.MIN_VALUE ^ i3;
            if (i4 != i5 && i4 < i5) {
                i2 = i3;
            }
            C0SZ c0sz4 = new C0SZ(i2);
            if (c0sz2.compareTo(c0sz4) > 0) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Cannot coerce value to an empty range: maximum ");
                sbA0k.append(c0sz4);
                sbA0k.append(" is less than minimum ");
                sbA0k.append(c0sz2);
                throw AnonymousClass001.A0L(AnonymousClass001.A0g(sbA0k, '.'));
            }
            if (c0sz.compareTo(c0sz2) >= 0) {
                c0sz2 = c0sz4;
                if (c0sz.compareTo(c0sz4) <= 0) {
                }
            }
        } else if (c0sz.compareTo(c0sz2) >= 0) {
            c0sz2 = c0sz;
        }
        return c0sz2.A00;
    }

    public final boolean A02() {
        C0SZ c0sz = this.A01;
        return c0sz != null && this.A00 == c0sz.A00;
    }
}
