package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.9gy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C201379gy {
    public int A00;
    public ImmutableList A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C201379gy) {
                C201379gy c201379gy = (C201379gy) obj;
                if (this.A00 != c201379gy.A00 || !C24750yX.areEqual(this.A01, c201379gy.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, this.A00 + 31);
    }
}
