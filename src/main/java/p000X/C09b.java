package p000X;

/* renamed from: X.09b, reason: invalid class name */
/* loaded from: classes.dex */
public final class C09b implements AnonymousClass119 {
    public AnonymousClass119 A00;

    @Override // p000X.AnonymousClass119
    public void CqO(String str) {
        AnonymousClass119 anonymousClass119;
        synchronized (this) {
            anonymousClass119 = this.A00;
        }
        anonymousClass119.CqO(str);
    }

    @Override // p000X.AnonymousClass119
    public void CqP(String str, String str2, Throwable th) {
        AnonymousClass119 anonymousClass119;
        synchronized (this) {
            anonymousClass119 = this.A00;
        }
        anonymousClass119.CqP(str, str2, th);
    }

    public C09b() {
        AnonymousClass154 anonymousClass154 = new AnonymousClass154();
        synchronized (this) {
            this.A00 = anonymousClass154;
        }
    }
}
