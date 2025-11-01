package com.facebook.messaging.composer.avatar;

import com.facebook.messaging.model.threadkey.ThreadKey;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AnonymousClass001;
import p000X.C0AK;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0B1;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C0Qt;
import p000X.C186498q8;
import p000X.C22401Al1;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC17500kW;

@DebugMetadata(m488c = "com.facebook.messaging.composer.avatar.StickerSuggestionsController$onStart$1", m489f = "StickerSuggestionsController.kt", i = {}, m490l = {132}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class StickerSuggestionsController$onStart$1 extends C0NU implements Function2 {
    public final /* synthetic */ long $debounceMs;
    public final /* synthetic */ ThreadKey $threadKey;
    public int label;
    public final /* synthetic */ StickerSuggestionsController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerSuggestionsController$onStart$1(StickerSuggestionsController stickerSuggestionsController, ThreadKey threadKey, InterfaceC09350Kg interfaceC09350Kg, long j) {
        super(2, interfaceC09350Kg);
        this.this$0 = stickerSuggestionsController;
        this.$debounceMs = j;
        this.$threadKey = threadKey;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        return new StickerSuggestionsController$onStart$1(this.this$0, this.$threadKey, interfaceC09350Kg, this.$debounceMs);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((StickerSuggestionsController$onStart$1) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            if (obj instanceof C0AK) {
                C0AX.A01(obj);
            }
            InterfaceC17500kW interfaceC17500kWA00 = C0Qt.A00(new C22401Al1(this.this$0.A0M, 2), this.$debounceMs);
            C186498q8 c186498q8 = new C186498q8(this.this$0, this.$threadKey, (InterfaceC09350Kg) null, 3, 42);
            this.label = 1;
            if (C0B1.A00(this, c186498q8, interfaceC17500kWA00) == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        return C0Es.A00;
    }
}
