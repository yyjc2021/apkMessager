package p000X;

import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes8.dex */
public final class IF2 extends C0JW {
    public final int A00;
    public final int A01;

    @NeverInline
    public IF2(int i, int i2) {
        this.A01 = i;
        this.A00 = i2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof IF2) {
                IF2 if2 = (IF2) obj;
                if (this.A01 != if2.A01 || this.A00 != if2.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A01 * 31) + this.A00;
    }
}
