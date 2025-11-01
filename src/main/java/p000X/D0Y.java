package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;

/* loaded from: classes6.dex */
public final class D0Y {
    public static final void A00(Context context, C2w4 c2w4, FbUserSession fbUserSession, InterfaceC30068E7f interfaceC30068E7f, N15 n15, User user, String str, int i) {
        AbstractC272018e.A05(68401);
        MigColorScheme migColorSchemeA0Y = AbstractC93754aD.A0Y(context);
        C273418w c273418wA00 = C27791Ba.A00(context, 83309);
        Resources resourcesA0E = AbstractC93754aD.A0E();
        AbstractC272018e.A05(68418);
        C24750yX.A0I(context, migColorSchemeA0Y);
        C23061AwO c23061AwO = new C23061AwO(context, migColorSchemeA0Y);
        AbstractC22355AkG.A14(resourcesA0E, c23061AwO, 2132023510);
        c23061AwO.A0J(AbstractC93744aC.A0l(resourcesA0E, user.A0a.A03(), C35791gc.A04(fbUserSession) ? 2132023523 : 2132023509));
        c23061AwO.A0G(new DialogInterfaceOnClickListenerC27867DBh(c2w4, fbUserSession, c273418wA00, interfaceC30068E7f, n15, user, str, i), resourcesA0E.getString(2132023508));
        c23061AwO.A0E(new DialogInterfaceOnClickListenerC27865DBf(c2w4, fbUserSession, c273418wA00, interfaceC30068E7f, user, str, i), resourcesA0E.getString(2132023507));
        c23061AwO.A06(new DBQ(c2w4, fbUserSession, c273418wA00, interfaceC30068E7f, user, str, i));
        c23061AwO.A03();
    }
}
