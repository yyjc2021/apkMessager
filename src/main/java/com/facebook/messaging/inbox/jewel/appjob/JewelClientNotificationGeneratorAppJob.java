package com.facebook.messaging.inbox.jewel.appjob;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.inbox.jewel.plugins.aggregatemessagerequest.clientnotificationgenerator.AggregateMessageRequestJewelClientNotificationGenerator;
import com.facebook.messaging.inbox.jewel.plugins.mention.clientnotificationgenerator.MentionJewelClientNotificationGenerator;
import java.util.concurrent.atomic.AtomicInteger;
import p000X.C18N;
import p000X.C18P;
import p000X.C1Y5;
import p000X.C1YE;
import p000X.C47691Mmb;
import p000X.C48638NDq;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class JewelClientNotificationGeneratorAppJob {
    public final Context A00 = FbInjector.A00();

    public final void A00() {
        C47691Mmb c47691Mmb = (C47691Mmb) C1Y5.A00("com_facebook_messaging_inbox_jewel_plugins_interfaces_clientnotificationgenerator_JewelClientNotificationGeneratorInterfaceSpec", "All", new Object[]{this.A00, C18P.A0K()});
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C48638NDq c48638NDq = c47691Mmb.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c48638NDq.A05;
        c1ye.A05("messaging.inbox.jewel.clientnotificationgenerator.JewelClientNotificationGeneratorInterfaceSpec", "generateOnAppForegrounded");
        try {
            try {
                if (C48638NDq.A01(c48638NDq)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.inbox.jewel.mention.clientnotificationgenerator.MentionJewelClientNotificationGenerator", "generateOnAppForegrounded");
                    try {
                        MentionJewelClientNotificationGenerator.A00(c48638NDq.A04);
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (C48638NDq.A00(c48638NDq)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.inbox.jewel.aggregatemessagerequest.clientnotificationgenerator.AggregateMessageRequestJewelClientNotificationGenerator", "generateOnAppForegrounded");
                    AggregateMessageRequestJewelClientNotificationGenerator.A00(c48638NDq.A03);
                    C18P.A18(c1ye);
                }
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }

    public final void A01() {
        C47691Mmb c47691Mmb = (C47691Mmb) C1Y5.A00("com_facebook_messaging_inbox_jewel_plugins_interfaces_clientnotificationgenerator_JewelClientNotificationGeneratorInterfaceSpec", "All", new Object[]{this.A00, C18P.A0K()});
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C48638NDq c48638NDq = c47691Mmb.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c48638NDq.A05;
        c1ye.A05("messaging.inbox.jewel.clientnotificationgenerator.JewelClientNotificationGeneratorInterfaceSpec", "generateOnLoginQueriesComplete");
        try {
            try {
                if (C48638NDq.A01(c48638NDq)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.inbox.jewel.mention.clientnotificationgenerator.MentionJewelClientNotificationGenerator", "generateOnLoginQueriesComplete");
                    try {
                        MentionJewelClientNotificationGenerator.A00(c48638NDq.A04);
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (C48638NDq.A00(c48638NDq)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.inbox.jewel.aggregatemessagerequest.clientnotificationgenerator.AggregateMessageRequestJewelClientNotificationGenerator", "generateOnLoginQueriesComplete");
                    AggregateMessageRequestJewelClientNotificationGenerator.A00(c48638NDq.A03);
                    C18P.A18(c1ye);
                }
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }
}
