package p000X;

import com.facebook.user.model.User;

/* loaded from: classes7.dex */
public final class GwJ implements E8P {
    public final /* synthetic */ C32880Fdu A00;
    public final /* synthetic */ InterfaceC36422HSc A01;
    public final /* synthetic */ User A02;
    public final /* synthetic */ boolean A03;

    public GwJ(C32880Fdu c32880Fdu, InterfaceC36422HSc interfaceC36422HSc, User user, boolean z) {
        this.A00 = c32880Fdu;
        this.A02 = user;
        this.A03 = z;
        this.A01 = interfaceC36422HSc;
    }

    @Override // p000X.E8P
    public void BuG(boolean z) {
        FvL fvL = this.A00.A02;
        User user = this.A02;
        boolean z2 = !this.A03;
        C33764FvK c33764FvK = fvL.A00.A06;
        if (c33764FvK != null) {
            EVq.A08(c33764FvK.A00, user, z2);
        }
    }
}
