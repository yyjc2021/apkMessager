package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import java.util.Map;

/* renamed from: X.3LJ */
/* loaded from: classes2.dex */
public final class C3LJ {
    public final Context A00 = FbInjector.A00();
    public final UserKey A02 = (UserKey) AbstractC272018e.A05(66272);
    public final C51152Oc A01 = (C51152Oc) C272118f.A01(67978);

    private String A00(FbUserSession fbUserSession, ThreadParticipant threadParticipant, ThreadSummary threadSummary, Map map) {
        int i;
        String strA02;
        Resources resources;
        int i2;
        Resources resources2;
        int i3;
        String str = threadParticipant.A0C;
        if (!AbstractC29281Ij.A09(str)) {
            return str;
        }
        UserKey userKey = threadParticipant.A08;
        if (userKey == null || (i = threadParticipant.A00) == -1) {
            return null;
        }
        if (threadParticipant.A00() == C2MG.A02) {
            resources2 = this.A00.getResources();
            i3 = 2132023380;
        } else {
            UserKey userKey2 = threadParticipant.A05.A0G;
            C24750yX.A0B(userKey2);
            if (userKey2.equals(userKey)) {
                if (i == 0) {
                    boolean zA00 = C51152Oc.A00(threadSummary);
                    resources2 = this.A00.getResources();
                    i3 = 2132023298;
                    if (zA00) {
                        i3 = 2132019965;
                    }
                } else {
                    if (i != 1) {
                        return null;
                    }
                    resources2 = this.A00.getResources();
                    i3 = 2132025481;
                }
            } else {
                if (!this.A02.equals(userKey)) {
                    User user = (User) map.get(userKey);
                    C36611i3 c36611i3 = (C36611i3) C1C7.A04(fbUserSession, 16671);
                    if (user == null) {
                        strA02 = null;
                    } else if (threadSummary == null || (strA02 = ((C2NJ) c36611i3.A04.get()).A0E(threadSummary, user.A0n.f3830id)) == null) {
                        strA02 = ((C2NL) c36611i3.A06.get()).A02(user, true);
                    }
                    if (AbstractC29281Ij.A09(strA02)) {
                        return null;
                    }
                    if (i == 0) {
                        if (threadSummary.A0i.A15() || !threadParticipant.A0H) {
                            resources = this.A00.getResources();
                            i2 = 2132023397;
                        } else {
                            resources = this.A00.getResources();
                            i2 = 2132023400;
                        }
                    } else {
                        if (i != 1) {
                            return null;
                        }
                        resources = this.A00.getResources();
                        i2 = 2132025482;
                    }
                    return resources.getString(i2, strA02);
                }
                if (i == 0) {
                    if (threadSummary.A0i.A15() || !threadParticipant.A0H) {
                        resources2 = this.A00.getResources();
                        i3 = 2132023398;
                    } else {
                        resources2 = this.A00.getResources();
                        i3 = 2132023401;
                    }
                } else {
                    if (i != 1) {
                        return null;
                    }
                    resources2 = this.A00.getResources();
                    i3 = 2132025483;
                }
            }
        }
        return resources2.getString(i3);
    }

    public C28565Dct A01(FbUserSession fbUserSession, C2MG c2mg, ThreadParticipant threadParticipant, ThreadSummary threadSummary, Map map) {
        User user = (User) map.get(C2NN.A00(threadParticipant));
        if (user == null) {
            return null;
        }
        long j = threadParticipant.A05.A04;
        C28908Dij c28908Dij = C28565Dct.A0B;
        if (j != 0) {
            return new C28565Dct(threadSummary.A0i, c2mg, user, null, A00(fbUserSession, threadParticipant, threadSummary, map), null, null, j, false, false, false);
        }
        return new C28565Dct(threadSummary.A0i, c2mg, user, null, A00(fbUserSession, threadParticipant, threadSummary, map), null, null, 0L, false, false, false);
    }
}
