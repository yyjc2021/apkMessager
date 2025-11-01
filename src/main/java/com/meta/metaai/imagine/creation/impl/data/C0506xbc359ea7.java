package com.meta.metaai.imagine.creation.impl.data;

import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC22353AkE;
import p000X.AbstractC42831uN;
import p000X.AnonymousClass001;
import p000X.C03R;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C18N;
import p000X.C39566IrG;
import p000X.C40957JZm;
import p000X.C4KY;
import p000X.ComponentCallbacks2C42073Jv0;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository$generateImagesForRequests$1$1$1$1", m489f = "ImagineGenerationImageRepository.kt", i = {}, m490l = {434, 441, 451}, m491m = "invokeSuspend", n = {}, s = {})
/* renamed from: com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository$generateImagesForRequests$1$1$1$1 */
/* loaded from: classes8.dex */
public final class C0506xbc359ea7 extends C0NU implements Function2 {
    public final /* synthetic */ C4KY $$this$channelFlow;
    public final /* synthetic */ int $index;
    public final /* synthetic */ String $promptSubmissionEventId;
    public final /* synthetic */ C40957JZm $request;
    public final /* synthetic */ boolean $shouldCacheResponse;
    public int label;
    public final /* synthetic */ ImagineGenerationImageRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0506xbc359ea7(ImagineGenerationImageRepository imagineGenerationImageRepository, C40957JZm c40957JZm, String str, InterfaceC09350Kg interfaceC09350Kg, C4KY c4ky, int i, boolean z) {
        super(2, interfaceC09350Kg);
        this.this$0 = imagineGenerationImageRepository;
        this.$request = c40957JZm;
        this.$$this$channelFlow = c4ky;
        this.$shouldCacheResponse = z;
        this.$promptSubmissionEventId = str;
        this.$index = i;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        return new C0506xbc359ea7(this.this$0, this.$request, this.$promptSubmissionEventId, interfaceC09350Kg, this.$$this$channelFlow, this.$index, this.$shouldCacheResponse);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C0506xbc359ea7) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0035 A[RETURN] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C4KY c4ky;
        C03R c03rA17;
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    C0AX.A01(obj);
                } else if (i != 3) {
                    throw AnonymousClass001.A0N();
                }
            }
            C0AX.A01(obj);
            return C0Es.A00;
        }
        C0AX.A01(obj);
        ComponentCallbacks2C42073Jv0 componentCallbacks2C42073Jv0 = this.this$0.A05;
        Object obj2 = componentCallbacks2C42073Jv0.A00.get(this.$request);
        if (obj2 != null) {
            c4ky = this.$$this$channelFlow;
            c03rA17 = C18N.A17(this.$request, obj2);
            this.label = 1;
            if (c4ky.Cuo(c03rA17, this) == c0ay) {
                return c0ay;
            }
            return C0Es.A00;
        }
        if (this.$shouldCacheResponse) {
            ComponentCallbacks2C42073Jv0 componentCallbacks2C42073Jv02 = this.this$0.A05;
            componentCallbacks2C42073Jv02.A00.put(this.$request, C39566IrG.A00);
        }
        ImagineGenerationImageRepository imagineGenerationImageRepository = this.this$0;
        C40957JZm c40957JZm = this.$request;
        String str = this.$promptSubmissionEventId;
        boolean z = c40957JZm.A06;
        boolean zA1P = AnonymousClass001.A1P(this.$index, 1);
        boolean z2 = c40957JZm.A05;
        this.label = 2;
        obj = AbstractC42831uN.A00(this, new ImagineGenerationImageRepository$generateSingleImage$2(imagineGenerationImageRepository, c40957JZm, str, null, zA1P, z, z2));
        if (obj == c0ay) {
            return c0ay;
        }
        if (this.$shouldCacheResponse) {
            ComponentCallbacks2C42073Jv0 componentCallbacks2C42073Jv03 = this.this$0.A05;
            componentCallbacks2C42073Jv03.A00.put(this.$request, obj);
        }
        c4ky = this.$$this$channelFlow;
        c03rA17 = C18N.A17(this.$request, obj);
        this.label = 3;
        if (c4ky.Cuo(c03rA17, this) == c0ay) {
        }
        return C0Es.A00;
    }
}
