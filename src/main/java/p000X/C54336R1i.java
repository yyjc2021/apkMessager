package p000X;

import com.facebook.cameracore.ardelivery.model.ARRequestAsset;

/* renamed from: X.R1i, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54336R1i implements OW7 {
    public final /* synthetic */ ARRequestAsset A00;
    public final /* synthetic */ InterfaceC55530Rjv A01;

    public C54336R1i(ARRequestAsset aRRequestAsset, InterfaceC55530Rjv interfaceC55530Rjv) {
        this.A01 = interfaceC55530Rjv;
        this.A00 = aRRequestAsset;
    }

    @Override // p000X.OW7
    public void C4T(MMH mmh) {
        C24750yX.A0G(mmh, 0);
    }

    @Override // p000X.OW7
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        InterfaceC55530Rjv interfaceC55530Rjv;
        C52788PtO c52788PtO = (C52788PtO) obj;
        if (c52788PtO == null || c52788PtO.A00() == null || (interfaceC55530Rjv = this.A01) == null) {
            return;
        }
        ARRequestAsset aRRequestAsset = this.A00;
        R2X r2x = (R2X) interfaceC55530Rjv;
        if (aRRequestAsset != null) {
            C53457QId c53457QId = r2x.A00;
            R7L r7l = c53457QId.A01;
            if (r7l == null) {
                C24750yX.A0O("liteCameraController");
                throw C0RU.createAndThrow();
            }
            InterfaceC56160Rwz interfaceC56160RwzA02 = R7L.A02(r7l, InterfaceC56142Rwh.A01);
            C24750yX.A0C(interfaceC56160RwzA02);
            ((InterfaceC56142Rwh) interfaceC56160RwzA02).Cyd(aRRequestAsset, null, new R2U(c53457QId, 0), r2x.A01, r2x.A02);
        }
    }
}
