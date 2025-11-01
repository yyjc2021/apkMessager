package p000X;

/* renamed from: X.33B, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C33B extends C1H4 {
    public CharSequence A00;
    public boolean A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        Integer num;
        Integer num2;
        C29Y c29y = C29X.A02;
        C29X c29x = new C29X(null, new C61692qy(C0RG.A08, "thread_last_msg", 2));
        if (this.A01) {
            num = C0RG.A0c;
            num2 = C0RG.A15;
        } else {
            num = C0RG.A0e;
            num2 = C0RG.A0u;
        }
        return new C9NZ(c29x, C29W.A08, this.A00, num2, num, 1, false);
    }
}
