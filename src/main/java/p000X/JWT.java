package p000X;

/* loaded from: classes8.dex */
public final class JWT {
    public final CharSequence A00;
    public final Integer A01;
    public final Integer A02;

    public JWT(CharSequence charSequence, Integer num, Integer num2) {
        C18P.A1J(charSequence, num2);
        this.A00 = charSequence;
        this.A01 = num;
        this.A02 = num2;
    }

    public final C37935I1f A00() {
        C37935I1f c37935I1f = new C37935I1f();
        c37935I1f.A02 = this.A00;
        Integer num = this.A01;
        ((JSV) c37935I1f).A00 = num != null ? num.intValue() : Integer.MAX_VALUE;
        c37935I1f.A00 = this.A02.intValue() != 0 ? C0RG.A01 : C0RG.A00;
        return c37935I1f;
    }
}
