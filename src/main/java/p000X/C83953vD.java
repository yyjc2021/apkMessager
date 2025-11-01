package p000X;

/* renamed from: X.3vD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C83953vD implements AnonymousClass119 {
    public final C0NH A00;
    public final String A01;

    public C83953vD(C0NH c0nh, String str) {
        this.A00 = c0nh;
        this.A01 = str;
    }

    @Override // p000X.AnonymousClass119
    public void CqO(String str) {
        this.A00.DBI(this.A01, str);
    }

    @Override // p000X.AnonymousClass119
    public void CqP(String str, String str2, Throwable th) {
        this.A00.softReport(str, str2, th);
    }
}
