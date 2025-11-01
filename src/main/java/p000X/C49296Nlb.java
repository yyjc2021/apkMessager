package p000X;

/* renamed from: X.Nlb */
/* loaded from: classes9.dex */
public final class C49296Nlb implements InterfaceC13200bS {
    public final /* synthetic */ C95524de A00;

    public C49296Nlb(C95524de c95524de) {
        this.A00 = c95524de;
    }

    @Override // p000X.InterfaceC13200bS
    public void BpL() {
        C95524de c95524de = this.A00;
        if (true != c95524de.A01.getAndSet(true)) {
            C95524de.A02(c95524de);
        }
    }

    @Override // p000X.InterfaceC13200bS
    public void BpQ() {
        C95524de c95524de = this.A00;
        if (false != c95524de.A01.getAndSet(false)) {
            C95524de.A01(c95524de);
        }
    }
}
