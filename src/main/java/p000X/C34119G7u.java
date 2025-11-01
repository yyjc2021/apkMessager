package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.G7u */
/* loaded from: classes7.dex */
public final class C34119G7u {
    public final C273418w A00 = C273318u.A00(100018);

    public final void A00(Context context, FbUserSession fbUserSession, EnumC28011By enumC28011By, MigColorScheme migColorScheme, String str, String str2, String str3, String str4) {
        boolean zA0V = C24750yX.A0V(fbUserSession, context);
        C24750yX.A0G(str3, 6);
        C23061AwO c23061AwOA00 = C23061AwO.A00(context, migColorScheme);
        c23061AwOA00.A0M(2132031640);
        c23061AwOA00.A05(2132031639);
        c23061AwOA00.A0K(zA0V);
        c23061AwOA00.A0D(new DialogInterfaceOnClickListenerC34457GTm(context, fbUserSession, this, enumC28011By, str, str3, str4, str2), 2132031638);
        c23061AwOA00.A07(new GTO(5));
        c23061AwOA00.A03();
    }
}
