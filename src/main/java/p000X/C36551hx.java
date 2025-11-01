package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.presence.unifiedpresence.UnifiedPresenceViewLoggerItem;
import com.facebook.presence.api.model.Note;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.1hx */
/* loaded from: classes2.dex */
public final class C36551hx {
    public final C36561hy A00 = (C36561hy) AbstractC272018e.A05(65609);
    public final C46M A01 = (C46M) C272118f.A01(65608);

    /* JADX WARN: Multi-variable type inference failed */
    public static Long A00(FbUserSession fbUserSession, ThreadSummary threadSummary, C36551hx c36551hx) {
        C46M c46m;
        UserKey userKeyA00;
        ThreadKey threadKey = threadSummary.A0i;
        if (threadKey.A1L()) {
            C51272Or c51272Or = (C51272Or) C1C7.A04(fbUserSession, 16784);
            ImmutableList immutableListA00 = c51272Or.A00(((C2NJ) c51272Or.A01.get()).A09(threadSummary));
            if (immutableListA00.isEmpty()) {
                return null;
            }
            c46m = c36551hx.A01;
            userKeyA00 = (UserKey) immutableListA00.get(0);
        } else {
            if (!ThreadKey.A0q(threadKey)) {
                return null;
            }
            c46m = c36551hx.A01;
            userKeyA00 = UserKey.A00(Long.valueOf(threadKey.A02));
        }
        return c46m.AvK(userKeyA00);
    }

    public static Long A01(Long l) {
        if (l == null) {
            return null;
        }
        return Long.valueOf((((InterfaceC17960lN) C272118f.A01(131160)).now() - l.longValue()) / 1000);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UnifiedPresenceViewLoggerItem A02(FbUserSession fbUserSession, ThreadSummary threadSummary) {
        Long lA00 = A00(fbUserSession, threadSummary, this);
        Long lA01 = A01(lA00 != null ? lA00 : null);
        C51222Ok c51222Ok = (C51222Ok) C1C7.A04(fbUserSession, 16783);
        ImmutableMap immutableMapBuild = RegularImmutableMap.A03;
        C24750yX.A0C(immutableMapBuild);
        boolean zA02 = c51222Ok.A02(threadSummary);
        ImmutableList immutableListA00 = ((C51222Ok) C1C7.A04(fbUserSession, 16783)).A00(threadSummary);
        if (!immutableListA00.isEmpty()) {
            C36561hy c36561hy = this.A00;
            UserKey userKey = ((User) immutableListA00.get(0)).A0n;
            C24750yX.A0G(userKey, 1);
            C2L6 c2l6A00 = C36561hy.A00(c36561hy, userKey);
            ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
            try {
                Iterator itA0Q = c2l6A00.A0Q();
                while (itA0Q.hasNext()) {
                    Object next = itA0Q.next();
                    C24750yX.A0K(next, "null cannot be cast to non-null type java.util.Map.Entry<kotlin.String, com.fasterxml.jackson.databind.JsonNode>");
                    Map.Entry entry = (Map.Entry) next;
                    builder.put(entry.getKey(), Integer.valueOf(((AbstractC38141kx) entry.getValue()).A07()));
                }
            } catch (Exception e) {
                C18960nH.A0H("UserPresenceLoggingMapCreator", "Could not deserialize JSON", e);
            }
            immutableMapBuild = builder.build();
            C24750yX.A0C(immutableMapBuild);
        }
        return new UnifiedPresenceViewLoggerItem(null, immutableMapBuild, lA01, lA00, null, zA02);
    }

    public UnifiedPresenceViewLoggerItem A03(Note note, User user) {
        C46M c46m = this.A01;
        UserKey userKey = user.A0n;
        Long lAvK = c46m.AvK(userKey);
        Long lA01 = A01(lAvK != null ? lAvK : null);
        ImmutableMap immutableMap = RegularImmutableMap.A03;
        C24750yX.A0C(immutableMap);
        boolean zBcN = c46m.BcN(userKey);
        C36561hy c36561hy = this.A00;
        C24750yX.A0G(userKey, 1);
        String string = C36561hy.A00(c36561hy, userKey).toString();
        C24750yX.A0C(string);
        return new UnifiedPresenceViewLoggerItem(note, immutableMap, lA01, lAvK, string, zBcN);
    }
}
