package p000X;

import java.util.Arrays;

/* renamed from: X.3mq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C79563mq implements Comparable {
    public final int A00;
    public final int A01;

    public C79563mq(int i, int i2) {
        this.A01 = i;
        this.A00 = i2;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        C79563mq c79563mq = (C79563mq) obj;
        C24750yX.A0G(c79563mq, 0);
        return C24750yX.A00(this.A01, c79563mq.A01);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C79563mq)) {
            return false;
        }
        C79563mq c79563mq = (C79563mq) obj;
        return c79563mq.A01 == this.A01 && c79563mq.A00 == this.A00;
    }

    public int hashCode() {
        return Arrays.hashCode(AnonymousClass001.A1a(Integer.valueOf(this.A01), this.A00));
    }
}
