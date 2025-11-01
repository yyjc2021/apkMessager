package p000X;

/* renamed from: X.Qyc */
/* loaded from: classes10.dex */
public final class C54224Qyc implements InterfaceC161707hY {

    /* renamed from: $t */
    public final int f3155$t;
    public final Object A00;

    public C54224Qyc(Object obj, int i) {
        this.f3155$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC161707hY
    public final void BUk(Object obj) {
        switch (this.f3155$t) {
            case 0:
                ((InterfaceC56027RuY) obj).C0Q((C6MT) this.A00);
                return;
            case 1:
                throw AnonymousClass001.A0R("onCompleted");
            default:
                throw AnonymousClass001.A0R("onError");
        }
    }
}
