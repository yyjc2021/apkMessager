package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC42681u7;
import p000X.AnonymousClass001;
import p000X.C03G;
import p000X.C0AK;
import p000X.C0AV;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C24750yX;
import p000X.C42811uK;
import p000X.C48M;
import p000X.C4D0;
import p000X.C61742r3;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC880948m;
import p000X.InterfaceC89104Dm;

@DebugMetadata(m488c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1", m489f = "RepeatOnLifecycle.kt", i = {0, 0}, m490l = {161}, m491m = "invokeSuspend", n = {"launchedJob", "observer"}, s = {"L$0", "L$1"})
/* loaded from: classes2.dex */
public final class RepeatOnLifecycleKt$repeatOnLifecycle$3$1 extends C0NU implements Function2 {
    public final /* synthetic */ C4D0 $$this$coroutineScope;
    public final /* synthetic */ Function2 $block;
    public final /* synthetic */ Lifecycle.State $state;
    public final /* synthetic */ Lifecycle $this_repeatOnLifecycle;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RepeatOnLifecycleKt$repeatOnLifecycle$3$1(Lifecycle lifecycle, Lifecycle.State state, C4D0 c4d0, Function2 function2, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.$this_repeatOnLifecycle = lifecycle;
        this.$state = state;
        this.$$this$coroutineScope = c4d0;
        this.$block = function2;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        return new RepeatOnLifecycleKt$repeatOnLifecycle$3$1(this.$this_repeatOnLifecycle, this.$state, this.$$this$coroutineScope, this.$block, interfaceC09350Kg);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((RepeatOnLifecycleKt$repeatOnLifecycle$3$1) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x00a0: IGET (r1 I:java.lang.Object) = (r2 I:X.03G) X.03G.element java.lang.Object, block:B:81:0x00a0 */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0096: IGET (r1 I:java.lang.Object) = (r8 I:X.03G) X.03G.element java.lang.Object, block:B:78:0x0096 */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.03G] */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.03G] */
    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        ?? r8;
        ?? r2;
        C03G c03g;
        C03G c03g2;
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        try {
            if (i == 0) {
                if (obj instanceof C0AK) {
                    C0AX.A01(obj);
                }
                if (this.$this_repeatOnLifecycle.getCurrentState() != Lifecycle.State.DESTROYED) {
                    c03g = new C03G();
                    c03g2 = new C03G();
                    Lifecycle.State state = this.$state;
                    Lifecycle lifecycle = this.$this_repeatOnLifecycle;
                    C4D0 c4d0 = this.$$this$coroutineScope;
                    Function2 function2 = this.$block;
                    this.L$0 = c03g;
                    this.L$1 = c03g2;
                    this.L$2 = state;
                    this.L$3 = lifecycle;
                    this.L$4 = c4d0;
                    this.L$5 = function2;
                    this.label = 1;
                    String str = C42811uK.__redex_internal_original_name;
                    C42811uK c42811uK = new C42811uK(1, C0AV.A02(this));
                    c42811uK.A0G();
                    Lifecycle.Event.Companion companion = Lifecycle.Event.Companion;
                    C24750yX.A0G(state, 0);
                    int iOrdinal = state.ordinal();
                    RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1 repeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1 = new LifecycleEventObserver() { // from class: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1
                        public final /* synthetic */ C4D0 $$this$coroutineScope;
                        public final /* synthetic */ Function2 $block;
                        public final /* synthetic */ Lifecycle.Event $cancelWorkEvent;
                        public final /* synthetic */ InterfaceC89104Dm $cont;
                        public final /* synthetic */ C03G $launchedJob;
                        public final /* synthetic */ C48M $mutex;

                        public RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1(C03G c03g3, C4D0 c4d02, Lifecycle.Event event, InterfaceC89104Dm c42811uK2, C48M c48m, Function2 function22) {
                            c03g = c03g3;
                            c4d0 = c4d02;
                            event = event;
                            interfaceC89104Dm = c42811uK2;
                            c48m = c48m;
                            function2 = function22;
                        }

                        @Override // androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                            C24750yX.A0G(event, 1);
                            if (event == event) {
                                c03g.element = AbstractC42681u7.A02(null, null, new C61742r3(c48m, function2, null, 0), c4d0, 3);
                                return;
                            }
                            if (event == event) {
                                InterfaceC880948m interfaceC880948m = (InterfaceC880948m) c03g.element;
                                if (interfaceC880948m != null) {
                                    interfaceC880948m.ADv(null);
                                }
                                c03g.element = null;
                            }
                            if (event == Lifecycle.Event.ON_DESTROY) {
                                interfaceC89104Dm.resumeWith(C0Es.A00);
                            }
                        }
                    };
                    c03g2.element = repeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1;
                    lifecycle.addObserver(repeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1);
                    if (c42811uK2.A0F() == c0ay) {
                        return c0ay;
                    }
                }
                return C0Es.A00;
            }
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            c03g2 = (C03G) this.L$1;
            c03g3 = (C03G) this.L$0;
            if (obj instanceof C0AK) {
                C0AX.A01(obj);
            }
            InterfaceC880948m interfaceC880948m = (InterfaceC880948m) c03g3.element;
            if (interfaceC880948m != null) {
                interfaceC880948m.ADv(null);
            }
            LifecycleObserver lifecycleObserver = (LifecycleObserver) c03g2.element;
            if (lifecycleObserver != null) {
                this.$this_repeatOnLifecycle.removeObserver(lifecycleObserver);
            }
            return C0Es.A00;
        } catch (Throwable th) {
            InterfaceC880948m interfaceC880948m2 = (InterfaceC880948m) r8.element;
            if (interfaceC880948m2 != null) {
                interfaceC880948m2.ADv(null);
            }
            LifecycleObserver lifecycleObserver2 = (LifecycleObserver) r2.element;
            if (lifecycleObserver2 != null) {
                this.$this_repeatOnLifecycle.removeObserver(lifecycleObserver2);
            }
            throw th;
        }
    }
}
