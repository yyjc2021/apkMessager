package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Cfe, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26556Cfe {
    public static final void A00(Context context, Fragment fragment, FbUserSession fbUserSession, MigColorScheme migColorScheme, Function0 function0, long j) {
        C24750yX.A0G(fbUserSession, 0);
        C18Q.A0W(context, migColorScheme, fragment);
        C273418w c273418wA00 = C273318u.A00(82684);
        Integer num = C0RG.A0C;
        C0K4 c0k4A00 = C29685Dwe.A00(num, fbUserSession, 20);
        C0K4 c0k4A002 = AnonymousClass016.A00(num, C29535DuE.A00);
        C0K4 c0k4A003 = C29685Dwe.A00(num, context, 21);
        c0k4A002.getValue();
        C23061AwO c23061AwO = new C23061AwO(context, migColorScheme);
        c23061AwO.A0M(2132029234);
        c23061AwO.A05(2132029233);
        c23061AwO.A0B(DDA.A00, 2132029293);
        c23061AwO.A0D(new DialogInterfaceOnClickListenerC27868DBi(context, fragment, fbUserSession, c273418wA00, c0k4A003, c0k4A00, function0, j), 2132029232);
        AbstractC22355AkG.A17(c23061AwO);
    }
}
