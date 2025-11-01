package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$style.C01942;
import com.facebook.smartcapture.p109ui.XMDSIdCaptureUi;
import com.facebook.smartcapture.resources.XMDSResourcesProvider;

/* loaded from: classes9.dex */
public final class M1H extends QRL {
    public FbUserSession A00;
    public InterfaceC90234Iy A01;
    public C1Ae A02;
    public C32371Zp A03;

    @Override // p000X.QRL
    public void A02(Integer num) {
        C24750yX.A0G(num, 0);
        this.A0A = num;
        super.A00 = C01942._name_removed__res_0x7f1f033e;
        this.A09 = new XMDSIdCaptureUi();
        this.A07 = new XMDSResourcesProvider();
    }
}
