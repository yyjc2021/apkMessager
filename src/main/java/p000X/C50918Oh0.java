package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* renamed from: X.Oh0, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C50918Oh0 implements InterfaceC55816RqC {
    public String A01;
    public final InterfaceC51007OiR A02;
    public String A00 = XplatRemoteAsset.UNKNOWN;
    public final C50933OhF A03 = new C50933OhF(20, true);
    public volatile String A04 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;

    public C50918Oh0(InterfaceC51007OiR interfaceC51007OiR) {
        this.A02 = interfaceC51007OiR;
    }

    public void A00(String str, String str2) {
        if (C24750yX.areEqual(this.A04, str)) {
            return;
        }
        this.A04 = str;
        if (str2 != null) {
            str = AbstractC10760Rg.A0b(str, str2, '-');
        }
        this.A03.A01(str);
    }

    @Override // p000X.InterfaceC55816RqC
    public void Ce9() {
        this.A00 = "view_attached";
        InterfaceC51007OiR interfaceC51007OiR = this.A02;
        String str = this.A01;
        if (str == null) {
            str = StrictModeDI.empty;
        }
        interfaceC51007OiR.BiR(str, "surface_state_attach_player_view");
        A00("ATTACH_PLAYER_VIEW", null);
    }

    @Override // p000X.InterfaceC55816RqC
    public void CeG() {
        A00("DETACH_PLAYER_VIEW", null);
        InterfaceC51007OiR interfaceC51007OiR = this.A02;
        String str = this.A01;
        if (str == null) {
            str = StrictModeDI.empty;
        }
        interfaceC51007OiR.BiR(str, "surface_state_detach_player_view");
    }
}
