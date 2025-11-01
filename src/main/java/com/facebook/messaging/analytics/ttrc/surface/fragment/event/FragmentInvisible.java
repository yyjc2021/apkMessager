package com.facebook.messaging.analytics.ttrc.surface.fragment.event;

import com.facebook.xapp.messaging.pre.event.PRELoggingEvent;
import java.util.List;
import p000X.AbstractC10760Rg;
import p000X.AbstractC16250gj;
import p000X.C24750yX;

/* loaded from: classes4.dex */
public final class FragmentInvisible extends PRELoggingEvent {
    public static final List A01 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.pre.event.PRELoggingEvent");
    public final String A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentInvisible(String str) {
        super(AbstractC10760Rg.A0Z(str, "/fragment/invisible"));
        C24750yX.A0G(str, 1);
        this.A00 = str;
    }

    @Override // com.facebook.xapp.messaging.pre.event.PRELoggingEvent, p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.messaging.analytics.ttrc.surface.fragment.event.FragmentInvisible";
    }

    @Override // com.facebook.xapp.messaging.pre.event.PRELoggingEvent, p000X.InterfaceC872644c
    public List B4S() {
        return A01;
    }
}
