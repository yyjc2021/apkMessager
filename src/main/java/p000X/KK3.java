package p000X;

/* loaded from: classes8.dex */
public final class KK3 implements InterfaceC44379Kvh {
    public final InterfaceC44379Kvh A00;

    public KK3(InterfaceC44379Kvh interfaceC44379Kvh) {
        this.A00 = interfaceC44379Kvh;
    }

    @Override // p000X.InterfaceC44379Kvh
    public boolean DEn(HTZ htz) {
        C24750yX.A0G(htz, 0);
        C36538HXr c36538HXr = HYU.A01;
        Object objA01 = c36538HXr.A01();
        c36538HXr.A02(0);
        try {
            return this.A00.DEn(htz);
        } finally {
            c36538HXr.A02(objA01);
        }
    }
}
