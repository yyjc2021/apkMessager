package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.profile.launcher.ProfileFragmentParams;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.profile.logging.ContextualProfileLoggingData;

/* renamed from: X.ACs, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21211ACs implements InterfaceC22274Aiu {
    public final C273418w A01 = C273518x.A00(68608);
    public final C273418w A00 = AbstractC93734aB.A0W();

    public static void A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m, ProfileFragmentParams profileFragmentParams, C21211ACs c21211ACs) {
        C273418w.A07(c21211ACs.A00).A06(new HFD(context, c0x0, fbUserSession, interfaceC875145m, profileFragmentParams, c21211ACs));
    }

    @Override // p000X.InterfaceC22274Aiu
    public void BdO(Context context, FbUserSession fbUserSession, ThreadKey threadKey, User user, ContextualProfileLoggingData contextualProfileLoggingData) {
        C0X0 c0x0BH4;
        C24750yX.A0G(context, 1);
        ProfileFragmentParams profileFragmentParamsA00 = AbstractC202839jl.A00(null, threadKey, user, null, contextualProfileLoggingData);
        InterfaceC879547v interfaceC879547v = (InterfaceC879547v) AnonymousClass039.A00(context, InterfaceC879547v.class);
        if (interfaceC879547v == null || (c0x0BH4 = interfaceC879547v.BH4()) == null) {
            return;
        }
        A00(context, c0x0BH4, fbUserSession, null, profileFragmentParamsA00, this);
    }
}
