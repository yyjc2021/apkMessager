package com.facebook.xapp.messaging.msys.bindings.coroutines;

import java.util.Set;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function3;
import p000X.AnonymousClass001;
import p000X.C07400Ar;
import p000X.C0AK;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0B1;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C186498q8;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC17470kT;

@DebugMetadata(m488c = "com.facebook.xapp.messaging.msys.bindings.coroutines.MailboxSuspensesKt$storedProcedureChangesFor$$inlined$flatMapLatest$1", m489f = "MailboxSuspenses.kt", i = {}, m490l = {189}, m491m = "invokeSuspend", n = {}, s = {})
/* renamed from: com.facebook.xapp.messaging.msys.bindings.coroutines.MailboxSuspensesKt$storedProcedureChangesFor$$inlined$flatMapLatest$1 */
/* loaded from: classes4.dex */
public final class C0373xf1877f9e extends C0NU implements Function3 {
    public final /* synthetic */ Set $storedProcedureNames$inlined;
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0373xf1877f9e(Set set, InterfaceC09350Kg interfaceC09350Kg) {
        super(3, interfaceC09350Kg);
        this.$storedProcedureNames$inlined = set;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        C0373xf1877f9e c0373xf1877f9e = new C0373xf1877f9e(this.$storedProcedureNames$inlined, (InterfaceC09350Kg) obj3);
        c0373xf1877f9e.L$0 = obj;
        c0373xf1877f9e.L$1 = obj2;
        return c0373xf1877f9e.invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            if (obj instanceof C0AK) {
                C0AX.A01(obj);
            }
            InterfaceC17470kT interfaceC17470kT = (InterfaceC17470kT) this.L$0;
            C07400Ar c07400Ar = new C07400Ar(new C186498q8(this.L$1, this.$storedProcedureNames$inlined, null, 10));
            this.label = 1;
            if (C0B1.A02(this, c07400Ar, interfaceC17470kT) == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        return C0Es.A00;
    }
}
