package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public final class HKH extends C0RQ implements Function1 {
    public final /* synthetic */ C45651zZ $appSwitchMsgrToFbQPLLogger;
    public final /* synthetic */ C273418w $autoLoginGating$delegate;
    public final /* synthetic */ FLL $clickSource;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ C34421GQn $ctaHandlingQPLLogger;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ GHW $logger;
    public final /* synthetic */ String $messageId;
    public final /* synthetic */ String $messengerLoggedInUserId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HKH(Context context, FbUserSession fbUserSession, FLL fll, GHW ghw, C273418w c273418w, C45651zZ c45651zZ, C34421GQn c34421GQn, String str, String str2) {
        super(1);
        this.$context = context;
        this.$ctaHandlingQPLLogger = c34421GQn;
        this.$messageId = str;
        this.$logger = ghw;
        this.$clickSource = fll;
        this.$messengerLoggedInUserId = str2;
        this.$fbUserSession = fbUserSession;
        this.$appSwitchMsgrToFbQPLLogger = c45651zZ;
        this.$autoLoginGating$delegate = c273418w;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        String str = (String) obj;
        if (str == null || str.length() <= 0) {
            return AbstractC76803hP.A0E(false);
        }
        C2AC c2acA00 = AbstractC47460MiU.A00(this.$context, "messenger_android_access_library_xav_auto_login_eligibility_check", "account_manager", C18N.A13(EnumC1081956b.A03), C18N.A13(EnumC1082056c.A05));
        C34421GQn c34421GQn = this.$ctaHandlingQPLLogger;
        String str2 = this.$messageId;
        return C2AA.A01(ECW.A01(new HKJ(c34421GQn, this.$logger, this.$clickSource, this.$fbUserSession, this.$appSwitchMsgrToFbQPLLogger, this.$autoLoginGating$delegate, str2, str, this.$messengerLoggedInUserId, 0), 4), c2acA00);
    }
}
