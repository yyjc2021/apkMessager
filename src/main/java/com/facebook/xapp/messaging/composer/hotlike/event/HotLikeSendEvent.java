package com.facebook.xapp.messaging.composer.hotlike.event;

import com.facebook.stickers.model.Sticker;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C7Z6;

/* loaded from: classes4.dex */
public final class HotLikeSendEvent implements ComposerEvent {
    public static final List A07 = AbstractC93754aD.A0x();
    public final Sticker A00;
    public final Integer A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;

    public HotLikeSendEvent(C7Z6 c7z6) {
        this.A01 = c7z6.A01;
        String str = c7z6.A02;
        this.A02 = str;
        String str2 = c7z6.A03;
        this.A03 = str2;
        this.A05 = c7z6.A05;
        this.A04 = c7z6.A04;
        this.A00 = c7z6.A00;
        if (str == null && str2 == null) {
            throw AnonymousClass001.A0P("HotLike must correspond to either a sticker or an emoji.");
        }
        this.A06 = "HotLikeSendEvent";
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.composer.hotlike.event.HotLikeSendEvent";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return A07;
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
        return this.A06;
    }
}
