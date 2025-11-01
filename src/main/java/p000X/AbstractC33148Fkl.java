package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.media.resharehub.model.ReshareHubTabModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Fkl */
/* loaded from: classes7.dex */
public abstract class AbstractC33148Fkl {
    /* JADX WARN: Multi-variable type inference failed */
    public static final C1GB A00(FbUserSession fbUserSession, ReshareHubTabModel reshareHubTabModel, MigColorScheme migColorScheme, C46135Lrp c46135Lrp, ENZ enz, int i) {
        C36791HdL c36791HdL;
        C31652EqF c31652EqFA0w;
        int i2 = ((C112265Nr) enz).A02;
        if (Integer.valueOf(i2) == null || i2 != 2 || (c36791HdL = enz.A03) == null || c36791HdL.A03 <= 0) {
            C24750yX.A0G(fbUserSession, 1);
            C24083Ba4 c24083Ba4 = new C24083Ba4();
            c24083Ba4.A00 = fbUserSession;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c24083Ba4;
        }
        C31653EqG c31653EqG = (C31653EqG) ((C112265Nr) enz).A04;
        if (c31653EqG != null && (c31652EqFA0w = c31653EqG.A0w()) != null && !c31652EqFA0w.A0w().isEmpty()) {
            C31652EqF c31652EqFA0w2 = c31653EqG.A0w();
            ImmutableList immutableListA0w = c31652EqFA0w2 != null ? c31652EqFA0w2.A0w() : null;
            if (immutableListA0w == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (!AbstractC165607oQ.A0x((C31085Ego) immutableListA0w.get(0), C31084Egn.class, 1097546742, -861086544).isEmpty()) {
                C31652EqF c31652EqFA0w3 = c31653EqG.A0w();
                if (c31652EqFA0w3 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                AbstractC165607oQ.A0x((C31085Ego) c31652EqFA0w3.A0w().get(0), C31084Egn.class, 1097546742, -861086544).size();
                C59F c59f = new C59F();
                c59f.A02 = 1;
                c59f.A01 = i;
                c59f.A08 = new C2SX().A00();
                C59H c59hACS = c59f.ACS();
                AbstractC272018e.A05(147834);
                ThreadKey threadKey = reshareHubTabModel.A04;
                String.valueOf(threadKey != null ? AbstractC165617oR.A0j(threadKey) : null);
                C24750yX.A0C(reshareHubTabModel.A08);
                C24750yX.A0C(reshareHubTabModel.A03);
                C2Sd c2SdA05 = C2SV.A05(c46135Lrp);
                c2SdA05.A2Y(c59hACS);
                AbstractC22352AkD.A1I(c46135Lrp);
                C32118EzI c32118EzI = new C32118EzI();
                c32118EzI.A00 = fbUserSession;
                c32118EzI.A03 = enz;
                c32118EzI.A02 = migColorScheme;
                c32118EzI.A01 = reshareHubTabModel;
                c2SdA05.A2W(c32118EzI);
                c2SdA05.A0J();
                c2SdA05.A0q(100.0f);
                C2SV c2sv = c2SdA05.A01;
                c2sv.A0W = false;
                c2sv.A00 = ((AbstractC88894Cm) c2SdA05).A02.A05(C01882._name_removed__res_0x7f190039);
                c2SdA05.A0G();
                c2SdA05.A2a(true);
                C2SV c2svA2N = c2SdA05.A2N();
                C24750yX.A0F(c2svA2N);
                return c2svA2N;
            }
        }
        AbstractC272018e.A05(147834);
        ThreadKey threadKey2 = reshareHubTabModel.A04;
        String.valueOf(threadKey2 != null ? AbstractC165617oR.A0j(threadKey2) : null);
        C24750yX.A0C(reshareHubTabModel.A08);
        C24750yX.A0C(reshareHubTabModel.A03);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c46135Lrp, null);
        anonymousClass273A01.A0q(100.0f);
        anonymousClass273A01.A0b(100.0f);
        anonymousClass273A01.A10(54.0f);
        C24750yX.A0G(fbUserSession, 1);
        C31891EvI c31891EvI = new C31891EvI();
        c31891EvI.A00 = fbUserSession;
        c31891EvI.A01 = reshareHubTabModel;
        c31891EvI.A02 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        anonymousClass273A01.A2P(c31891EvI);
        return anonymousClass273A01.A00;
    }
}
