package p000X;

/* loaded from: classes8.dex */
public final class KFZ implements InterfaceC44327Kum {
    public final /* synthetic */ C2JG A00;
    public final /* synthetic */ C38414IKl A01;

    public KFZ(C2JG c2jg, C38414IKl c38414IKl) {
        this.A01 = c38414IKl;
        this.A00 = c2jg;
    }

    @Override // p000X.InterfaceC44327Kum
    public void Cdz(Integer num) {
        C24750yX.A0G(num, 0);
        InterfaceC44327Kum interfaceC44327Kum = this.A01.A00.A04;
        if (interfaceC44327Kum != null) {
            interfaceC44327Kum.Cdz(num);
        }
        C2JG c2jg = this.A00;
        if (AbstractC165627oS.A1Y(c2jg) && num == C0RG.A01) {
            AnonymousClass001.A09().postDelayed(new RunnableC42988KTo(c2jg), 500L);
        }
    }
}
