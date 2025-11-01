package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.7zu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C171737zu {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public long A05;
    public Function0 A06;

    public final boolean A00() {
        long jLongValue = ((Number) this.A06.invoke()).longValue();
        long j = this.A05;
        if (jLongValue < j) {
            return true;
        }
        if (j <= 0) {
            return false;
        }
        this.A03 = 0;
        this.A05 = 0L;
        return false;
    }
}
