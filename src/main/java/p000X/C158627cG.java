package p000X;

/* renamed from: X.7cG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C158627cG implements InterfaceC50456OTm {

    /* renamed from: $t */
    public final int f392$t;
    public final Object A00;
    public final Object A01;

    public C158627cG(Object obj, Object obj2, int i) {
        this.f392$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.InterfaceC50456OTm
    public final void BUl(Throwable th) {
        if (this.f392$t != 0) {
            C18960nH.A0H("ClickIDHelper", "Failed to load click ID", th);
            ((C4LW) this.A01).onFailure(th);
            return;
        }
        C24750yX.A0G(th, 0);
        th.getMessage();
        C99444kj c99444kj = (C99444kj) this.A01;
        AbstractC99534ks.A00(EnumC99524kr.A03, c99444kj.A02, null, null, c99444kj.A04, th.getMessage());
    }
}
