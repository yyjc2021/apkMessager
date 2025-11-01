package com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels;

import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC22353AkE;
import p000X.AnonymousClass001;
import p000X.BSa;
import p000X.C0AX;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C0WC;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel$onVisualStyleSelected$1", m489f = "AiBotCreationViewModel.kt", i = {}, m490l = {}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class AiBotCreationViewModel$onVisualStyleSelected$1 extends C0NU implements Function2 {
    public final /* synthetic */ String $imageId;
    public final /* synthetic */ String $imagePrompt;
    public final /* synthetic */ String $imageUri;
    public final /* synthetic */ String $imagineImageId;
    public final /* synthetic */ String $selectedStyleId;
    public int label;
    public final /* synthetic */ AiBotCreationViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiBotCreationViewModel$onVisualStyleSelected$1(AiBotCreationViewModel aiBotCreationViewModel, String str, String str2, String str3, String str4, String str5, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.this$0 = aiBotCreationViewModel;
        this.$imageUri = str;
        this.$imagePrompt = str2;
        this.$imageId = str3;
        this.$imagineImageId = str4;
        this.$selectedStyleId = str5;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        return new AiBotCreationViewModel$onVisualStyleSelected$1(this.this$0, this.$imageUri, this.$imagePrompt, this.$imageId, this.$imagineImageId, this.$selectedStyleId, interfaceC09350Kg);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((AiBotCreationViewModel$onVisualStyleSelected$1) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        Object value;
        BSa bSa;
        if (this.label != 0) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        C0WC c0wc = this.this$0.A0N;
        String str = this.$imageUri;
        String str2 = this.$imagePrompt;
        String str3 = this.$imageId;
        String str4 = this.$imagineImageId;
        String str5 = this.$selectedStyleId;
        do {
            value = c0wc.getValue();
            bSa = (BSa) value;
        } while (!c0wc.AH4(value, new BSa(bSa.A01, bSa.A05, str, str, str2, str3, str4, str5, bSa.A02, bSa.A09)));
        this.this$0.A0R(true);
        return C0Es.A00;
    }
}
