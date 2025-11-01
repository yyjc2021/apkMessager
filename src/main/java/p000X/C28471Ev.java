package p000X;

import java.util.Arrays;

/* renamed from: X.1Ev, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C28471Ev {
    public final long A00;

    public C28471Ev(long j) {
        this.A00 = j;
    }

    public boolean equals(Object obj) {
        return this == obj || (obj != null && getClass() == obj.getClass() && this.A00 == ((C28471Ev) obj).A00);
    }

    public int hashCode() {
        return Arrays.hashCode(C18N.A1a(this.A00));
    }
}
