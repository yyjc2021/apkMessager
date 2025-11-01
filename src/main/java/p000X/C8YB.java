package p000X;

import java.util.Arrays;

/* renamed from: X.8YB, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8YB {
    public final String A00;
    public final String A01;

    public C8YB(String str, String str2) {
        this.A00 = str;
        this.A01 = str2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C8YB c8yb = (C8YB) obj;
                if (!AbstractC57752iI.A00(this.A00, c8yb.A00) || !AbstractC57752iI.A00(this.A01, c8yb.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A00, this.A01});
    }
}
