package p000X;

/* renamed from: X.17k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C270117k implements C48Y {

    /* renamed from: $t */
    public final int f50$t;
    public final Object A00;

    public C270117k(C22I c22i, int i) {
        this.f50$t = i;
        this.A00 = c22i;
    }

    private final void A00(C0V2 c0v2) {
        C22I c22i = (C22I) this.A00;
        if (c0v2 == null) {
            c0v2 = new C0UP(AnonymousClass001.A0P("can't backup data as no result return from SDK"));
        }
        c22i.A05(c0v2);
    }

    private final void A01(C0V2 c0v2) {
        C22I c22i = (C22I) this.A00;
        if (c0v2 == null) {
            c0v2 = new C0UP(AnonymousClass001.A0P("can't backup data as no result return from SDK"));
        }
        c22i.A05(c0v2);
    }

    @Override // p000X.C48Y
    public /* bridge */ /* synthetic */ void Ct4(Object obj) {
        C0V2 c0v2 = (C0V2) obj;
        if (this.f50$t != 0) {
            A01(c0v2);
        } else {
            A00(c0v2);
        }
    }
}
