package com.facebook.messaging.analytics.ttrc.surface.inbox.event;

import com.facebook.xapp.messaging.pre.event.PRELoggingEvent;
import java.util.List;
import p000X.AbstractC16250gj;

/* loaded from: classes2.dex */
public final class OnInboxTrayFrameDrawn extends PRELoggingEvent {
    public static final List A01 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.pre.event.PRELoggingEvent");
    public final int A00;

    public OnInboxTrayFrameDrawn(int i) {
        super("inbox_tray/frame_drawn");
        this.A00 = i;
    }
}
