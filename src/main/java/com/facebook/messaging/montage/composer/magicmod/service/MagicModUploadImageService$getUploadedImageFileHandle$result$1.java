package com.facebook.messaging.montage.composer.magicmod.service;

import android.graphics.Bitmap;
import com.facebook.auth.usersession.FbUserSession;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import p000X.AnonymousClass001;
import p000X.BTR;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.messaging.montage.composer.magicmod.service.MagicModUploadImageService$getUploadedImageFileHandle$result$1", m489f = "MagicModUploadImageService.kt", i = {}, m490l = {80}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class MagicModUploadImageService$getUploadedImageFileHandle$result$1 extends C0NU implements Function1 {
    public final /* synthetic */ Bitmap $bitmap;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ BTR $image;
    public int label;
    public final /* synthetic */ MagicModUploadImageService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MagicModUploadImageService$getUploadedImageFileHandle$result$1(Bitmap bitmap, FbUserSession fbUserSession, BTR btr, MagicModUploadImageService magicModUploadImageService, InterfaceC09350Kg interfaceC09350Kg) {
        super(1, interfaceC09350Kg);
        this.this$0 = magicModUploadImageService;
        this.$fbUserSession = fbUserSession;
        this.$image = btr;
        this.$bitmap = bitmap;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(InterfaceC09350Kg interfaceC09350Kg) {
        MagicModUploadImageService magicModUploadImageService = this.this$0;
        return new MagicModUploadImageService$getUploadedImageFileHandle$result$1(this.$bitmap, this.$fbUserSession, this.$image, magicModUploadImageService, interfaceC09350Kg);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((MagicModUploadImageService$getUploadedImageFileHandle$result$1) create((InterfaceC09350Kg) obj)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
            return obj;
        }
        C0AX.A01(obj);
        MagicModUploadImageService magicModUploadImageService = this.this$0;
        FbUserSession fbUserSession = this.$fbUserSession;
        String str = this.$image.A01;
        Bitmap bitmap = this.$bitmap;
        this.label = 1;
        Object objA00 = MagicModUploadImageService.A00(bitmap, fbUserSession, magicModUploadImageService, str, this);
        return objA00 == c0ay ? c0ay : objA00;
    }
}
