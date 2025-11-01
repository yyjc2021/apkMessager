package com.facebook.messaging.composer.avatar;

import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AnonymousClass001;
import p000X.C0AK;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.messaging.composer.avatar.StickerSuggestionsController$handleTextChanged$1", m489f = "StickerSuggestionsController.kt", i = {}, m490l = {227}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class StickerSuggestionsController$handleTextChanged$1 extends C0NU implements Function2 {
    public final /* synthetic */ String $text;
    public int label;
    public final /* synthetic */ StickerSuggestionsController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerSuggestionsController$handleTextChanged$1(StickerSuggestionsController stickerSuggestionsController, String str, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.this$0 = stickerSuggestionsController;
        this.$text = str;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        return new StickerSuggestionsController$handleTextChanged$1(this.this$0, this.$text, interfaceC09350Kg);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((StickerSuggestionsController$handleTextChanged$1) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            if (obj instanceof C0AK) {
                C0AX.A01(obj);
            }
            StickerSuggestionsController stickerSuggestionsController = this.this$0;
            String str = this.$text;
            this.label = 1;
            if (StickerSuggestionsController.A00(stickerSuggestionsController, str, this) == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            if (obj instanceof C0AK) {
                C0AX.A01(obj);
            }
        }
        return C0Es.A00;
    }
}
