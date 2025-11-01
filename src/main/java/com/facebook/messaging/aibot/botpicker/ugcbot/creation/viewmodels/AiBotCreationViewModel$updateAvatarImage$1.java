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

@DebugMetadata(m488c = "com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel$updateAvatarImage$1", m489f = "AiBotCreationViewModel.kt", i = {}, m490l = {720}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class AiBotCreationViewModel$updateAvatarImage$1 extends C0NU implements Function2 {
    public final /* synthetic */ boolean $clearProfileImageCropPoints;
    public final /* synthetic */ String $imageId;
    public final /* synthetic */ String $imagePrompt;
    public final /* synthetic */ String $imageUri;
    public final /* synthetic */ String $imagineImageId;
    public final /* synthetic */ String $profileImageUri;
    public final /* synthetic */ String $selectedStyleId;
    public int label;
    public final /* synthetic */ AiBotCreationViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiBotCreationViewModel$updateAvatarImage$1(AiBotCreationViewModel aiBotCreationViewModel, String str, String str2, String str3, String str4, String str5, String str6, InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        super(2, interfaceC09350Kg);
        this.this$0 = aiBotCreationViewModel;
        this.$imageUri = str;
        this.$imageId = str2;
        this.$clearProfileImageCropPoints = z;
        this.$profileImageUri = str3;
        this.$imagePrompt = str4;
        this.$imagineImageId = str5;
        this.$selectedStyleId = str6;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        return new AiBotCreationViewModel$updateAvatarImage$1(this.this$0, this.$imageUri, this.$imageId, this.$profileImageUri, this.$imagePrompt, this.$imagineImageId, this.$selectedStyleId, interfaceC09350Kg, this.$clearProfileImageCropPoints);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((AiBotCreationViewModel$updateAvatarImage$1) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        Object value;
        BSa bSa;
        String str;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(obj);
            C0WC c0wc = this.this$0.A0N;
            String str2 = this.$profileImageUri;
            String str3 = this.$imageUri;
            String str4 = this.$imagePrompt;
            String str5 = this.$imageId;
            String str6 = this.$imagineImageId;
            String str7 = this.$selectedStyleId;
            do {
                value = c0wc.getValue();
                bSa = (BSa) value;
                str = str2;
                if (str2 == null) {
                    str = str3;
                }
            } while (!c0wc.AH4(value, new BSa(bSa.A01, bSa.A05, str, str3, str4, str5, str6, str7, bSa.A02, bSa.A09)));
            AiBotCreationViewModel aiBotCreationViewModel = this.this$0;
            String str8 = this.$imageUri;
            String str9 = this.$imageId;
            boolean z = this.$clearProfileImageCropPoints;
            this.label = 1;
            AiBotCreationViewModel.A09(aiBotCreationViewModel, str8, str9, this, z);
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        return C0Es.A00;
    }
}
