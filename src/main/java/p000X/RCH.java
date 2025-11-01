package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RCH implements InterfaceC55738Rnd {
    public C51316OqH A00;
    public C104044tm A01;
    public C34431GRk A02;
    public H9G A03;
    public MediaResource A04;
    public InterfaceC55736Rnb A05;
    public String A06;
    public String A07;

    @Override // p000X.InterfaceC55738Rnd
    public InterfaceC55943Rsu AJ7(PeU peU) {
        EnumC44931LCz enumC44931LCz;
        MediaResource mediaResource = this.A04;
        if (ThreadKey.A0p(mediaResource.A0K)) {
            enumC44931LCz = EnumC44931LCz.A17;
        } else {
            C24750yX.A0G(peU, 0);
            int iOrdinal = peU.ordinal();
            if (iOrdinal == 0) {
                enumC44931LCz = EnumC44931LCz.A1B;
            } else {
                if (iOrdinal != 1) {
                    throw AnonymousClass001.A0P(AbstractC76793hO.A00(129));
                }
                enumC44931LCz = EnumC44931LCz.A1C;
            }
        }
        C51316OqH c51316OqH = this.A00;
        C34431GRk c34431GRk = this.A02;
        H9G h9g = this.A03;
        String str = this.A06;
        C51855P6m c51855P6m = new C51855P6m();
        ((RCE) c51855P6m).A00 = enumC44931LCz;
        ((RCE) c51855P6m).A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c51855P6m.A00 = c34431GRk;
        c51855P6m.A02 = mediaResource;
        c51855P6m.A01 = h9g;
        c51855P6m.A03 = str;
        C104044tm c104044tm = this.A01;
        InterfaceC55736Rnb interfaceC55736Rnb = this.A05;
        String str2 = this.A07;
        boolean zA0V = C24750yX.A0V(peU, c51316OqH);
        C18O.A1O(c104044tm, 4, str2);
        C51313OqE c51313OqE = new C51313OqE(c51316OqH);
        c51313OqE.A02 = enumC44931LCz;
        C51316OqH c51316OqH2 = new C51316OqH(c51313OqE);
        RCG rcg = new RCG();
        rcg.A00 = c51316OqH2;
        rcg.A03 = c51855P6m;
        rcg.A01 = c104044tm;
        rcg.A02 = interfaceC55736Rnb;
        rcg.A04 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (peU == PeU.A03 || peU == PeU.A02) {
            rcg.A07 = zA0V;
            rcg.A06 = zA0V;
            rcg.A05 = zA0V;
        }
        return rcg;
    }
}
