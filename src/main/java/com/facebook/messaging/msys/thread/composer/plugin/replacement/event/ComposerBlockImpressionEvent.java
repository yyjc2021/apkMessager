package com.facebook.messaging.msys.thread.composer.plugin.replacement.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.List;
import p000X.AbstractC93754aD;
import p000X.EnumC198489Zf;

/* loaded from: classes4.dex */
public final class ComposerBlockImpressionEvent implements ComposerEvent {
    public static final List A06 = AbstractC93754aD.A0x();
    public int A00;
    public EnumC198489Zf A01;
    public HeterogeneousMap A02;
    public Long A03;
    public String A04;
    public String A05;

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.messaging.msys.thread.composer.plugin.replacement.event.ComposerBlockImpressionEvent";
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
        return "ComposerBlockImpressionEvent";
    }
}
