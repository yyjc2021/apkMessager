package com.facebook.messaging.analytics.ttrc.surface.mediaviewer.event;

import com.facebook.xapp.messaging.pre.event.PRELoggingEvent;
import java.util.List;
import p000X.AbstractC76803hP;
import p000X.C24750yX;
import p000X.C2M9;
import p000X.C5VO;

/* loaded from: classes8.dex */
public final class OnMediaSelected extends PRELoggingEvent {
    public static final List A04 = AbstractC76803hP.A0L();
    public final C2M9 A00;
    public final C5VO A01;
    public final String A02;
    public final String A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnMediaSelected(C2M9 c2m9, C5VO c5vo, String str, String str2) {
        super("media_selected");
        C24750yX.A0G(c5vo, 4);
        this.A02 = str;
        this.A03 = str2;
        this.A00 = c2m9;
        this.A01 = c5vo;
    }

    @Override // com.facebook.xapp.messaging.pre.event.PRELoggingEvent, p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.messaging.analytics.ttrc.surface.mediaviewer.event.OnMediaSelected";
    }

    @Override // com.facebook.xapp.messaging.pre.event.PRELoggingEvent, p000X.InterfaceC872644c
    public List B4S() {
        return A04;
    }
}
