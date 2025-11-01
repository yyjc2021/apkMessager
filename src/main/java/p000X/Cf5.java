package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.wellbeing.safetyecosystem.communitymessaging.plugins.postsendfriction.mustachetext.PostSendFrictionMustacheTextImplementation;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public abstract class Cf5 {
    @NeverInline
    public static PostSendFrictionMustacheTextImplementation A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, C181488gO c181488gO) {
        AbstractC22363AkO.A1U(c181488gO, interfaceC187048r6, context, c0x0);
        C24750yX.A0G(fbUserSession, 5);
        PostSendFrictionMustacheTextImplementation postSendFrictionMustacheTextImplementation = new PostSendFrictionMustacheTextImplementation();
        postSendFrictionMustacheTextImplementation.A04 = c181488gO;
        postSendFrictionMustacheTextImplementation.A03 = interfaceC187048r6;
        postSendFrictionMustacheTextImplementation.A00 = context;
        postSendFrictionMustacheTextImplementation.A01 = c0x0;
        postSendFrictionMustacheTextImplementation.A02 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return postSendFrictionMustacheTextImplementation;
    }
}
