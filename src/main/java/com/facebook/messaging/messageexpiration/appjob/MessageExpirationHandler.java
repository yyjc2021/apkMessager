package com.facebook.messaging.messageexpiration.appjob;

import p000X.AbstractC22358AkJ;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.C18N;
import p000X.C1Ae;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C21n;
import p000X.C21y;
import p000X.C22L;
import p000X.C273418w;
import p000X.CZS;
import p000X.InterfaceC76673fl;

/* loaded from: classes6.dex */
public final class MessageExpirationHandler {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;

    public static final boolean A00(MessageExpirationHandler messageExpirationHandler) {
        if (((C22L) C273418w.A0D(messageExpirationHandler.A02)).A02()) {
            InterfaceC76673fl interfaceC76673fl = ((CZS) C273418w.A0D(messageExpirationHandler.A04)).A00.A00.A00;
            if (AbstractC22358AkJ.A0x(((C21y) AbstractC29061Hl.A05(interfaceC76673fl, C1BN.A08(AbstractC272018e.A09(interfaceC76673fl, 65552)), 82163)).A06()) == C21n.A03) {
                return true;
            }
        }
        C273418w.A0G(messageExpirationHandler.A02);
        C1BN.A0A();
        return C18N.A1X(C1CO.A08(), 36320661522694809L);
    }
}
