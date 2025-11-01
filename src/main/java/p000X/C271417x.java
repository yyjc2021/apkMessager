package p000X;

/* renamed from: X.17x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C271417x implements InterfaceC50456OTm {

    /* renamed from: $t */
    public final int f63$t;
    public final Object A00;

    public C271417x(Object obj, int i) {
        this.f63$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC50456OTm
    public final void BUl(Throwable th) {
        if (this.f63$t == 0) {
            ((AbstractC62992t9) this.A00).setException(th);
        } else {
            ((AnonymousClass415) this.A00).A01(th instanceof Exception ? (Exception) th : new RuntimeException("Unknown error", th));
        }
    }
}
