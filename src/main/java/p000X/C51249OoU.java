package p000X;

import com.google.repack.protobuf.MessageLite;

/* renamed from: X.OoU */
/* loaded from: classes10.dex */
public final class C51249OoU implements InterfaceC55763Ro7 {
    public static final C51185OmD A01 = C51185OmD.A00();
    public final AbstractC51181Om7 A00;

    public C51249OoU(AbstractC51181Om7 defaultInstance) {
        this.A00 = defaultInstance;
    }

    @Override // p000X.InterfaceC55763Ro7
    public /* bridge */ /* synthetic */ MessageLite CgW(AbstractC51192OmL data) throws Throwable {
        C51185OmD c51185OmD = A01;
        C51193OmM c51193OmM = (C51193OmM) data;
        C51186OmE c51186OmEA06 = AbstractC51189OmH.A06(c51193OmM.bytes, c51193OmM.A06(), c51193OmM.A02());
        AbstractC51181Om7 abstractC51181Om7A02 = AbstractC51181Om7.A02(c51186OmEA06, c51185OmD, this.A00);
        try {
            if (c51186OmEA06.A01 != 0) {
                c51186OmEA06.A0W(0);
            }
            if (abstractC51181Om7A02.isInitialized()) {
                return abstractC51181Om7A02;
            }
            Pd4 pd4A01 = Pd4.A01(new C55184Rc4().getMessage());
            pd4A01.unfinishedMessage = abstractC51181Om7A02;
            throw pd4A01;
        } catch (Pd4 e) {
            e.unfinishedMessage = abstractC51181Om7A02;
            throw e;
        }
    }

    public C51249OoU() {
    }
}
