package com.meta.metaai.aistudio.immersivethread.prefetch;

import java.net.URL;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0Es;
import p000X.C0NU;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.meta.metaai.aistudio.immersivethread.prefetch.ImmersiveMediaPrefetcher$downloadMediaToCache$3", m489f = "ImmersiveMediaPrefetcher.kt", i = {}, m490l = {}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class ImmersiveMediaPrefetcher$downloadMediaToCache$3 extends C0NU implements Function2 {
    public final /* synthetic */ String $url;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImmersiveMediaPrefetcher$downloadMediaToCache$3(String str, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.$url = str;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        return new ImmersiveMediaPrefetcher$downloadMediaToCache$3(this.$url, interfaceC09350Kg);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return new ImmersiveMediaPrefetcher$downloadMediaToCache$3(this.$url, (InterfaceC09350Kg) obj2).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        return new URL(this.$url).openStream();
    }
}
