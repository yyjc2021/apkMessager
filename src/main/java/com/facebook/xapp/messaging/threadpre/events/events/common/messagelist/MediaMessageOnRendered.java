package com.facebook.xapp.messaging.threadpre.events.events.common.messagelist;

import com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent;
import java.util.List;
import p000X.AbstractC165627oS;
import p000X.C18M;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class MediaMessageOnRendered extends PRELoggingEvent {
    public static final List A01 = AbstractC165627oS.A18();
    public String A00;

    public MediaMessageOnRendered(int i, String str) {
        super(i);
        this.A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent
    public String A00() {
        return "media_message_render";
    }

    @Override // com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent
    public String A01() {
        return "";
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return C18M.A00(368);
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A01;
    }
}
