package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import com.facebook.media.attachment.Kaleidoscope;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC22353AkE;
import p000X.AnonymousClass001;
import p000X.C0AK;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0G6;
import p000X.C0NU;
import p000X.C24750yX;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC17500kW;
import p000X.InterfaceC89424Fb;
import p000X.L74;

/* loaded from: classes4.dex */
public abstract class FlowExtKt {

    @DebugMetadata(m488c = "androidx.lifecycle.FlowExtKt$flowWithLifecycle$1", m489f = "FlowExt.kt", i = {0}, m490l = {Kaleidoscope.DANGEROUS_THREAT_SCORE}, m491m = "invokeSuspend", n = {"$this$callbackFlow"}, s = {"L$0"})
    /* renamed from: androidx.lifecycle.FlowExtKt$flowWithLifecycle$1 */
    /* loaded from: classes6.dex */
    public final class C00591 extends C0NU implements Function2 {
        public final /* synthetic */ Lifecycle $lifecycle;
        public final /* synthetic */ Lifecycle.State $minActiveState;
        public final /* synthetic */ InterfaceC17500kW $this_flowWithLifecycle;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00591(Lifecycle lifecycle, Lifecycle.State state, InterfaceC17500kW interfaceC17500kW, InterfaceC09350Kg interfaceC09350Kg) {
            super(2, interfaceC09350Kg);
            this.$lifecycle = lifecycle;
            this.$minActiveState = state;
            this.$this_flowWithLifecycle = interfaceC17500kW;
        }

        @Override // p000X.AbstractC09620Lt
        public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
            C00591 c00591 = new C00591(this.$lifecycle, this.$minActiveState, this.$this_flowWithLifecycle, interfaceC09350Kg);
            c00591.L$0 = obj;
            return c00591;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return ((C00591) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
        }

        @Override // p000X.AbstractC09620Lt
        public final Object invokeSuspend(Object obj) {
            InterfaceC89424Fb interfaceC89424Fb;
            C0AY c0ay = C0AY.A02;
            int i = this.label;
            if (i == 0) {
                if (obj instanceof C0AK) {
                    C0AX.A01(obj);
                }
                interfaceC89424Fb = (InterfaceC89424Fb) this.L$0;
                Lifecycle lifecycle = this.$lifecycle;
                Lifecycle.State state = this.$minActiveState;
                L74 l74 = new L74(this.$this_flowWithLifecycle, interfaceC89424Fb, null, 18);
                this.L$0 = interfaceC89424Fb;
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state, l74, this) == c0ay) {
                    return c0ay;
                }
            } else {
                if (i != 1) {
                    throw AnonymousClass001.A0N();
                }
                interfaceC89424Fb = (InterfaceC89424Fb) this.L$0;
                C0AX.A01(obj);
            }
            interfaceC89424Fb.AGG(null);
            return C0Es.A00;
        }
    }

    public static final InterfaceC17500kW flowWithLifecycle(InterfaceC17500kW interfaceC17500kW, Lifecycle lifecycle, Lifecycle.State state) {
        C24750yX.A0G(lifecycle, 1);
        C24750yX.A0G(state, 2);
        return C0G6.A00(new C00591(lifecycle, state, interfaceC17500kW, null));
    }
}
