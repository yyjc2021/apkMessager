package p000X;

import com.facebook.messaging.wellbeing.ondevicenudity.plugins.banners.cta.receiver.ODNCBannerReceiverCtaHandler;
import com.facebook.user.model.User;

/* loaded from: classes5.dex */
public final class AC1 implements InterfaceC75793dd {
    public final /* synthetic */ C273418w A00;
    public final /* synthetic */ ODNCBannerReceiverCtaHandler A01;
    public final /* synthetic */ InterfaceC22035AeX A02;

    public AC1(C273418w c273418w, ODNCBannerReceiverCtaHandler oDNCBannerReceiverCtaHandler, InterfaceC22035AeX interfaceC22035AeX) {
        this.A02 = interfaceC22035AeX;
        this.A01 = oDNCBannerReceiverCtaHandler;
        this.A00 = c273418w;
    }

    @Override // p000X.InterfaceC75793dd
    public final void CQL(User user) throws NumberFormatException {
        if (user != null) {
            ODNCBannerReceiverCtaHandler oDNCBannerReceiverCtaHandler = this.A01;
            ((C34424GQq) C273418w.A0D(this.A00)).A07(oDNCBannerReceiverCtaHandler.A01, oDNCBannerReceiverCtaHandler.A02, null, FNA.A0f, user);
        }
        InterfaceC22035AeX interfaceC22035AeX = this.A02;
        if (interfaceC22035AeX != null) {
            interfaceC22035AeX.Br7(0L);
        }
    }
}
