package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.Fon, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33394Fon {
    /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A00(FbUserSession fbUserSession, ThreadSummary threadSummary, EnumC35341fo enumC35341fo, Capabilities capabilities) {
        boolean z;
        ThreadKey threadKey;
        C24750yX.A0G(threadSummary, 0);
        C18Q.A0W(capabilities, enumC35341fo, fbUserSession);
        ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
        if (!ECJ.A1J()) {
            if (threadSummary.A0c == EnumC28011By.A0E) {
                ThreadKey threadKey2 = threadSummary.A0g;
                C24750yX.A0D(ThreadKey.A09);
                if (C24750yX.areEqual(threadKey2, ThreadKey.A09(-14L))) {
                    if (enumC35341fo != EnumC35341fo.A0A) {
                        if (threadKeyA0b.A1K() && enumC35341fo == EnumC35341fo.A0A) {
                            if (EnumC28011By.A0V.A02() != null && threadKeyA0b.A04 == r0.intValue()) {
                                return false;
                            }
                            if (EnumC28011By.A0O.A02() != null && threadKeyA0b.A04 == r0.intValue()) {
                                return false;
                            }
                        }
                        if (ECJ.A1U(threadSummary) || ((threadKey = threadSummary.A0g) != null && threadKey.A04 == -18)) {
                            z = false;
                            C4A5 c4a5A03 = C1CO.A03();
                            if (threadKeyA0b.A17()) {
                                if (z) {
                                    HeterogeneousMap heterogeneousMapB06 = threadSummary.B06();
                                    C24750yX.A0C(heterogeneousMapB06);
                                    if (!AbstractC68783Db.A00(heterogeneousMapB06)) {
                                        if (!C18N.A1X(c4a5A03, 72341147779209816L)) {
                                            return true;
                                        }
                                    }
                                }
                            } else if (C2TH.A04(threadSummary)) {
                            }
                        } else {
                            if (!capabilities.A00(74)) {
                                if (!((C54182bI) C272118f.A01(67425)).A00(threadKeyA0b) || !threadKeyA0b.A1T()) {
                                }
                                C4A5 c4a5A032 = C1CO.A03();
                                if (threadKeyA0b.A17()) {
                                }
                            }
                            z = true;
                            C4A5 c4a5A0322 = C1CO.A03();
                            if (threadKeyA0b.A17()) {
                            }
                        }
                    }
                } else if (threadKeyA0b.A17()) {
                }
            }
        }
        return false;
    }
}
