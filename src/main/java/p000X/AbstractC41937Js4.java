package p000X;

import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.meta.metaai.imagine.creation.model.ImagineCanvasParams;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import com.meta.metaai.imagine.model.ImagineEditParams;
import redex.C$StoreFenceHelper;

/* renamed from: X.Js4 */
/* loaded from: classes8.dex */
public abstract class AbstractC41937Js4 {
    public static final C41789Jna A00(ImagineCanvasParams imagineCanvasParams, C41803Jns c41803Jns) {
        C24750yX.A0G(c41803Jns, 2);
        C41789Jna c41789Jna = new C41789Jna();
        c41789Jna.A01 = imagineCanvasParams;
        c41789Jna.A02 = c41803Jns;
        InterfaceC12540aG interfaceC12540aG = JJP.A00;
        C24750yX.A0C(interfaceC12540aG);
        c41789Jna.A00 = interfaceC12540aG;
        c41789Jna.A04 = new C06E(C24750yX.A07(C18O.A0e()));
        c41789Jna.A03 = C05A.A07(AbstractC93754aD.A1b("intents_version", "2"));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c41789Jna;
    }

    public static final C41805Jnw A01(ImagineCreateParams imagineCreateParams, C41803Jns c41803Jns) {
        C24750yX.A0G(c41803Jns, 2);
        C41805Jnw c41805Jnw = new C41805Jnw();
        c41805Jnw.A01 = imagineCreateParams;
        c41805Jnw.A02 = c41803Jns;
        InterfaceC12540aG interfaceC12540aG = JJP.A00;
        C24750yX.A0C(interfaceC12540aG);
        c41805Jnw.A00 = interfaceC12540aG;
        c41805Jnw.A04 = new C06E(C24750yX.A07(C18O.A0e()));
        c41805Jnw.A03 = C05A.A07(AbstractC93754aD.A1b("intents_version", ConstantsKt.CAMERA_ID_BACK));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c41805Jnw;
    }

    public static final JT5 A02(EnumC40059IzZ enumC40059IzZ, AnonymousClass473 anonymousClass473, ImagineEditParams imagineEditParams) {
        AbstractC93764aE.A13(anonymousClass473, imagineEditParams, enumC40059IzZ);
        JT5 jt5 = new JT5();
        jt5.A02 = imagineEditParams;
        jt5.A01 = enumC40059IzZ;
        InterfaceC12540aG interfaceC12540aG = JJP.A00;
        C24750yX.A0C(interfaceC12540aG);
        jt5.A00 = interfaceC12540aG;
        jt5.A03 = C05A.A07(AbstractC93754aD.A1b("intents_version", ConstantsKt.CAMERA_ID_BACK));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return jt5;
    }

    public static final C41786JnX A03(AnonymousClass473 anonymousClass473) {
        C24750yX.A0G(anonymousClass473, 0);
        C41786JnX c41786JnX = new C41786JnX();
        InterfaceC12540aG interfaceC12540aG = JJP.A00;
        C24750yX.A0C(interfaceC12540aG);
        c41786JnX.A00 = interfaceC12540aG;
        c41786JnX.A01 = C18P.A0i();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c41786JnX;
    }
}
