package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.wellbeing.safetyecosystem.communitymessaging.plugins.adminassist.spammitigation.SpamMustacheTextImplementation;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public abstract class Cf4 {
    public static SpamMustacheTextImplementation A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, C181488gO c181488gO, Capabilities capabilities) {
        AbstractC22363AkO.A1V(capabilities, interfaceC187048r6, context, c0x0, fbUserSession);
        SpamMustacheTextImplementation spamMustacheTextImplementation = new SpamMustacheTextImplementation();
        spamMustacheTextImplementation.A08 = c181488gO;
        spamMustacheTextImplementation.A09 = capabilities;
        spamMustacheTextImplementation.A07 = interfaceC187048r6;
        spamMustacheTextImplementation.A00 = context;
        spamMustacheTextImplementation.A01 = c0x0;
        spamMustacheTextImplementation.A02 = fbUserSession;
        spamMustacheTextImplementation.A05 = C273318u.A01(context, 114934);
        spamMustacheTextImplementation.A03 = C273318u.A00(100022);
        spamMustacheTextImplementation.A04 = C273318u.A00(68289);
        spamMustacheTextImplementation.A06 = AbstractC22354AkF.A0B();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return spamMustacheTextImplementation;
    }
}
