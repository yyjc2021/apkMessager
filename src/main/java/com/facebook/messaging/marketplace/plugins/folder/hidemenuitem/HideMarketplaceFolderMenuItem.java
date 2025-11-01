package com.facebook.messaging.marketplace.plugins.folder.hidemenuitem;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import p000X.AbstractC22355AkG;
import p000X.AbstractC62092re;
import p000X.C24750yX;
import p000X.EDK;
import p000X.EnumC28011By;
import p000X.EnumC35341fo;
import p000X.InterfaceExecutorC879147r;

/* loaded from: classes7.dex */
public abstract class HideMarketplaceFolderMenuItem {
    public static final void A00(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        MailboxFeature mailboxFeatureA0Z = AbstractC22355AkG.A0Z(fbUserSession, 82294);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (interfaceExecutorC879147rARm.CtE(EDK.A01(mailboxFeatureA0Z, mailboxFutureImplA04, 6))) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A01(ThreadSummary threadSummary, EnumC35341fo enumC35341fo) {
        boolean z;
        Integer numA02;
        boolean zA0Q = C24750yX.A0Q(0, threadSummary, enumC35341fo);
        ThreadKey threadKey = threadSummary.A0i;
        if (!threadKey.A1K() || (numA02 = EnumC28011By.A0O.A02()) == null) {
            z = false;
        } else {
            long j = threadKey.A04;
            z = true;
            if (j != numA02.intValue()) {
            }
        }
        if (enumC35341fo == EnumC35341fo.A0A && z) {
            return zA0Q;
        }
        return false;
    }
}
