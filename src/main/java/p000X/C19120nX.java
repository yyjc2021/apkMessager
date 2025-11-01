package p000X;

/* renamed from: X.0nX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C19120nX implements AnonymousClass119 {

    /* renamed from: $t */
    public final int f11$t;
    public final Object A00;

    public C19120nX(C0M4 c0m4, int i) {
        this.f11$t = i;
        this.A00 = c0m4;
    }

    @Override // p000X.AnonymousClass119
    public void CqO(String str) {
        ((C0NH) ((C0M4) this.A00).get()).DBI(this.f11$t != 0 ? "SecureContextHelperDICodemod" : "SecureContextHelperDI", str);
    }

    @Override // p000X.AnonymousClass119
    public void CqP(String str, String str2, Throwable th) {
        ((C0NH) ((C0M4) this.A00).get()).softReport(this.f11$t != 0 ? "SecureContextHelperDICodemod" : "SecureContextHelperDI", str2, th);
    }
}
