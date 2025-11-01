package p000X;

/* renamed from: X.0J7, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0J7 extends C0Kd {
    public volatile InterfaceC14850eH A00;

    @Override // p000X.C0Kd
    public /* bridge */ /* synthetic */ AbstractC14600ds A03() {
        return new C0J5();
    }

    @Override // p000X.C0Kd
    public /* bridge */ /* synthetic */ boolean A04(AbstractC14600ds abstractC14600ds) {
        boolean zBEW;
        C0J5 c0j5 = (C0J5) abstractC14600ds;
        synchronized (this) {
            C24750yX.A0G(c0j5, 0);
            InterfaceC14850eH interfaceC14850eH = this.A00;
            zBEW = interfaceC14850eH != null ? interfaceC14850eH.BEW(c0j5) : false;
        }
        return zBEW;
    }
}
