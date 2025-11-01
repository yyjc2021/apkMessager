package p000X;

import com.facebook.xapp.messaging.threadview.model.sticker.StickerPackMetadata;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class ANR implements InterfaceC165467o1 {
    public final C170317xO A00;
    public final InterfaceC21901AcL A01;
    public final InterfaceC22290AjA A02;
    public final C7sL A03;

    @NeverInline
    public ANR(C170317xO c170317xO, InterfaceC22290AjA interfaceC22290AjA) {
        C18P.A1I(interfaceC22290AjA, c170317xO);
        this.A02 = interfaceC22290AjA;
        this.A00 = c170317xO;
        this.A01 = EnumC149266xR.A0D;
        this.A03 = new C7sL(new C0DF(c170317xO));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC165467o1
    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C195599Kg c195599Kg;
        AbstractC93764aE.A0j(0, c44101wk, c1gb, interfaceC21908AcS);
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        StickerPackMetadata stickerPackMetadataA0g = AbstractC165617oR.A0g(interfaceC164647mX);
        C7sL c7sL = this.A03;
        C170317xO c170317xO = this.A00;
        if (c7sL.A02(c170317xO, interfaceC164647mX, stickerPackMetadataA0g, i)) {
            new C22445All(c170317xO, 8).invoke();
            InterfaceC22290AjA interfaceC22290AjA = this.A02;
            C188018sx c188018sx = new C188018sx(16, interfaceC164647mX, this);
            C195619Ki c195619Ki = new C195619Ki();
            c195619Ki.A00 = c1gb;
            c195619Ki.A01 = interfaceC22290AjA;
            c195619Ki.A02 = c188018sx;
            c195599Kg = c195619Ki;
        } else if (C7sL.A00(c170317xO, interfaceC164647mX, i)) {
            new C22445All(c170317xO, 12).invoke();
            int iBHM = this.A02.BHM(C41681s6.A00(c44101wk));
            C22445All c22445All = new C22445All(c170317xO, 11);
            C195609Kh c195609Kh = new C195609Kh();
            c195609Kh.A01 = c1gb;
            c195609Kh.A00 = iBHM;
            c195609Kh.A02 = c22445All;
            c195599Kg = c195609Kh;
        } else {
            if (!c7sL.A01(c170317xO, interfaceC164647mX, stickerPackMetadataA0g, i)) {
                return c1gb;
            }
            new C22445All(c170317xO, 10).invoke();
            int iBHM2 = this.A02.BHM(C41681s6.A00(c44101wk));
            C22445All c22445All2 = new C22445All(c170317xO, 9);
            C195599Kg c195599Kg2 = new C195599Kg();
            c195599Kg2.A01 = c1gb;
            c195599Kg2.A00 = iBHM2;
            c195599Kg2.A02 = c22445All2;
            c195599Kg = c195599Kg2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c195599Kg;
    }

    @Override // p000X.InterfaceC163077jr
    public /* bridge */ /* synthetic */ Object AoT() {
        return this.A01;
    }
}
