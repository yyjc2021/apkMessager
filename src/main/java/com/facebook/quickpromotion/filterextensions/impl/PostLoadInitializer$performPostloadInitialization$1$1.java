package com.facebook.quickpromotion.filterextensions.impl;

import com.facebook.common.dextricks.StringTreeSet;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AnonymousClass001;
import p000X.C0AK;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C5U2;
import p000X.C8q5;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC880948m;

@DebugMetadata(m488c = "com.facebook.quickpromotion.filterextensions.impl.PostLoadInitializer$performPostloadInitialization$1$1", m489f = "PostLoadInitializer.kt", i = {}, m490l = {StringTreeSet.PAYLOAD_MASK}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class PostLoadInitializer$performPostloadInitialization$1$1 extends C0NU implements Function2 {
    public final /* synthetic */ InterfaceC880948m $job;
    public final /* synthetic */ long $timeOutInMs;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PostLoadInitializer$performPostloadInitialization$1$1(InterfaceC09350Kg interfaceC09350Kg, InterfaceC880948m interfaceC880948m, long j) {
        super(2, interfaceC09350Kg);
        this.$timeOutInMs = j;
        this.$job = interfaceC880948m;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        return new PostLoadInitializer$performPostloadInitialization$1$1(interfaceC09350Kg, this.$job, this.$timeOutInMs);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((PostLoadInitializer$performPostloadInitialization$1$1) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            if (obj instanceof C0AK) {
                C0AX.A01(obj);
            }
            long j = this.$timeOutInMs;
            C8q5 c8q5 = new C8q5(this.$job, null, 17);
            this.label = 1;
            if (C5U2.A00(this, c8q5, j) == c0ay) {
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
