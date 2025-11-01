package p000X;

import android.text.Spannable;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8xz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C190458xz extends AbstractC187958sr {
    public final C22586Ao5 A00;

    @NeverInline
    public C190458xz(C22586Ao5 c22586Ao5) {
        C24750yX.A0G(c22586Ao5, 1);
        this.A00 = c22586Ao5;
    }

    public static final void A00(Spannable spannable, C7JL c7jl, Object obj) {
        int i = c7jl.A01;
        int i2 = i;
        int length = spannable.length();
        if (i > length) {
            i = length;
        }
        int i3 = i2 + c7jl.A00;
        int length2 = spannable.length();
        int i4 = i3;
        if (i3 > length2) {
            i4 = length2;
        }
        if (i < 0 || i4 <= 0) {
            return;
        }
        int length3 = spannable.length();
        if (i2 > length3) {
            i2 = length3;
        }
        int length4 = spannable.length();
        if (i3 > length4) {
            i3 = length4;
        }
        spannable.setSpan(obj, i2, i3, 33);
    }
}
