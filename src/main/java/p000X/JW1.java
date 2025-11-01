package p000X;

/* loaded from: classes8.dex */
public final class JW1 {
    public final CharSequence A00;
    public final Integer A01;

    public JW1(CharSequence charSequence, Integer num) {
        C24750yX.A0G(charSequence, 1);
        this.A00 = charSequence;
        this.A01 = num;
    }

    public final C37934I1e A00() {
        C37934I1e c37934I1e = new C37934I1e();
        c37934I1e.A02 = this.A00;
        Integer num = this.A01;
        c37934I1e.A00 = num != null ? num.intValue() : Integer.MAX_VALUE;
        return c37934I1e;
    }
}
