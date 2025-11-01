package p000X;

/* loaded from: classes8.dex */
public final class HXR implements InterfaceC44378Kvg {

    /* renamed from: $t */
    public final int f2149$t;
    public final Object A00;
    public final Object A01;

    public HXR(C36731HcJ c36731HcJ, InterfaceC44378Kvg interfaceC44378Kvg, int i) {
        this.f2149$t = i;
        this.A01 = c36731HcJ;
        this.A00 = interfaceC44378Kvg;
    }

    @Override // p000X.InterfaceC44378Kvg
    public /* bridge */ /* synthetic */ void CV0(Object obj) {
        HYT hyt;
        int i = this.f2149$t;
        HYS hys = (HYS) obj;
        C24750yX.A0G(hys, 0);
        C36731HcJ c36731HcJ = (C36731HcJ) this.A01;
        Object obj2 = c36731HcJ.A04;
        InterfaceC44378Kvg interfaceC44378Kvg = (InterfaceC44378Kvg) this.A00;
        synchronized (obj2) {
            if (i != 0) {
                HYT hyt2 = c36731HcJ.A00;
                if (hyt2 == null) {
                    C24750yX.A0O("snapshot");
                    throw C0RU.createAndThrow();
                }
                hyt = new HYT(hyt2.A00, hys);
                c36731HcJ.A00 = hyt;
                interfaceC44378Kvg.CV0(hyt);
            } else {
                HYT hyt3 = c36731HcJ.A00;
                if (hyt3 == null) {
                    C24750yX.A0O("snapshot");
                    throw C0RU.createAndThrow();
                }
                hyt = new HYT(hys, hyt3.A01);
                c36731HcJ.A00 = hyt;
                interfaceC44378Kvg.CV0(hyt);
            }
        }
    }
}
