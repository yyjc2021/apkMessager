package com.facebook.messaging.composer.quickreply.plugins.quickreplydataloader.lastmessage;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Iterator;
import java.util.List;
import p000X.C137476cL;
import p000X.C181488gO;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C2A7;
import p000X.C4IA;
import p000X.InterfaceC22329Ajq;

/* loaded from: classes5.dex */
public final class LastMessageQuickReplyDataLoaderImplementation {
    public ListenableFuture A00;
    public final Context A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C137476cL A06;

    public LastMessageQuickReplyDataLoaderImplementation(Context context, FbUserSession fbUserSession, C137476cL c137476cL) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(c137476cL, 2);
        C24750yX.A0G(fbUserSession, 3);
        this.A01 = context;
        this.A06 = c137476cL;
        this.A02 = fbUserSession;
        this.A03 = C273318u.A00(67880);
        this.A04 = C273318u.A00(69069);
        this.A05 = C273518x.A00(16421);
    }

    public static final C181488gO A00(List list) {
        InterfaceC22329Ajq interfaceC22329Ajq;
        Object next;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                InterfaceC22329Ajq interfaceC22329Ajq2 = (InterfaceC22329Ajq) next;
                if (interfaceC22329Ajq2 instanceof C181488gO) {
                    Message message = ((C181488gO) interfaceC22329Ajq2).A03;
                    if (!C2A7.A0I(message) && !C4IA.A03(message)) {
                        break;
                    }
                }
            }
            interfaceC22329Ajq = (InterfaceC22329Ajq) next;
        } else {
            interfaceC22329Ajq = null;
        }
        if (interfaceC22329Ajq instanceof C181488gO) {
            return (C181488gO) interfaceC22329Ajq;
        }
        return null;
    }
}
