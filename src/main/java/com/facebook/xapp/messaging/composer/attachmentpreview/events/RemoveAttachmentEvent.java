package com.facebook.xapp.messaging.composer.attachmentpreview.events;

import android.net.Uri;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import p000X.AbstractC93754aD;
import p000X.C24750yX;

/* loaded from: classes4.dex */
public final class RemoveAttachmentEvent implements ComposerEvent {
    public static final List A01 = AbstractC93754aD.A0x();
    public final Uri A00;

    @NeverInline
    public RemoveAttachmentEvent(Uri uri) {
        C24750yX.A0G(uri, 1);
        this.A00 = uri;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.attachmentpreview.events.RemoveAttachmentEvent";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A01;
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
        return "RemoveAttachmentEvent";
    }
}
