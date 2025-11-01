package com.facebook.messaging.threadlist.threaditemmenu.plugins.core.archivemenuitem;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.inbox.units.InboxTrackableItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import p000X.AbstractC22352AkD;
import p000X.AbstractC272018e;
import p000X.AbstractC62092re;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass299;
import p000X.C07L;
import p000X.C0X0;
import p000X.C1289065j;
import p000X.C18N;
import p000X.C18P;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C28231Dh;
import p000X.C28276DSw;
import p000X.C2P5;
import p000X.C2PO;
import p000X.C2TH;
import p000X.C30394ELd;
import p000X.C34420GQm;
import p000X.C34421dv;
import p000X.C35681Gye;
import p000X.ECF;
import p000X.ECG;
import p000X.ECI;
import p000X.ECJ;
import p000X.EnumC28011By;
import p000X.EnumC34131dQ;
import p000X.EnumC81693qi;
import p000X.FYU;
import p000X.Fff;
import p000X.GAZ;
import p000X.GSZ;
import p000X.InterfaceExecutorC879147r;

/* loaded from: classes7.dex */
public abstract class ArchiveMenuItemImplementation {
    public static final C34420GQm A00(Context context, FbUserSession fbUserSession) {
        boolean zA0V = C24750yX.A0V(context, fbUserSession);
        int i = ECJ.A1K() ? 2132035557 : 2132034103;
        GSZ gsz = new GSZ();
        gsz.A00 = zA0V ? 1 : 0;
        gsz.A05(EnumC34131dQ.A1G);
        GSZ.A02(context, gsz, i);
        GSZ.A01(context, gsz, 2132034104);
        return C34420GQm.A00(gsz, "archive");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(Context context, C0X0 c0x0, FbUserSession fbUserSession, InboxTrackableItem inboxTrackableItem, ThreadSummary threadSummary) throws NumberFormatException {
        boolean z;
        FragmentActivity activity;
        View viewA0B;
        C24750yX.A0G(threadSummary, 0);
        AbstractC93764aE.A0j(1, context, fbUserSession, c0x0);
        if (C2PO.A02(threadSummary)) {
            ((Fff) AbstractC272018e.A07(context, 100083)).A00(context, fbUserSession, threadSummary, inboxTrackableItem != null ? inboxTrackableItem.A01 : -1);
            return;
        }
        if (C2P5.A0C(threadSummary)) {
            z = C1289065j.A00.A03(threadSummary.A06);
        }
        GAZ gaz = null;
        if (z) {
            MailboxFeature mailboxFeature = (MailboxFeature) C1C7.A02(null, fbUserSession, 65699);
            long jA08 = ECF.A08(threadSummary);
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, C35681Gye.A00(mailboxFeature, mailboxFutureImplA04, 13, jA08), false);
            C272118f.A01(83024);
            C30394ELd.A00(EnumC81693qi.A0E, fbUserSession, jA08);
            return;
        }
        if (C2TH.A06(threadSummary)) {
            long j = threadSummary.A0i.A04;
            MailboxFeature mailboxFeature2 = (MailboxFeature) C1C7.A02(null, fbUserSession, 68617);
            InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = mailboxFeature2.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rARm2);
            if (interfaceExecutorC879147rARm2.CtE(new C28276DSw(24, j, mailboxFeature2, mailboxFutureImplA042))) {
                return;
            }
            mailboxFutureImplA042.cancel(false);
            return;
        }
        AnonymousClass299 anonymousClass299 = (AnonymousClass299) C1C7.A02(null, fbUserSession, 67865);
        C07L c07l = c0x0.A0U;
        if (c07l.A0B().size() > 0 && (activity = ((Fragment) c07l.A0B().get(c07l.A0B().size() - 1)).getActivity()) != null && (viewA0B = ECF.A0B(activity)) != null) {
            FYU fyu = (FYU) C28231Dh.A01(context, 100084);
            if (C18N.A1X(C273418w.A09(fyu.A01), 36320704471253735L)) {
                gaz = new GAZ(viewA0B, fbUserSession, fyu, threadSummary, true);
            }
        }
        anonymousClass299.A02(gaz, threadSummary, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A02(FbUserSession fbUserSession, ThreadSummary threadSummary) {
        boolean z;
        ThreadKey threadKey;
        C18P.A1I(fbUserSession, threadSummary);
        boolean zA04 = C2TH.A04(threadSummary);
        C271918d c271918dA00 = C271918d.A00(68673);
        boolean zA1O = C18P.A1O();
        ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
        if (ThreadKey.A0Y(threadKeyA0b)) {
            z = C18N.A1X(ECG.A0e(c271918dA00), 36314034387361844L) ? false : true;
        }
        if (!zA1O && !ThreadKey.A0s(threadKeyA0b)) {
            if (!((C34421dv) C272118f.A01(67655)).A01() && !ThreadKey.A0f(threadKeyA0b) && !z && (!zA04 || (C2TH.A06(threadSummary) && C18N.A1X(ECG.A0d(67967), 36324140446340344L)))) {
                EnumC28011By enumC28011By = threadSummary.A0c;
                if (enumC28011By == null) {
                    c271918dA00.get();
                    Integer num = threadSummary.A1R;
                    if ((num == null || num.intValue() == 0) && ((threadKey = threadSummary.A0g) == null || threadKey.A04 != -18)) {
                        return true;
                    }
                } else if (C2P5.A0C(threadSummary) && C1289065j.A00.A03(threadSummary.A06)) {
                    boolean zAreEqual = C24750yX.areEqual(ECI.A0t(threadSummary.A0h), ThreadKey.A0A);
                    C272118f.A01(67967);
                    if (zAreEqual && C18N.A1X(C1CO.A08(), 36324140446602492L)) {
                    }
                } else if (!enumC28011By.A03() && enumC28011By != EnumC28011By.A09 && enumC28011By != EnumC28011By.A0E) {
                }
            }
        }
        return false;
    }
}
