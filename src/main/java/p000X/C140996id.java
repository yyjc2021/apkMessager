package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.lockchat.AuthLockChatActivity;
import com.facebook.messaging.lockchat.auth.AuthLockChatState;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.6id */
/* loaded from: classes4.dex */
public final class C140996id {
    public final PrivacyContext A00;

    public C140996id() {
        PrivacyContext privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "AdvancedCrypto", "2418252568335023");
        C24750yX.A0C(privacyContextNewPrivacyContextNative);
        this.A00 = privacyContextNewPrivacyContextNative;
    }

    @NeverInline
    public static final void A00(Context context, Function0 function0, Function0 function02) {
        C18Q.A0W(context, function0, function02);
        FbFragmentActivity fbFragmentActivity = (FbFragmentActivity) AnonymousClass039.A00(context, FbFragmentActivity.class);
        if (fbFragmentActivity != null) {
            fbFragmentActivity.A5G(new LWH(fbFragmentActivity, function0, function02));
            C18O.A0M().A0A(fbFragmentActivity, C18N.A0E(context, AuthLockChatActivity.class), 212);
        }
    }

    public static final void A01(FbUserSession fbUserSession, C140996id c140996id, ThreadKey threadKey, Function1 function1) {
        C4GJ c4gj = (C4GJ) C1C7.A05(fbUserSession, 16585);
        C273418w c273418wA00 = C273518x.A00(16398);
        C46267LvJ c46267LvJ = new C46267LvJ(c4gj);
        int i = threadKey.A15() ? 4096 : 0;
        c46267LvJ.A00(new C22414AlE(function1, c273418wA00, 5), c140996id.A00, i, threadKey.A0x());
    }

    public static final boolean A02(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322070270855716L)) {
            return !((AuthLockChatState) C272118f.A01(99854)).A00.get();
        }
        return false;
    }

    public final void A03(Context context, FbUserSession fbUserSession, ThreadKey threadKey, Function0 function0, Function0 function02) {
        AbstractC93764aE.A13(context, fbUserSession, threadKey);
        A01(fbUserSession, this, threadKey, new C22419AlJ(18, this, fbUserSession, context, function02, function0));
    }
}
