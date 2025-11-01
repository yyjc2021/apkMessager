package p000X;

/* loaded from: classes11.dex */
public final class TL8 {
    public InterfaceC60127U9r A00;
    public TGY A01;
    public TEd A02;
    public boolean A03;

    public static void A00(TL8 tl8) {
        TGY tgy = tl8.A01;
        if (tgy.A01) {
            C57192SiO c57192SiO = tl8.A02.A00;
            c57192SiO.A06 = true;
            C30441Nv c30441NvA00 = TKz.A00(c57192SiO.A02.A04);
            c30441NvA00.A00.remove(c57192SiO.A03);
            return;
        }
        InterfaceC60129U9t interfaceC60129U9t = (InterfaceC60129U9t) tgy.A00;
        if (interfaceC60129U9t == null) {
            A01(tl8, null);
        } else {
            interfaceC60129U9t.Ct6(new TmT(interfaceC60129U9t, tl8), tl8.A02, null);
        }
    }

    public static void A01(TL8 tl8, Object obj) {
        tl8.A01 = tl8.A00.BlQ(obj);
        A00(tl8);
    }
}
