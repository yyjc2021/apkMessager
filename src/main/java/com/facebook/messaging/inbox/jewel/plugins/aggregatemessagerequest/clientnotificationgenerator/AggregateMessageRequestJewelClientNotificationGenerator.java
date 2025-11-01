package com.facebook.messaging.inbox.jewel.plugins.aggregatemessagerequest.clientnotificationgenerator;

import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC42681u7;
import p000X.AbstractC93754aD;
import p000X.C22494AmY;
import p000X.C273418w;
import p000X.InterfaceC880948m;

/* loaded from: classes9.dex */
public final class AggregateMessageRequestJewelClientNotificationGenerator {
    public FbUserSession A00;
    public C273418w A01;
    public InterfaceC880948m A02;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r4v0 com.facebook.messaging.inbox.jewel.plugins.aggregatemessagerequest.clientnotificationgenerator.AggregateMessageRequestJewelClientNotificationGenerator) */
    public static final synchronized void A00(AggregateMessageRequestJewelClientNotificationGenerator aggregateMessageRequestJewelClientNotificationGenerator) {
        synchronized (aggregateMessageRequestJewelClientNotificationGenerator) {
            InterfaceC880948m interfaceC880948m = aggregateMessageRequestJewelClientNotificationGenerator.A02;
            if (interfaceC880948m == null || !interfaceC880948m.BV1()) {
                aggregateMessageRequestJewelClientNotificationGenerator.A02 = AbstractC42681u7.A02(null, null, new C22494AmY(aggregateMessageRequestJewelClientNotificationGenerator, null, 24), AbstractC93754aD.A10(), 3);
            }
        }
    }
}
