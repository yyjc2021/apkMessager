package com.facebook.messaging.aibot.voice.repository;

import kotlin.coroutines.jvm.internal.DebugMetadata;
import p000X.AnonymousClass001;
import p000X.C08S;
import p000X.C0AK;
import p000X.C0AX;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C43021uj;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.messaging.aibot.voice.repository.MetaAiVoiceSessionStatusRepository$shouldShowVoiceStatusBarFlowAfterConnected$1", m489f = "MetaAiVoiceSessionStatusRepository.kt", i = {}, m490l = {}, m491m = "invokeSuspend", n = {}, s = {})
/* renamed from: com.facebook.messaging.aibot.voice.repository.MetaAiVoiceSessionStatusRepository$shouldShowVoiceStatusBarFlowAfterConnected$1 */
/* loaded from: classes2.dex */
public final class C0125x1c4c205e extends C0NU implements C08S {
    public int label;
    public final /* synthetic */ C43021uj this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0125x1c4c205e(C43021uj c43021uj, InterfaceC09350Kg interfaceC09350Kg) {
        super(6, interfaceC09350Kg);
        this.this$0 = c43021uj;
    }

    @Override // p000X.C08S
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        return new C0125x1c4c205e(this.this$0, (InterfaceC09350Kg) obj6).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            throw AnonymousClass001.A0N();
        }
        if (obj instanceof C0AK) {
            C0AX.A01(obj);
        }
        return Boolean.valueOf(this.this$0.A09());
    }
}
