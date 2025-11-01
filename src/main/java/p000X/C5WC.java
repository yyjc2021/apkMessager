package p000X;

import android.text.style.ForegroundColorSpan;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.5WC, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5WC extends ForegroundColorSpan {
    public final EnumC134246Ry A00;
    public final Integer A01;
    public final int A02;

    @NeverInline
    public C5WC(EnumC134246Ry enumC134246Ry, Integer num, int i) {
        super(i);
        this.A02 = i;
        this.A00 = enumC134246Ry;
        this.A01 = num;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5WC) {
                C5WC c5wc = (C5WC) obj;
                if (this.A02 != c5wc.A02 || this.A00 != c5wc.A00 || !C24750yX.areEqual(this.A01, c5wc.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A00, this.A02 * 31) + AnonymousClass001.A00(this.A01);
    }
}
