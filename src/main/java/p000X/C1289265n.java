package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.params.MessageDeepLinkInfo;
import com.facebook.messaging.threadview.params.ThreadAndMaybeMessage;
import com.facebook.user.model.User;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.65n */
/* loaded from: classes4.dex */
public final class C1289265n {
    public final Context A00;
    public final C273418w A01;
    public final C5Vq A02;
    public final C122035or A03;

    public C1289265n(Context context) {
        C24750yX.A0G(context, 1);
        this.A00 = context;
        this.A03 = (C122035or) C272118f.A01(98402);
        this.A02 = (C5Vq) C272118f.A01(66042);
        this.A01 = C273518x.A00(3);
    }

    public static final Intent A00(ThreadKey threadKey, MessageDeepLinkInfo messageDeepLinkInfo, ThreadAndMaybeMessage threadAndMaybeMessage, EnumC28021Bz enumC28021Bz, C1289265n c1289265n, String str, boolean z) {
        Intent intentA05 = c1289265n.A03.A05(threadKey, enumC28021Bz);
        intentA05.putExtra(AbstractC76793hO.A00(15), false);
        intentA05.putExtra(AbstractC76793hO.A00(98), true);
        intentA05.putExtra("prefer_chat_if_possible", false);
        intentA05.putExtra("trigger", str);
        if (enumC28021Bz == null) {
            enumC28021Bz = EnumC28021Bz.A1r;
        }
        intentA05.putExtra(ECE.A00(692), z);
        intentA05.putExtra("extra_thread_view_source", enumC28021Bz);
        intentA05.putExtra(AnonymousClass000.A00(70), messageDeepLinkInfo);
        if (threadAndMaybeMessage != null) {
            intentA05.putExtra(AbstractC76793hO.A00(157), threadAndMaybeMessage);
        }
        return intentA05;
    }

    public static final void A01(Bundle bundle, C1289265n c1289265n, User user) {
        boolean zA0B = user.A0B();
        C122035or c122035or = c1289265n.A03;
        String str = user.A17;
        Uri uriA0H = zA0B ? AbstractC93734aB.A0H(StringFormatUtil.formatStrLocaleSafe("fb-messenger://user/%s/bot", str)) : c122035or.A0A(str);
        C24750yX.A0F(uriA0H);
        Intent intent = new Intent("com.facebook.orca.notify.SECURE_VIEW", uriA0H);
        intent.setFlags(268435456).putExtra("focus_compose", true).putExtra(AbstractC76793hO.A00(92), true).putExtra(AbstractC76793hO.A00(15), false);
        intent.putExtra("prefer_chat_if_possible", false);
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        AbstractC93754aD.A0c(c1289265n.A01).A0B(c1289265n.A00, intent);
    }

    public static final void A02(FbUserSession fbUserSession, C1289265n c1289265n, User user, String str) {
        if (user.A0B()) {
            String str2 = user.A17;
            c1289265n.A02.A03(fbUserSession, ThreadKey.A0K(AbstractC93734aB.A09(str2), Long.parseLong(str2)), null, EnumC28021Bz.A0Y, str, true, false);
            return;
        }
        C5Vq c5Vq = c1289265n.A02;
        String str3 = user.A17;
        C24750yX.A0C(str3);
        String strA00 = user.A0a.A00();
        Intent intentA00 = C5Vq.A00(c5Vq, "com.facebook.orca.chatheads.ACTION_OPEN_CHAT_HEAD");
        intentA00.putExtra("com.facebook.orca.chatheads.EXTRA_REASON", str);
        intentA00.putExtra(AnonymousClass000.A00(222), str3);
        if (strA00 != null) {
            intentA00.putExtra("com.facebook.orca.chatheads.EXTRA_DISPLAY_NAME", strA00);
        }
        C5Vq.A01(intentA00, fbUserSession, c5Vq);
    }

    public static final void A03(ThreadKey threadKey, MessageDeepLinkInfo messageDeepLinkInfo, EnumC28021Bz enumC28021Bz, C1289265n c1289265n, String str, boolean z) {
        Context context = c1289265n.A00;
        FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(context);
        if (AbstractC31971Xk.A00(context)) {
            C24750yX.A0G(fbUserSessionA0M, 0);
            c1289265n.A02.A03(fbUserSessionA0M, threadKey, messageDeepLinkInfo, enumC28021Bz, str, z, false);
        } else {
            C24750yX.A0G(fbUserSessionA0M, 0);
            c1289265n.A07(fbUserSessionA0M, threadKey, messageDeepLinkInfo, null, enumC28021Bz, str, z);
        }
    }

    @NeverInline
    public final void A04(FbUserSession fbUserSession, User user, String str) {
        C24750yX.A0I(fbUserSession, user);
        if (AbstractC31971Xk.A00(this.A00)) {
            A02(fbUserSession, this, user, str);
        } else {
            A01(null, this, user);
        }
    }

    public final void A05(ThreadKey threadKey, MessageDeepLinkInfo messageDeepLinkInfo, EnumC28021Bz enumC28021Bz, String str) {
        A03(threadKey, messageDeepLinkInfo, enumC28021Bz, this, str, C24750yX.A0U(threadKey, str));
    }

    public final void A06(ThreadKey threadKey, String str) {
        C24750yX.A0I(threadKey, str);
        A05(threadKey, null, null, str);
    }

    public final boolean A07(FbUserSession fbUserSession, ThreadKey threadKey, MessageDeepLinkInfo messageDeepLinkInfo, ThreadAndMaybeMessage threadAndMaybeMessage, EnumC28021Bz enumC28021Bz, String str, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        return AbstractC93754aD.A0c(this.A01).A0B(this.A00, A00(threadKey, messageDeepLinkInfo, threadAndMaybeMessage, enumC28021Bz, this, str, z));
    }
}
