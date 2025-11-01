package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.meta.mfa.platform.MfaPlatformCredentialManager;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.MEh, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46535MEh extends MfaPlatformCredentialManager {
    public final NM7 A00;
    public final Function0 A01;

    public /* synthetic */ C46535MEh(Context context, FbUserSession fbUserSession, String str) {
        NGP ngp = new NGP();
        ngp.A03 = false;
        ngp.A00 = false;
        ngp.A02 = false;
        ngp.A01 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C18P.A1J(fbUserSession, str);
        super(context, null, fbUserSession, ngp, str);
        C46537MEj c46537MEj = new C46537MEj();
        c46537MEj.A00 = fbUserSession;
        String str2 = ((FbUserSessionImpl) fbUserSession).A02;
        c46537MEj.A02 = AbstractC10760Rg.A0Z("bloks_webview_mfa_attested_credential_", str2);
        c46537MEj.A01 = AbstractC10760Rg.A0Z("bloks_webview_mfa_attested_credential_flag_", str2);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c46537MEj;
        OI3 oi3 = new OI3();
        oi3.A00 = fbUserSession;
        oi3.A01 = new Nn7(context, oi3, 1);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = oi3;
    }
}
