package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.wellbeing.safetyecosystem.broadcastchannels.plugins.informtreatment.informtreatmentmustachetext.InformTreatmentMustacheTextImplementation;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.9kk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC203419kk {
    @NeverInline
    public static InformTreatmentMustacheTextImplementation A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, C181488gO c181488gO) {
        AbstractC93764aE.A0k(2, interfaceC187048r6, context, c0x0);
        C24750yX.A0G(fbUserSession, 5);
        InformTreatmentMustacheTextImplementation informTreatmentMustacheTextImplementation = new InformTreatmentMustacheTextImplementation();
        informTreatmentMustacheTextImplementation.A04 = c181488gO;
        informTreatmentMustacheTextImplementation.A03 = interfaceC187048r6;
        informTreatmentMustacheTextImplementation.A00 = context;
        informTreatmentMustacheTextImplementation.A01 = c0x0;
        informTreatmentMustacheTextImplementation.A02 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return informTreatmentMustacheTextImplementation;
    }
}
