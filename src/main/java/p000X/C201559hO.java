package p000X;

import java.util.Arrays;

/* renamed from: X.9hO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C201559hO {
    public int A00;
    public int A01;
    public C127185yz A02;
    public String A03;
    public boolean A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof C201559hO)) {
                C201559hO c201559hO = (C201559hO) obj;
                if (C24750yX.areEqual(this.A03, c201559hO.A03) && this.A04 == c201559hO.A04) {
                    C127185yz c127185yz = this.A02;
                    C127185yz c127185yz2 = c201559hO.A02;
                    if (c127185yz != null) {
                        if (c127185yz.equals(c127185yz2)) {
                        }
                    } else if (c127185yz2 != null) {
                        return false;
                    }
                    if (this.A00 != c201559hO.A00 || this.A01 != c201559hO.A01) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A03, Boolean.valueOf(this.A04), this.A02, Integer.valueOf(this.A00), Integer.valueOf(this.A01), getClass()});
    }
}
