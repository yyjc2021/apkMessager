package com.facebook.messaging.analytics.merlin.plugins.core.reelsviewer;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Map;
import p000X.AbstractC29061Hl;
import p000X.C24750yX;
import p000X.C26155CUl;
import p000X.C27167Cpy;
import p000X.C273418w;
import p000X.C6JA;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class MessengerReelsViewerVPVProcessor {
    public final FbUserSession A00;

    public MessengerReelsViewerVPVProcessor(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
    }

    public static final void A00(MessengerReelsViewerVPVProcessor messengerReelsViewerVPVProcessor, String str, String str2, String str3, int i) {
        C27167Cpy c27167Cpy = (C27167Cpy) AbstractC29061Hl.A06(messengerReelsViewerVPVProcessor.A00, 83146);
        C24750yX.A0G(str, 0);
        Map map = c27167Cpy.A01;
        C26155CUl c26155CUl = (C26155CUl) map.get(str);
        int iA00 = (int) ((C6JA) C273418w.A0D(c27167Cpy.A00)).A00.A00(str);
        if (c26155CUl != null) {
            c26155CUl.A01 = Math.max(c26155CUl.A01, iA00);
            return;
        }
        C26155CUl c26155CUl2 = new C26155CUl();
        c26155CUl2.A04 = str;
        c26155CUl2.A03 = str2;
        c26155CUl2.A02 = str3;
        c26155CUl2.A00 = i;
        c26155CUl2.A01 = iA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        map.put(str, c26155CUl2);
    }
}
