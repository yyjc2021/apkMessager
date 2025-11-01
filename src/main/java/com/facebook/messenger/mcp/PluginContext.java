package com.facebook.messenger.mcp;

import com.facebook.msys.mca.Mailbox;
import p000X.C24750yX;

/* loaded from: classes5.dex */
public final class PluginContext {
    public final Mailbox A00;

    public PluginContext(Mailbox mailbox) {
        C24750yX.A0G(mailbox, 1);
        this.A00 = mailbox;
    }

    public final Mailbox getMailbox() {
        return this.A00;
    }
}
