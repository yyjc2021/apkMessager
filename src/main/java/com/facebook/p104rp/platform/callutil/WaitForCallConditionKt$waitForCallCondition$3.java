package com.facebook.p104rp.platform.callutil;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC165627oS;
import p000X.AbstractC184828mf;
import p000X.AbstractC1927697e;
import p000X.AbstractC43451vZ;
import p000X.AbstractC78323kT;
import p000X.AnonymousClass001;
import p000X.C03G;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C17700kr;
import p000X.C184838mg;
import p000X.C80113nm;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.rp.platform.callutil.WaitForCallConditionKt$waitForCallCondition$3", m489f = "WaitForCallCondition.kt", i = {}, m490l = {122}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class WaitForCallConditionKt$waitForCallCondition$3 extends C0NU implements Function2 {
    public final /* synthetic */ Function1 $condition;
    public final /* synthetic */ String $localCallId;
    public final /* synthetic */ AtomicReference $resultValue;
    public final /* synthetic */ Function1 $run;
    public final /* synthetic */ C80113nm $store;
    public final /* synthetic */ C03G $storeSubscription;
    public final /* synthetic */ C03G $timeoutJob;
    public final /* synthetic */ long $timeoutMs;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WaitForCallConditionKt$waitForCallCondition$3(C80113nm c80113nm, String str, AtomicReference atomicReference, InterfaceC09350Kg interfaceC09350Kg, Function1 function1, Function1 function12, C03G c03g, C03G c03g2, long j) {
        super(2, interfaceC09350Kg);
        this.$timeoutMs = j;
        this.$condition = function1;
        this.$store = c80113nm;
        this.$localCallId = str;
        this.$resultValue = atomicReference;
        this.$timeoutJob = c03g;
        this.$storeSubscription = c03g2;
        this.$run = function12;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        long j = this.$timeoutMs;
        Function1 function1 = this.$condition;
        return new WaitForCallConditionKt$waitForCallCondition$3(this.$store, this.$localCallId, this.$resultValue, interfaceC09350Kg, function1, this.$run, this.$timeoutJob, this.$storeSubscription, j);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((WaitForCallConditionKt$waitForCallCondition$3) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        AtomicReference atomicReference;
        C03G c03g;
        C03G c03g2;
        Function1 function1;
        AbstractC1927697e c184838mg;
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(obj);
            long j = this.$timeoutMs;
            this.label = 1;
            if (AbstractC43451vZ.A01(this, j) == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        if (AbstractC165627oS.A1Z(this.$store.AqB().invoke(), this.$condition)) {
            AbstractC78323kT.A01("wait_for_call_condition_timeout_but_condition_passed", this.$localCallId, null, C17700kr.A00, null, true);
            atomicReference = this.$resultValue;
            c03g = this.$timeoutJob;
            c03g2 = this.$storeSubscription;
            function1 = this.$run;
            c184838mg = new C184838mg(this.$store);
        } else {
            atomicReference = this.$resultValue;
            c03g = this.$timeoutJob;
            c03g2 = this.$storeSubscription;
            function1 = this.$run;
            c184838mg = new AbstractC1927697e() { // from class: X.9Ts
                {
                    C18M.A00(309);
                }
            };
        }
        AbstractC184828mf.A01(c184838mg, atomicReference, function1, c03g, c03g2);
        return C0Es.A00;
    }
}
