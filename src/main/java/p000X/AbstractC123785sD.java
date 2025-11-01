package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.5sD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC123785sD {
    public static final void A00(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        FbNetworkManager fbNetworkManager = (FbNetworkManager) C272118f.A01(65824);
        Object objA05 = AbstractC272018e.A05(68036);
        Integer num = fbNetworkManager.A0P() ? C0RG.A00 : fbNetworkManager.A0S() ? C0RG.A01 : C0RG.A0C;
        C24750yX.A0G(num, 1);
        MailboxFeature mailboxFeature = (MailboxFeature) C1C7.A05(fbUserSession, 98328);
        EGD egd = new EGD(3, fbUserSession, num, objA05);
        int iIntValue = num.intValue();
        int i = 1;
        if (iIntValue != 0) {
            i = 2;
            if (iIntValue != 1) {
                i = 0;
            }
        }
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new ED9(i, 0, mailboxFeature, mailboxFutureImplA04), false);
        mailboxFutureImplA04.addResultCallback(egd);
    }

    public static final boolean A01(FbUserSession fbUserSession, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        C41321rL c41321rL = (C41321rL) C272118f.A01(66086);
        AbstractC272018e.A05(68036);
        return z ? C18N.A1X(C41321rL.A01(c41321rL), 36320652933350018L) : C41331rM.A0A() && C18N.A1X(C41321rL.A01(c41321rL), 36320652933350018L);
    }
}
