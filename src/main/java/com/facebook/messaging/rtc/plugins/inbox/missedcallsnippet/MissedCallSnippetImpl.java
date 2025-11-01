package com.facebook.messaging.rtc.plugins.inbox.missedcallsnippet;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.base.Objects;
import p000X.AbstractC29061Hl;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C2Z4;
import p000X.C51462Po;
import p000X.C51472Pp;
import p000X.C54022as;
import p000X.EnumC54032at;
import p000X.InterfaceC90164Io;

/* loaded from: classes2.dex */
public final class MissedCallSnippetImpl {
    public final FbUserSession A00;
    public final C273418w A01;
    public final Context A02;

    public MissedCallSnippetImpl(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A02 = context;
        this.A00 = fbUserSession;
        this.A01 = C273318u.A00(67697);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C2Z4 A00(ThreadSummary threadSummary) {
        ThreadKey threadKey;
        C24750yX.A0G(threadSummary, 0);
        FbUserSession fbUserSession = this.A00;
        C51472Pp c51472Pp = (C51472Pp) AbstractC29061Hl.A06(fbUserSession, 67488);
        ParticipantInfo participantInfo = threadSummary.A0e;
        if (participantInfo != null && Objects.equal(c51472Pp.A00, participantInfo.A0G)) {
            return null;
        }
        C0M4 c0m4 = this.A01.A00;
        c0m4.get();
        if (C51472Pp.A00(threadSummary, c51472Pp)) {
            threadKey = threadSummary.A0i;
            if (!ThreadKey.A0q(threadKey)) {
                if (!C51472Pp.A00(threadSummary, c51472Pp)) {
                    return null;
                }
                threadKey = threadSummary.A0i;
                if (!ThreadKey.A0W(threadKey) || !((MobileConfigUnsafeContext) ((InterfaceC90164Io) ((C51462Po) c0m4.get()).A00.A00.get())).Ac4(36314974990378259L)) {
                    return null;
                }
            }
        }
        C54022as c54022as = (C54022as) AbstractC29061Hl.A06(fbUserSession, 68254);
        EnumC54032at enumC54032at = (EnumC54032at) c54022as.A02.get(threadKey);
        if (enumC54032at != null) {
            C54022as.A00(enumC54032at, threadSummary, c54022as, 1);
        }
        String string = this.A02.getString(2132033224);
        C24750yX.A0C(string);
        return new C2Z4(string, threadSummary.A2P ? C0RG.A01 : C0RG.A00);
    }
}
