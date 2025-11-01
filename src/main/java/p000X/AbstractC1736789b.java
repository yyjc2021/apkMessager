package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.feature.threadpreview.params.ThreadPreviewParams;

/* renamed from: X.89b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC1736789b {
    public static final C141006ie A00(FbUserSession fbUserSession, C35331fn c35331fn, ThreadSummary threadSummary, C118315hS c118315hS, NavigationTrigger navigationTrigger, EnumC28021Bz enumC28021Bz) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(navigationTrigger, 1);
        C24750yX.A0G(threadSummary, 2);
        C24750yX.A0G(c118315hS, 4);
        C24750yX.A0G(c35331fn, 5);
        C141006ie c141006ie = new C141006ie();
        ThreadKey threadKey = threadSummary.A0i;
        C24750yX.A0C(threadKey);
        c141006ie.A08 = threadKey;
        c141006ie.A09 = navigationTrigger;
        c141006ie.A0E = enumC28021Bz;
        String str = ((FbUserSessionImpl) fbUserSession).A00;
        c141006ie.A0Y = AbstractC125395vI.A03(threadSummary, str);
        c141006ie.A0X = AbstractC125395vI.A01(threadSummary, str);
        c141006ie.A0Z = AbstractC125395vI.A04(threadSummary, str);
        Capabilities capabilitiesA00 = AbstractC125395vI.A00(threadSummary, str);
        capabilitiesA00.A00(92);
        c141006ie.A0a = capabilitiesA00.A00(92);
        if (C2TH.A08(threadSummary)) {
            c141006ie.A0D = FKV.A03;
        } else if (C2TH.A07(threadSummary)) {
            c141006ie.A0D = FKV.A02;
            if (C2TH.A06(threadSummary)) {
                c118315hS.A0E(fbUserSession, c35331fn.A00, enumC28021Bz, AbstractC165607oQ.A12(threadKey), C18M.A00(213));
            }
        }
        if (C2TH.A04(threadSummary)) {
            boolean z = threadSummary.A2W;
            c141006ie.A0F = new ThreadPreviewParams(Pj8.A0Y, "", C2TH.A00(C2TH.A08(threadSummary) ? FKV.A03 : FKV.A02, z), z);
        }
        Long l = threadSummary.A1V;
        if (threadKey.A14() && l != null) {
            c141006ie.A03 = l.longValue();
        }
        return c141006ie;
    }
}
