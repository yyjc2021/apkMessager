package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.GroupThreadData;
import com.facebook.messaging.model.threads.JoinableInfo;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.util.Map;

/* renamed from: X.7Zq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC157347Zq {
    public static final Message A00(FbUserSession fbUserSession, Message message, ThreadSummary threadSummary) {
        String string;
        GroupThreadData groupThreadDataAqk;
        JoinableInfo joinableInfo;
        ThreadKey threadKey;
        C24750yX.A0G(fbUserSession, 0);
        if (C2TH.A07(threadSummary)) {
            C22369AkV.A06((threadSummary == null || (threadKey = threadSummary.A0i) == null) ? null : Long.valueOf(threadKey.A04), 233, 3, 3);
            if (message.A1d == null) {
                Uri uri = (threadSummary == null || (groupThreadDataAqk = threadSummary.Aqk()) == null || (joinableInfo = groupThreadDataAqk.A06) == null) ? null : joinableInfo.A00;
                C5QF c5qf = new C5QF(message);
                c5qf.A1d = threadSummary != null ? threadSummary.A1s : null;
                if (uri == null || (string = uri.toString()) == null) {
                    string = "";
                }
                c5qf.A1e = string;
                return AbstractC93734aB.A0g(c5qf);
            }
        }
        return message;
    }

    public static final Message A01(Message message) {
        ContentAppAttribution contentAppAttribution = message.A0A;
        if (contentAppAttribution == null && message.A0o == null) {
            return message;
        }
        C5QF c5qf = new C5QF(message);
        if (contentAppAttribution != null) {
            GBV gbv = new GBV();
            gbv.A00(contentAppAttribution);
            gbv.A0A = "";
            gbv.A03 = ImmutableMap.copyOf((Map) RegularImmutableMap.A03);
            c5qf.A0A = new ContentAppAttribution(gbv);
        }
        if (message.A0o != null) {
            c5qf.A0o = null;
        }
        return AbstractC93734aB.A0g(c5qf);
    }
}
