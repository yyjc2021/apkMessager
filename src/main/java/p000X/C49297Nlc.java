package p000X;

/* renamed from: X.Nlc */
/* loaded from: classes9.dex */
public final class C49297Nlc implements InterfaceC13200bS {

    /* renamed from: $t */
    public final int f2878$t;
    public final Object A00;

    public C49297Nlc(Object obj, int i) {
        this.f2878$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC13200bS
    public void BpL() {
        if (this.f2878$t != 0) {
            ((C44877L9r) this.A00).A01++;
        }
    }

    @Override // p000X.InterfaceC13200bS
    public void BpQ() {
        if (this.f2878$t == 0) {
            ((C3LN) this.A00).A00();
        } else {
            ((C44877L9r) this.A00).A00++;
        }
    }
}
