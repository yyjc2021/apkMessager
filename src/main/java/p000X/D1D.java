package p000X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.stickers.model.Sticker;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.suggested.event.SuggestedGifClickEvent;
import com.facebook.xapp.messaging.contentsearch.messengerexternalmedia.model.MessengerExternalMediaResource;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public abstract class D1D {
    public static final C2Q6 A00(View view, Fragment fragment, FbUserSession fbUserSession, EnumC25882CIc enumC25882CIc, C41681s6 c41681s6, InterfaceC881248q interfaceC881248q, C146426sY c146426sY, Sticker sticker, InterfaceC22548AnS interfaceC22548AnS, Capabilities capabilities, C4H5 c4h5, InterfaceC30135E9v interfaceC30135E9v, COR cor, InterfaceC163967lM interfaceC163967lM, int i, boolean z) {
        C24750yX.A0G(sticker, 2);
        AbstractC93764aE.A14(fbUserSession, capabilities, c4h5);
        C24750yX.A0G(interfaceC22548AnS, 8);
        if (!C5x9.A02(sticker, capabilities)) {
            return C2Q6.A02.A00();
        }
        C2Q5 c2q5A0X = AbstractC22352AkD.A0X();
        BZS bzsA05 = C25482BxK.A05(c41681s6);
        bzsA05.A2Q(fbUserSession);
        bzsA05.A2R(sticker);
        bzsA05.A27(sticker);
        C29Y c29y = C29X.A02;
        AbstractC49322Fi.A00(bzsA05, AbstractC22362AkN.A0e(C61682qx.A00(AbstractC165637oT.A0V(C0RG.A03, new C29748Dxh(c41681s6, enumC25882CIc, view, interfaceC30135E9v, sticker, cor, interfaceC22548AnS, c4h5, c146426sY, fragment, 1, z), 2), C0RG.A00, 0, AbstractC480029j.A05(interfaceC881248q, C01882._name_removed__res_0x7f19004c)), interfaceC881248q, C01882._name_removed__res_0x7f19004c, 0));
        bzsA05.A1t(AnonymousClass277.START, i == 0 ? 2 : 0);
        C49332Fj c49332FjA00 = C22405Al5.A00(c4h5, 36);
        C25482BxK c25482BxK = bzsA05.A01;
        c25482BxK.A08 = c49332FjA00;
        c25482BxK.A0G = false;
        c25482BxK.A07 = enumC25882CIc;
        c25482BxK.A0D = interfaceC163967lM;
        c25482BxK.A0E = CKJ.A06;
        c25482BxK.A0C = cor;
        c25482BxK.A02 = C01882._name_removed__res_0x7f190019;
        c25482BxK.A01 = C01882._name_removed__res_0x7f190004;
        bzsA05.A2P(i);
        c25482BxK.A0F = new C22608AoS(36, c4h5, interfaceC30135E9v, enumC25882CIc);
        return AbstractC22354AkF.A0d(bzsA05.A2N(), c2q5A0X);
    }

    public static final void A01(C4H5 c4h5, InterfaceC30135E9v interfaceC30135E9v, COS cos, InterfaceC30059E6w interfaceC30059E6w) {
        MessengerExternalMediaResource messengerExternalMediaResource;
        if (!(interfaceC30059E6w instanceof MessengerExternalMediaResource) || (messengerExternalMediaResource = (MessengerExternalMediaResource) interfaceC30059E6w) == null) {
            return;
        }
        String str = messengerExternalMediaResource.A04;
        C24750yX.A0C(str);
        String str2 = messengerExternalMediaResource.A05;
        C24750yX.A0G(cos, 2);
        SuggestedGifClickEvent suggestedGifClickEvent = new SuggestedGifClickEvent();
        suggestedGifClickEvent.A01 = messengerExternalMediaResource;
        suggestedGifClickEvent.A00 = cos;
        suggestedGifClickEvent.A02 = str;
        suggestedGifClickEvent.A03 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c4h5.ARf(suggestedGifClickEvent);
        if (interfaceC30135E9v != null) {
            interfaceC30135E9v.AGj();
        }
    }
}
