package com.facebook.zero.messenger.plugins.messenger.semi.nux;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentsSystrace;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import p000X.AbstractC165607oQ;
import p000X.C181488gO;
import p000X.C182088hX;
import p000X.C1GB;
import p000X.C24750yX;
import p000X.C26T;
import p000X.C26u;
import p000X.C28231Dh;
import p000X.C41681s6;
import p000X.C4IA;
import p000X.EnumC182458iJ;
import p000X.IOL;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public abstract class SemiFreeNuxDecoration {
    public static final C26T A00(C1GB c1gb, C41681s6 c41681s6, C181488gO c181488gO) {
        C24750yX.A0J(c1gb, c181488gO);
        try {
            ComponentsSystrace.A01("createSemiFreeMessengerContentNuxComponent");
            C26u c26uA0V = AbstractC165607oQ.A0V(c1gb, c41681s6);
            IOL iol = new IOL();
            iol.A00 = c181488gO;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return AbstractC165607oQ.A0X(c26uA0V, iol);
        } finally {
            ComponentsSystrace.A00();
        }
    }

    public static final boolean A01(Context context, FbUserSession fbUserSession, C181488gO c181488gO, EnumC182458iJ enumC182458iJ) {
        ParticipantInfo participantInfo;
        String str;
        C24750yX.A0G(context, 0);
        C24750yX.A0G(c181488gO, 1);
        C24750yX.A0G(enumC182458iJ, 2);
        C24750yX.A0G(fbUserSession, 3);
        if (enumC182458iJ == EnumC182458iJ.A0L) {
            return false;
        }
        Message message = c181488gO.A03;
        return (C4IA.A03(message) || (participantInfo = message.A0L) == null || (str = participantInfo.A0G.f3830id) == null || str.length() == 0 || !c181488gO.A0n || ((C182088hX) C28231Dh.A01(context, 68367)).A01(fbUserSession, c181488gO, null)) ? false : true;
    }
}
