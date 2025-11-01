package com.facebook.xapp.messaging.composer.datasource.event;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import p000X.AbstractC16250gj;

/* loaded from: classes4.dex */
public final class DataSourceComposerEvent implements ComposerEvent {
    public static final List A03 = AbstractC16250gj.A1H("com.facebook.xapp.messaging.composer.event.ComposerEvent");
    public final Object A00;
    public final boolean A01;
    public final boolean A02;

    public DataSourceComposerEvent(Object obj, boolean z, boolean z2) {
        this.A00 = obj;
        this.A02 = z;
        this.A01 = z2;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.datasource.event.DataSourceComposerEvent";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A03;
    }

    @Override // com.facebook.xapp.messaging.composer.event.ComposerEvent
    public boolean B9X() {
        return this.A01;
    }

    @Override // com.facebook.xapp.messaging.composer.event.ComposerEvent
    public boolean BAe() {
        return this.A02;
    }

    @Override // com.facebook.xapp.messaging.composer.event.ComposerEvent
    public String BKa() {
        return "DataSourceComposerEvent";
    }
}
