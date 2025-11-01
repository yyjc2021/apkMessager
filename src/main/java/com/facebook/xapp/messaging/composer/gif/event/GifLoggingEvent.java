package com.facebook.xapp.messaging.composer.gif.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.google.common.collect.ImmutableMap;
import java.util.List;
import p000X.AbstractC93754aD;
import p000X.COP;
import p000X.COS;

/* loaded from: classes4.dex */
public final class GifLoggingEvent implements ComposerEvent {
    public static final List A06 = AbstractC93754aD.A0x();
    public int A00;
    public COP A01;
    public COS A02;
    public ImmutableMap A03;
    public String A04;
    public String A05;

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.gif.event.GifLoggingEvent";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A06;
    }

    @Override // com.facebook.xapp.messaging.composer.event.ComposerEvent
    public /* synthetic */ boolean B9X() {
        return false;
    }

    @Override // com.facebook.xapp.messaging.composer.event.ComposerEvent
    public /* synthetic */ boolean BAe() {
        return false;
    }

    @Override // com.facebook.xapp.messaging.composer.event.ComposerEvent
    public String BKa() {
        return "GifLoggingEvent";
    }
}
