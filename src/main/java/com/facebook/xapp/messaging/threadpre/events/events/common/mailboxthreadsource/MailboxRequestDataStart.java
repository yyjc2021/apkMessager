package com.facebook.xapp.messaging.threadpre.events.events.common.mailboxthreadsource;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingStartEvent;
import java.util.List;
import p000X.AbstractC16250gj;

/* loaded from: classes4.dex */
public final class MailboxRequestDataStart extends PRELoggingStartEvent {
    public static final List A01 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingStartEvent", "com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent");
    public final ThreadKey A00;

    public MailboxRequestDataStart(ThreadKey threadKey, int i) {
        super(i);
        this.A00 = threadKey;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.threadpre.events.events.common.mailboxthreadsource.MailboxRequestDataStart";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A01;
    }
}
