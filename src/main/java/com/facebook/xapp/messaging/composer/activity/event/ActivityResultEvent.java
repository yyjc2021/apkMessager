package com.facebook.xapp.messaging.composer.activity.event;

import android.content.Intent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import p000X.AbstractC93754aD;

/* loaded from: classes4.dex */
public final class ActivityResultEvent implements ComposerEvent {
    public static final List A03 = AbstractC93754aD.A0x();
    public int A00;
    public int A01;
    public Intent A02;

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.activity.event.ActivityResultEvent";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A03;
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
        return "ActivityResultEvent";
    }
}
