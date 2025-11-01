package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.9jT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC202719jT {
    public static final void A00(Context context, Uri uri, FbUserSession fbUserSession, ThreadKey threadKey, C113955Wf c113955Wf, String str, String str2) {
        C34421GQn c34421GQn;
        Integer num;
        String str3;
        C271818c c271818cA00 = C271818c.A00(69414);
        String str4 = ((AbstractC187088rA) c113955Wf).A08;
        if (uri == null) {
            C18960nH.A0G(str2, "CTA actionUri is null");
            c34421GQn = (C34421GQn) c271818cA00.get();
            num = null;
            str3 = "empty_url";
        } else {
            if (C0l9.A00.A05(context, threadKey, C24750yX.A03(uri), "ExternalLinkCtaLauncher") && AbstractC165637oT.A1Z((C34421GQn) c271818cA00.get(), str4)) {
                AbstractC165607oQ.A1D(context, 2132034929, 1);
                return;
            }
            if (!AbstractC14510di.A00(uri.getScheme())) {
                C187228rQ c187228rQA0c = AbstractC165627oS.A0c();
                ((C34421GQn) c271818cA00.get()).A04(str4, "skip_internal_launcher");
                c187228rQA0c.A03(context, uri, fbUserSession, threadKey, C6BL.A00(threadKey), c113955Wf, str);
                return;
            } else {
                c34421GQn = (C34421GQn) c271818cA00.get();
                num = null;
                str3 = "sensitive_url";
            }
        }
        c34421GQn.A03(num, str4, str3, false);
    }
}
