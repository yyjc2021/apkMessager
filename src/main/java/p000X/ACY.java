package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.threadview.model.sticker.StickerPackMetadata;

/* loaded from: classes5.dex */
public final class ACY implements InterfaceC22167Agv {
    public final C273418w A00;
    public final ThreadKey A01;
    public final AIA A02;
    public final C9ZB A03;

    public ACY(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 1);
        this.A01 = threadKey;
        this.A00 = AbstractC165607oQ.A0M();
        this.A03 = C9ZB.A0L;
        this.A02 = new AIA(this, 0);
    }

    @Override // p000X.InterfaceC22167Agv
    public C209489xe AL5(InterfaceC21908AcS interfaceC21908AcS) {
        C186938qr c186938qrA00 = C186938qr.A00();
        c186938qrA00.A02(this.A02);
        c186938qrA00.A06 = C9ZB.A0L;
        c186938qrA00.A04 = 2132025717;
        c186938qrA00.A00 = R.attr._name_removed__res_0x7f040bca;
        return C186938qr.A01(EnumC34131dQ.A0s, AbstractC165617oR.A0D(this.A00), c186938qrA00);
    }

    @Override // p000X.InterfaceC22167Agv
    public C9ZB BLS() {
        return this.A03;
    }

    @Override // p000X.InterfaceC22167Agv
    public boolean BWn(Capabilities capabilities, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(interfaceC164647mX, 0);
        StickerPackMetadata stickerPackMetadataA0g = AbstractC165617oR.A0g(interfaceC164647mX);
        if (!C24750yX.areEqual(stickerPackMetadataA0g != null ? stickerPackMetadataA0g.A05 : null, "2191329907595522")) {
            return false;
        }
        C141846kI c141846kI = AbstractC141836kH.A00;
        C2M9 c2m9 = this.A01.A06;
        C24750yX.A0B(c2m9);
        return c141846kI.A01(c2m9);
    }
}
