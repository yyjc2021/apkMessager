package com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.inboxfolder.hidemenuitem;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.TransportAgnosticLogging;
import p000X.AbstractC272018e;
import p000X.AbstractC33450Fpp;
import p000X.AbstractC33547FrR;
import p000X.C0RG;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.CZQ;
import p000X.ECG;
import p000X.ECI;
import p000X.EN0;
import p000X.EnumC28011By;
import p000X.EnumC35341fo;

/* loaded from: classes7.dex */
public abstract class HideMessageRequestFolderMenuItem {
    public static final void A00(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary) {
        C18O.A1K(context, 0, threadSummary);
        C24750yX.A0G(fbUserSession, 3);
        CZQ czq = (CZQ) AbstractC272018e.A07(context, 82766);
        EN0 en0 = (EN0) AbstractC272018e.A05(100081);
        long jA00 = AbstractC33450Fpp.A00(threadSummary.A21);
        String strA0i = C18P.A0i();
        PrivacyContext privacyContext = en0.A01;
        Long lA0s = ECI.A0s();
        Long lValueOf = Long.valueOf(jA00);
        Long lA0Z = C18O.A0Z();
        Integer numA0m = ECG.A0m();
        TransportAgnosticLogging.logTalEventToPipe(privacyContext, 0, false, 6, new Object[]{3, lA0Z, (byte) 0, strA0i, 9, lA0Z, (byte) 0, null, numA0m, lA0Z, (byte) 0, lA0s, 3, lA0Z, (byte) 0, null, numA0m, lA0Z, (byte) 0, null, numA0m, lA0Z, (byte) 0, lValueOf}, AbstractC33547FrR.A00);
        czq.A03(fbUserSession, C0RG.A01);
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
        if (!threadKey.A1K() || (numA02 = EnumC28011By.A0V.A02()) == null) {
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
