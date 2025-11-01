package com.facebook.xapp.messaging.msys.bindings.coroutines;

import com.facebook.msys.mca.MailboxObservable;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC85313yE;
import p000X.AnonymousClass001;
import p000X.C0AK;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C187438rn;
import p000X.C187678sK;
import p000X.C4KY;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.xapp.messaging.msys.bindings.coroutines.MailboxObserverKotlinFlowKt$mailboxKotlinFlowOf$2", m489f = "MailboxObserverKotlinFlow.kt", i = {}, m490l = {36}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class MailboxObserverKotlinFlowKt$mailboxKotlinFlowOf$2 extends C0NU implements Function2 {
    public final /* synthetic */ Function0 $mailboxObserverFactory;
    public final /* synthetic */ Function1 $mapper;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MailboxObserverKotlinFlowKt$mailboxKotlinFlowOf$2(InterfaceC09350Kg interfaceC09350Kg, Function0 function0, Function1 function1) {
        super(2, interfaceC09350Kg);
        this.$mailboxObserverFactory = function0;
        this.$mapper = function1;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        MailboxObserverKotlinFlowKt$mailboxKotlinFlowOf$2 mailboxObserverKotlinFlowKt$mailboxKotlinFlowOf$2 = new MailboxObserverKotlinFlowKt$mailboxKotlinFlowOf$2(interfaceC09350Kg, this.$mailboxObserverFactory, this.$mapper);
        mailboxObserverKotlinFlowKt$mailboxKotlinFlowOf$2.L$0 = obj;
        return mailboxObserverKotlinFlowKt$mailboxKotlinFlowOf$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((MailboxObserverKotlinFlowKt$mailboxKotlinFlowOf$2) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            if (obj instanceof C0AK) {
                C0AX.A01(obj);
            }
            C4KY c4ky = (C4KY) this.L$0;
            C187678sK c187678sK = new C187678sK(c4ky, this.$mapper, 26);
            C187438rn c187438rn = new C187438rn(41, c187678sK, ((MailboxObservable) this.$mailboxObserverFactory.invoke()).addResultCallback(c187678sK));
            this.label = 1;
            if (AbstractC85313yE.A00(this, c187438rn, c4ky) == c0ay) {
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
