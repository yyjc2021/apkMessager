package com.facebook.xapp.messaging.composer.attachmentpreview.events;

import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import p000X.AbstractC93754aD;

/* loaded from: classes5.dex */
public final class InsertAttachmentPreviewEvent implements ComposerEvent {
    public static final List A02 = AbstractC93754aD.A0x();
    public final MediaResource A00;
    public final List A01;

    @NeverInline
    public InsertAttachmentPreviewEvent(MediaResource mediaResource, List list) {
        this.A00 = mediaResource;
        this.A01 = list;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.attachmentpreview.events.InsertAttachmentPreviewEvent";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A02;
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
        return "InsertAttachmentPreviewEvent";
    }
}
