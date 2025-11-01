package com.facebook.messaging.analytics.ttrc.surface.inbox.event;

import com.facebook.xapp.messaging.pre.event.PRELoggingEvent;
import java.util.List;
import p000X.AbstractC16250gj;

/* loaded from: classes2.dex */
public final class NoteLoadEnd extends PRELoggingEvent {
    public static final List A00 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.pre.event.PRELoggingEvent");

    public NoteLoadEnd() {
        super("inbox_tray/note/load", "_end");
    }
}
