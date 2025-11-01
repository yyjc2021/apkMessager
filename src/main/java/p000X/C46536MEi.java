package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.meta.mfa.platform.MfaPlatformCredentialManager;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.MEi, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46536MEi extends MfaPlatformCredentialManager {
    public final NM7 A00;
    public final Function0 A01;
    public final Context A02;
    public final FbUserSession A03;
    public final NKm A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C46536MEi(Context context, FbUserSession fbUserSession, NKm nKm, NGP ngp, String str) {
        super(context, nKm, fbUserSession, ngp, str);
        C18P.A1J(fbUserSession, str);
        this.A03 = fbUserSession;
        this.A02 = context;
        this.A04 = nKm;
        C46538MEk c46538MEk = new C46538MEk();
        c46538MEk.A00 = fbUserSession;
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
        c46538MEk.A05 = fbUserSessionImpl.A00;
        c46538MEk.A04 = fbUserSessionImpl.A01;
        c46538MEk.A01 = ((C32451Zy) C273418w.A0D(((C32391Zs) C271918d.A00(65674).get()).A00)).A01(C32471a2.A02, 1441932234);
        String str2 = c46538MEk.A05;
        c46538MEk.A03 = AbstractC10760Rg.A0Z("mfa_attested_credential_", str2);
        c46538MEk.A02 = AbstractC10760Rg.A0Z("mfa_attested_credential_flag_", str2);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c46538MEk;
        OI2 oi2 = new OI2();
        oi2.A00 = fbUserSession;
        oi2.A01 = new Nn7(context, oi2, 0);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = oi2;
    }
}
