package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.composer.params.ComposerInitParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.threadview.params.ThreadViewMessagesInitParams;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.user.model.User;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.GDz */
/* loaded from: classes7.dex */
public final class C34234GDz {
    public Context A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C5Vq A07;
    public C122035or A08;

    public static final Intent A00(Uri uri, ThreadViewParams threadViewParams) {
        C24750yX.A0G(uri, 0);
        Intent intent = new Intent("com.facebook.orca.notify.SECURE_VIEW", uri);
        intent.setFlags(268435456).putExtra("focus_compose", true).putExtra("show_composer", true).putExtra("modify_backstack_override", false).putExtra("prefer_chat_if_possible", false);
        if (threadViewParams != null) {
            ThreadViewMessagesInitParams threadViewMessagesInitParams = threadViewParams.A0C;
            if (threadViewMessagesInitParams != null) {
                String str = threadViewMessagesInitParams.A0J;
                if (str != null) {
                    intent.putExtra("partner_token", str);
                }
                ComposerInitParams composerInitParams = threadViewMessagesInitParams.A06;
                if (composerInitParams != null) {
                    intent.putExtra("composer_initial_text", composerInitParams.A03);
                }
            }
            if (threadViewParams.A0h) {
                intent.putExtra("open_page_pre_call_bottom_sheet", true);
                intent.putExtra("page_pre_call_ad_id", threadViewParams.A0R);
            }
        }
        return intent;
    }

    public final void A01(Intent intent, Bundle bundle) {
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        AbstractC93754aD.A0c(this.A04).A0B(this.A00, intent);
    }

    public final void A02(Bundle bundle, FbUserSession fbUserSession, ThreadKey threadKey, User user, String str) {
        C24750yX.A0G(user, 0);
        C24750yX.A0G(fbUserSession, 4);
        SettableFuture settableFutureA04 = ((C112695Px) C273418w.A0D(this.A05)).A04(fbUserSession, user, true);
        C273418w.A0J(this.A03, new H8V(bundle, threadKey, this, fbUserSession, str, 0), settableFutureA04);
    }

    public final void A03(Bundle bundle, FbUserSession fbUserSession, ThreadSummary threadSummary, User user) {
        AbstractC93754aD.A1L(user, fbUserSession);
        C273418w c273418wA01 = C273318u.A01(this.A00, 100091);
        SettableFuture settableFutureA04 = ((C112695Px) C273418w.A0D(this.A05)).A04(fbUserSession, user, true);
        C273418w.A0J(this.A03, new C30430EMt(2, bundle, threadSummary, c273418wA01, fbUserSession, this), settableFutureA04);
    }

    public final void A04(Bundle bundle, FbUserSession fbUserSession, ThreadViewParams threadViewParams, User user) {
        C24750yX.A0G(fbUserSession, 3);
        C03G c03g = new C03G();
        Uri uriA0A = this.A08.A0A(user.A17);
        C24750yX.A0C(uriA0A);
        c03g.element = uriA0A;
        SettableFuture settableFutureA04 = ((C112695Px) C273418w.A0D(this.A05)).A04(fbUserSession, user, false);
        C273418w.A0J(this.A02, new C30430EMt(3, fbUserSession, threadViewParams, bundle, c03g, this), settableFutureA04);
    }
}
