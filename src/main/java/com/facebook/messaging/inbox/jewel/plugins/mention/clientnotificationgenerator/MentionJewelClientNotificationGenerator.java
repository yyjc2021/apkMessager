package com.facebook.messaging.inbox.jewel.plugins.mention.clientnotificationgenerator;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC42681u7;
import p000X.AbstractC93754aD;
import p000X.C0K4;
import p000X.C22494AmY;
import p000X.InterfaceC880948m;

/* loaded from: classes9.dex */
public final class MentionJewelClientNotificationGenerator {
    public Context A00;
    public FbUserSession A01;
    public C0K4 A02;
    public InterfaceC880948m A03;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r4v0 com.facebook.messaging.inbox.jewel.plugins.mention.clientnotificationgenerator.MentionJewelClientNotificationGenerator) */
    public static final synchronized void A00(MentionJewelClientNotificationGenerator mentionJewelClientNotificationGenerator) {
        synchronized (mentionJewelClientNotificationGenerator) {
            InterfaceC880948m interfaceC880948m = mentionJewelClientNotificationGenerator.A03;
            if (interfaceC880948m == null || !interfaceC880948m.BV1()) {
                mentionJewelClientNotificationGenerator.A03 = AbstractC42681u7.A02(null, null, new C22494AmY(mentionJewelClientNotificationGenerator, null, 25), AbstractC93754aD.A10(), 3);
            }
        }
    }
}
