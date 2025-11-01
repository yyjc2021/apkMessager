package com.facebook.messaging.reels.dal;

import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function3;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C18N;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.messaging.reels.dal.MsysUnreadReelsLoader$startWithCriticalPathAware$criticalPathTask$1$1$1", m489f = "MsysUnreadReelsLoader.kt", i = {}, m490l = {}, m491m = "invokeSuspend", n = {}, s = {})
/* renamed from: com.facebook.messaging.reels.dal.MsysUnreadReelsLoader$startWithCriticalPathAware$criticalPathTask$1$1$1 */
/* loaded from: classes4.dex */
public final class C0173xd59db89b extends C0NU implements Function3 {
    public /* synthetic */ boolean Z$0;
    public /* synthetic */ boolean Z$1;
    public int label;

    public C0173xd59db89b(InterfaceC09350Kg interfaceC09350Kg) {
        super(3, interfaceC09350Kg);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zA1U = AnonymousClass001.A1U(obj);
        boolean zA1U2 = AnonymousClass001.A1U(obj2);
        C0173xd59db89b c0173xd59db89b = new C0173xd59db89b((InterfaceC09350Kg) obj3);
        c0173xd59db89b.Z$0 = zA1U;
        c0173xd59db89b.Z$1 = zA1U2;
        return c0173xd59db89b.invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        return C18N.A17(Boolean.valueOf(this.Z$0), Boolean.valueOf(this.Z$1));
    }
}
