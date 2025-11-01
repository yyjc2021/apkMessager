package com.facebook.messaging.analytics.ttrc.surface.search.event;

import com.facebook.xapp.messaging.pre.event.PRELoggingEvent;
import java.util.List;
import p000X.AbstractC76803hP;

/* loaded from: classes7.dex */
public final class OnSearchItemClicked extends PRELoggingEvent {
    public static final List A00 = AbstractC76803hP.A0L();

    public OnSearchItemClicked() {
        super("search/item_click");
    }

    @Override // com.facebook.xapp.messaging.pre.event.PRELoggingEvent, p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.messaging.analytics.ttrc.surface.search.event.OnSearchItemClicked";
    }

    @Override // com.facebook.xapp.messaging.pre.event.PRELoggingEvent, p000X.InterfaceC872644c
    public List B4S() {
        return A00;
    }
}
