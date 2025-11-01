package com.facebook.messaging.aibot.voice.repository;

import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function3;
import p000X.AnonymousClass001;
import p000X.C0AK;
import p000X.C0AX;
import p000X.C0Es;
import p000X.C0NU;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.messaging.aibot.voice.repository.MetaAiVoiceSessionStatusRepository$shouldShowVoiceStatusBarFlow$1", m489f = "MetaAiVoiceSessionStatusRepository.kt", i = {}, m490l = {}, m491m = "invokeSuspend", n = {}, s = {})
/* renamed from: com.facebook.messaging.aibot.voice.repository.MetaAiVoiceSessionStatusRepository$shouldShowVoiceStatusBarFlow$1 */
/* loaded from: classes2.dex */
public final class C0124xbb2f25f1 extends C0NU implements Function3 {
    public /* synthetic */ boolean Z$0;
    public /* synthetic */ boolean Z$1;
    public int label;

    public C0124xbb2f25f1(InterfaceC09350Kg interfaceC09350Kg) {
        super(3, interfaceC09350Kg);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        C0124xbb2f25f1 c0124xbb2f25f1 = new C0124xbb2f25f1((InterfaceC09350Kg) obj3);
        c0124xbb2f25f1.Z$0 = zBooleanValue;
        c0124xbb2f25f1.Z$1 = zBooleanValue2;
        return c0124xbb2f25f1.invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0014  */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        boolean z;
        if (this.label != 0) {
            throw AnonymousClass001.A0N();
        }
        if (obj instanceof C0AK) {
            C0AX.A01(obj);
        }
        boolean z2 = this.Z$0;
        boolean z3 = this.Z$1;
        if (!z2) {
            z = z3;
        }
        return Boolean.valueOf(z);
    }
}
