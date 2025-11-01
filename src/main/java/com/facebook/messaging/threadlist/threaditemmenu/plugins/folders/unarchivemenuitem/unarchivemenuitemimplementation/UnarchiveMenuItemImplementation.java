package com.facebook.messaging.threadlist.threaditemmenu.plugins.folders.unarchivemenuitem.unarchivemenuitemimplementation;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.List;
import p000X.AbstractC12100Xa;
import p000X.AbstractC165607oQ;
import p000X.AbstractC62092re;
import p000X.AnonymousClass299;
import p000X.C07L;
import p000X.C0X0;
import p000X.C1289065j;
import p000X.C18N;
import p000X.C18P;
import p000X.C18Q;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C28231Dh;
import p000X.C2P5;
import p000X.C2TH;
import p000X.C30394ELd;
import p000X.C34420GQm;
import p000X.C35681Gye;
import p000X.ECF;
import p000X.ECI;
import p000X.EnumC28011By;
import p000X.EnumC34131dQ;
import p000X.EnumC35341fo;
import p000X.EnumC81693qi;
import p000X.FYU;
import p000X.GAZ;
import p000X.GSZ;
import p000X.InterfaceExecutorC879147r;

/* loaded from: classes7.dex */
public abstract class UnarchiveMenuItemImplementation {
    public static final C34420GQm A00(Context context) {
        GSZ gszA00 = GSZ.A00(context);
        gszA00.A00 = 35;
        gszA00.A05(EnumC34131dQ.A1H);
        GSZ.A02(context, gszA00, 2132034124);
        GSZ.A01(context, gszA00, 2132034125);
        return C34420GQm.A00(gszA00, "unarchive");
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadSummary threadSummary) {
        boolean z;
        C24750yX.A0G(threadSummary, 0);
        C18Q.A0W(context, fbUserSession, c0x0);
        if (C2P5.A0C(threadSummary)) {
            z = C1289065j.A00.A03(threadSummary.A06);
        }
        GAZ gaz = null;
        if (z) {
            MailboxFeature mailboxFeature = (MailboxFeature) C1C7.A02(null, fbUserSession, 65699);
            long jA08 = ECF.A08(threadSummary);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, C35681Gye.A00(mailboxFeature, mailboxFutureImplA04, 9, jA08), false);
            C272118f.A01(83024);
            C30394ELd.A00(EnumC81693qi.A1v, fbUserSession, jA08);
            return;
        }
        if (C2TH.A06(threadSummary)) {
            long j = threadSummary.A0i.A04;
            MailboxFeature mailboxFeature2 = (MailboxFeature) C1C7.A02(null, fbUserSession, 68617);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P2 = C18N.A0P(mailboxFeature2, 0);
            MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rA0P2);
            if (interfaceExecutorC879147rA0P2.CtE(C35681Gye.A00(mailboxFeature2, mailboxFutureImplA042, 26, j))) {
                return;
            }
            mailboxFutureImplA042.cancel(false);
            return;
        }
        AnonymousClass299 anonymousClass299 = (AnonymousClass299) C1C7.A02(null, fbUserSession, 67865);
        C07L c07l = c0x0.A0U;
        if (!AbstractC165607oQ.A1a(c07l.A0B())) {
            List listA0B = c07l.A0B();
            C24750yX.A0C(listA0B);
            FragmentActivity activity = ((Fragment) AbstractC12100Xa.A0W(listA0B)).getActivity();
            if (activity != null) {
                FYU fyu = (FYU) C28231Dh.A01(context, 100084);
                View viewA0B = ECF.A0B(activity);
                C24750yX.A0C(viewA0B);
                if (C18N.A1X(C273418w.A09(fyu.A01), 36320704471253735L)) {
                    gaz = new GAZ(viewA0B, fbUserSession, fyu, threadSummary, false);
                }
            }
        }
        anonymousClass299.A02(gaz, threadSummary, false);
    }

    public static final boolean A02(FbUserSession fbUserSession, ThreadSummary threadSummary, EnumC35341fo enumC35341fo) {
        C24750yX.A0G(fbUserSession, 0);
        C18P.A1I(threadSummary, enumC35341fo);
        ThreadKey threadKey = threadSummary.A0i;
        if (threadKey != null && threadKey.A1K() && ((!C2P5.A0C(threadSummary) || !C1289065j.A00.A03(threadSummary.A06)) && enumC35341fo == EnumC35341fo.A0A)) {
            if (EnumC28011By.A0V.A02() != null && threadKey.A04 == r0.intValue()) {
                return false;
            }
            if (EnumC28011By.A0O.A02() != null && threadKey.A04 == r0.intValue()) {
                return false;
            }
        }
        if (!threadSummary.A2M || threadKey.A15()) {
            if (C2P5.A0C(threadSummary) && C1289065j.A00.A03(threadSummary.A06)) {
                C272118f.A01(67967);
                if (C18N.A1X(C1CO.A08(), 36324140446602492L) && C24750yX.areEqual(ECI.A0t(threadSummary.A0h), ThreadKey.A08)) {
                    return true;
                }
            } else {
                EnumC28011By enumC28011By = threadSummary.A0c;
                if (enumC28011By != null && enumC28011By == EnumC28011By.A09) {
                    return true;
                }
            }
        }
        return false;
    }
}
