package com.instagram.direct.modularsync.retry;

import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC22353AkE;
import p000X.AbstractC40252J6p;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C29067Dmc;
import p000X.C4D0;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC44158Ks2;
import p000X.InterfaceC44159Ks3;
import p000X.JGH;
import p000X.JQx;

@DebugMetadata(m488c = "com.instagram.direct.modularsync.retry.MDCoreRetryManager$attemptRequestBlocking$1$1", m489f = "MDCoreRetryManager.kt", i = {}, m490l = {174}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class MDCoreRetryManager$attemptRequestBlocking$1$1 extends C0NU implements Function2 {
    public final /* synthetic */ int $attemptCount;
    public final /* synthetic */ JQx $controller;
    public final /* synthetic */ Function1 $onFailure;
    public final /* synthetic */ Function1 $onSuccess;
    public final /* synthetic */ AbstractC40252J6p $overridePolicy;
    public final /* synthetic */ AbstractC40252J6p $policy;
    public final /* synthetic */ InterfaceC44158Ks2 $policySelector;
    public final /* synthetic */ InterfaceC44159Ks3 $request;
    public final /* synthetic */ Boolean $retryEnabled;
    public final /* synthetic */ C4D0 $scope;

    /* renamed from: $t */
    public final /* synthetic */ Throwable f3844$t;
    public int label;

    @DebugMetadata(m488c = "com.instagram.direct.modularsync.retry.MDCoreRetryManager$attemptRequestBlocking$1$1$1", m489f = "MDCoreRetryManager.kt", i = {}, m490l = {}, m491m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.instagram.direct.modularsync.retry.MDCoreRetryManager$attemptRequestBlocking$1$1$1 */
    public final class C04221 extends C0NU implements Function2 {
        public final /* synthetic */ int $attemptCount;
        public final /* synthetic */ JQx $controller;
        public final /* synthetic */ Function1 $onFailure;
        public final /* synthetic */ Function1 $onSuccess;
        public final /* synthetic */ AbstractC40252J6p $overridePolicy;
        public final /* synthetic */ InterfaceC44158Ks2 $policySelector;
        public final /* synthetic */ InterfaceC44159Ks3 $request;
        public final /* synthetic */ Boolean $retryEnabled;
        public final /* synthetic */ C4D0 $scope;
        public /* synthetic */ boolean Z$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C04221(JQx jQx, AbstractC40252J6p abstractC40252J6p, InterfaceC44158Ks2 interfaceC44158Ks2, InterfaceC44159Ks3 interfaceC44159Ks3, Boolean bool, InterfaceC09350Kg interfaceC09350Kg, Function1 function1, Function1 function12, C4D0 c4d0, int i) {
            super(2, interfaceC09350Kg);
            this.$attemptCount = i;
            this.$request = interfaceC44159Ks3;
            this.$scope = c4d0;
            this.$controller = jQx;
            this.$overridePolicy = abstractC40252J6p;
            this.$policySelector = interfaceC44158Ks2;
            this.$retryEnabled = bool;
            this.$onSuccess = function1;
            this.$onFailure = function12;
        }

        @Override // p000X.AbstractC09620Lt
        public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
            int i = this.$attemptCount;
            C04221 c04221 = new C04221(this.$controller, this.$overridePolicy, this.$policySelector, this.$request, this.$retryEnabled, interfaceC09350Kg, this.$onSuccess, this.$onFailure, this.$scope, i);
            c04221.Z$0 = AnonymousClass001.A1U(obj);
            return c04221;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return ((C04221) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
        }

        @Override // p000X.AbstractC09620Lt
        public final Object invokeSuspend(Object obj) {
            if (this.label != 0) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
            JGH.A00(this.$controller, this.$overridePolicy, this.$policySelector, this.$request, this.$retryEnabled, this.$onSuccess, this.$onFailure, this.$scope, this.Z$0 ? 1 : this.$attemptCount + 1);
            return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MDCoreRetryManager$attemptRequestBlocking$1$1(JQx jQx, AbstractC40252J6p abstractC40252J6p, AbstractC40252J6p abstractC40252J6p2, InterfaceC44158Ks2 interfaceC44158Ks2, InterfaceC44159Ks3 interfaceC44159Ks3, Boolean bool, Throwable th, InterfaceC09350Kg interfaceC09350Kg, Function1 function1, Function1 function12, C4D0 c4d0, int i) {
        super(2, interfaceC09350Kg);
        this.$policy = abstractC40252J6p;
        this.$controller = jQx;
        this.f3844$t = th;
        this.$attemptCount = i;
        this.$onFailure = function1;
        this.$request = interfaceC44159Ks3;
        this.$scope = c4d0;
        this.$overridePolicy = abstractC40252J6p2;
        this.$policySelector = interfaceC44158Ks2;
        this.$retryEnabled = bool;
        this.$onSuccess = function12;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        AbstractC40252J6p abstractC40252J6p = this.$policy;
        JQx jQx = this.$controller;
        Throwable th = this.f3844$t;
        int i = this.$attemptCount;
        Function1 function1 = this.$onFailure;
        return new MDCoreRetryManager$attemptRequestBlocking$1$1(jQx, abstractC40252J6p, this.$overridePolicy, this.$policySelector, this.$request, this.$retryEnabled, th, interfaceC09350Kg, function1, this.$onSuccess, this.$scope, i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((MDCoreRetryManager$attemptRequestBlocking$1$1) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(obj);
            AbstractC40252J6p abstractC40252J6p = this.$policy;
            JQx jQx = this.$controller;
            Throwable th = this.f3844$t;
            int i2 = this.$attemptCount;
            C04221 c04221 = new C04221(jQx, this.$overridePolicy, this.$policySelector, this.$request, this.$retryEnabled, null, this.$onSuccess, this.$onFailure, this.$scope, i2);
            C29067Dmc c29067Dmc = new C29067Dmc(this.$onFailure, 10);
            this.label = 1;
            if (abstractC40252J6p.A00(jQx, th, this, c04221, c29067Dmc, i2) == c0ay) {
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
