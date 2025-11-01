package com.facebook.messaging.polling.plugins.core.composerentrypoint;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import p000X.AbstractC118605iD;
import p000X.AbstractC272018e;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C113355Tl;
import p000X.C137896d5;
import p000X.C180058dK;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C2N6;
import p000X.C2O6;
import p000X.C2TH;
import p000X.EnumC179928d3;
import p000X.EnumC34131dQ;

/* loaded from: classes5.dex */
public abstract class PollingComposerEntryPointImplementation {
    public static final C273418w A00 = C273318u.A00(67370);

    public static final C180058dK A00(Context context) {
        C24750yX.A0G(context, 0);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A5p;
        String string = context.getString(2132030603);
        if (string != null) {
            return new C180058dK(null, enumC34131dQ, new C2O6(-29399, -29399), null, null, string, "polling", false, false, false);
        }
        C2N6.A07(string, "name");
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A01(FbUserSession fbUserSession, EnumC179928d3 enumC179928d3, ThreadSummary threadSummary, Capabilities capabilities) {
        Integer num;
        C24750yX.A0G(enumC179928d3, 1);
        C24750yX.A0G(capabilities, 2);
        C24750yX.A0G(fbUserSession, 4);
        EnumC179928d3 enumC179928d32 = EnumC179928d3.A04;
        if (!capabilities.A00(36) || (threadSummary != null && AbstractC118605iD.A01(threadSummary))) {
            num = C0RG.A0C;
        } else if (((C137896d5) A00.A00.get()).A01() || !C2TH.A07(threadSummary) || C2TH.A0B(threadSummary)) {
            num = C0RG.A00;
        } else if (((C113355Tl) AbstractC272018e.A05(100163)).A0A(threadSummary)) {
            num = C0RG.A01;
        }
        return num == (enumC179928d3 == enumC179928d32 ? C0RG.A00 : C0RG.A01);
    }
}
