package p000X;

/* renamed from: X.0zq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C25090zq {
    public int A00;
    public int A01;
    public AnonymousClass115 A02;
    public AnonymousClass115 A03;
    public final C10Q A04 = new C10Q();

    public void A00() {
        while (true) {
            AnonymousClass115 anonymousClass115 = this.A03;
            if (anonymousClass115 == null) {
                this.A02 = null;
                this.A01 = 0;
                this.A00 = 0;
                return;
            } else {
                this.A03 = anonymousClass115.A01;
                C10Q c10q = this.A04;
                anonymousClass115.A01 = c10q.A00;
                c10q.A00 = anonymousClass115;
            }
        }
    }
}
