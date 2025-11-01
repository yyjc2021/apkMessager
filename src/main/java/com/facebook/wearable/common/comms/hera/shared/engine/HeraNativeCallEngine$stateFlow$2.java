package com.facebook.wearable.common.comms.hera.shared.engine;

import com.facebook.wearable.common.comms.rtc.callengine2.callcore.proto.CallCoreState;
import com.meta.wearable.comms.calling.hera.engine.base.EngineState;
import com.meta.wearable.comms.calling.hera.engine.base.EngineSubscriber;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC07350Aj;
import p000X.AbstractC51201Oma;
import p000X.AbstractC85313yE;
import p000X.AnonymousClass001;
import p000X.C07320Ag;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0G6;
import p000X.C0G7;
import p000X.C0KO;
import p000X.C0NU;
import p000X.C0RQ;
import p000X.C0WF;
import p000X.C24750yX;
import p000X.C4D0;
import p000X.C4KY;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC44808L6n;

/* loaded from: classes10.dex */
public final class HeraNativeCallEngine$stateFlow$2 extends C0RQ implements Function0 {
    public final /* synthetic */ HeraNativeCallEngine this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeraNativeCallEngine$stateFlow$2(HeraNativeCallEngine heraNativeCallEngine) {
        super(0);
        this.this$0 = heraNativeCallEngine;
    }

    @Override // kotlin.jvm.functions.Function0
    public final C0WF invoke() {
        C0G7 c0g7A00 = C0G6.A00(new C03061(this.this$0, null));
        C4D0 c4d0 = this.this$0.scope;
        C0KO c0ko = C07320Ag.A01;
        EngineState engineState = EngineState.DEFAULT_INSTANCE;
        C24750yX.A0C(engineState);
        CallCoreState callCoreState = CallCoreState.DEFAULT_INSTANCE;
        C24750yX.A0C(callCoreState);
        return AbstractC07350Aj.A02(AbstractC51201Oma.A01(callCoreState, engineState), c4d0, c0g7A00, c0ko);
    }

    @DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.shared.engine.HeraNativeCallEngine$stateFlow$2$1", m489f = "HeraNativeCallEngine.kt", i = {0}, m490l = {157, 166}, m491m = "invokeSuspend", n = {"$this$callbackFlow"}, s = {"L$0"})
    /* renamed from: com.facebook.wearable.common.comms.hera.shared.engine.HeraNativeCallEngine$stateFlow$2$1 */
    /* loaded from: classes8.dex */
    public final class C03061 extends C0NU implements Function2 {
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ HeraNativeCallEngine this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C03061(HeraNativeCallEngine heraNativeCallEngine, InterfaceC09350Kg interfaceC09350Kg) {
            super(2, interfaceC09350Kg);
            this.this$0 = heraNativeCallEngine;
        }

        @Override // p000X.AbstractC09620Lt
        public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
            C03061 c03061 = new C03061(this.this$0, interfaceC09350Kg);
            c03061.L$0 = obj;
            return c03061;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(C4KY c4ky, InterfaceC09350Kg interfaceC09350Kg) {
            return ((C03061) create(c4ky, interfaceC09350Kg)).invokeSuspend(C0Es.A00);
        }

        @Override // p000X.AbstractC09620Lt
        public final Object invokeSuspend(Object obj) {
            final C4KY c4ky;
            C0AY c0ay = C0AY.A02;
            int i = this.label;
            if (i == 0) {
                C0AX.A01(obj);
                c4ky = (C4KY) this.L$0;
                InterfaceC44808L6n interfaceC44808L6n = this.this$0.waitable;
                this.L$0 = c4ky;
                this.label = 1;
                if (interfaceC44808L6n.DLK(this) == c0ay) {
                    return c0ay;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                c4ky = (C4KY) this.L$0;
                C0AX.A01(obj);
            }
            byte bSubscribe = this.this$0.getEngine().subscribe(new EngineSubscriber() { // from class: com.facebook.wearable.common.comms.hera.shared.engine.HeraNativeCallEngine$stateFlow$2$1$subscriber$1
                @Override // com.meta.wearable.comms.calling.hera.engine.base.EngineSubscriber
                public void onStateUpdate(EngineState engineState, EngineState engineState2) {
                    C24750yX.A0G(engineState2, 1);
                    c4ky.DGA(engineState2);
                }
            });
            c4ky.DGA(this.this$0.getEngine().getStateBlocking());
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, bSubscribe);
            this.L$0 = null;
            this.label = 2;
            if (AbstractC85313yE.A00(this, anonymousClass1, c4ky) == c0ay) {
                return c0ay;
            }
            return C0Es.A00;
        }

        /* renamed from: com.facebook.wearable.common.comms.hera.shared.engine.HeraNativeCallEngine$stateFlow$2$1$1, reason: invalid class name */
        public final class AnonymousClass1 extends C0RQ implements Function0 {
            public final /* synthetic */ byte $token;
            public final /* synthetic */ HeraNativeCallEngine this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(HeraNativeCallEngine heraNativeCallEngine, byte b) {
                super(0);
                this.this$0 = heraNativeCallEngine;
                this.$token = b;
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m580invoke() {
                this.this$0.getEngine().unsubscribe(this.$token);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m580invoke();
                return C0Es.A00;
            }
        }
    }
}
