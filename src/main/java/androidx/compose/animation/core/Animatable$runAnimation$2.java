package androidx.compose.animation.core;

import androidx.compose.runtime.MutableState;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC57330SlU;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0BN;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C0RG;
import p000X.C57242SjU;
import p000X.C58620TZt;
import p000X.C59828TyK;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC60150UAu;
import p000X.THY;
import p000X.TLL;
import p000X.TYT;
import redex.C$StoreFenceHelper;

@DebugMetadata(m488c = "androidx.compose.animation.core.Animatable$runAnimation$2", m489f = "Animatable.kt", i = {0, 0}, m490l = {308}, m491m = "invokeSuspend", n = {"endState", "clampingNeeded"}, s = {"L$0", "L$1"})
/* loaded from: classes11.dex */
public final class Animatable$runAnimation$2 extends C0NU implements Function1 {
    public final /* synthetic */ InterfaceC60150UAu $animation;
    public final /* synthetic */ Function1 $block;
    public final /* synthetic */ Object $initialVelocity;
    public final /* synthetic */ long $startTime;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ TLL this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Animatable$runAnimation$2(TLL tll, InterfaceC60150UAu interfaceC60150UAu, Object obj, InterfaceC09350Kg interfaceC09350Kg, Function1 function1, long j) {
        super(1, interfaceC09350Kg);
        this.this$0 = tll;
        this.$initialVelocity = obj;
        this.$animation = interfaceC60150UAu;
        this.$startTime = j;
        this.$block = function1;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(InterfaceC09350Kg interfaceC09350Kg) {
        TLL tll = this.this$0;
        Object obj = this.$initialVelocity;
        return new Animatable$runAnimation$2(tll, this.$animation, obj, interfaceC09350Kg, this.$block, this.$startTime);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((Animatable$runAnimation$2) create((InterfaceC09350Kg) obj)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C58620TZt c58620TZt;
        C0BN c0bn;
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        try {
            if (i == 0) {
                C0AX.A01(obj);
                TLL tll = this.this$0;
                tll.A02.A02 = (AbstractC57330SlU) ((TYT) tll.A06).A01.invoke(this.$initialVelocity);
                this.this$0.A08.D60(this.$animation.BI2());
                MutableState.A01(this.this$0.A07, true);
                C58620TZt c58620TZt2 = this.this$0.A02;
                c58620TZt = new C58620TZt(THY.A00(c58620TZt2.A02), c58620TZt2.A04, c58620TZt2.A05.getValue(), c58620TZt2.A01, Long.MIN_VALUE, c58620TZt2.A03);
                c0bn = new C0BN();
                InterfaceC60150UAu interfaceC60150UAu = this.$animation;
                long j = this.$startTime;
                C59828TyK c59828TyK = new C59828TyK(0, c0bn, this.$block, c58620TZt, this.this$0);
                this.L$0 = c58620TZt;
                this.L$1 = c0bn;
                this.label = 1;
                if (SuspendAnimationKt.A01(interfaceC60150UAu, c58620TZt, this, c59828TyK, j) == c0ay) {
                    return c0ay;
                }
            } else {
                if (i != 1) {
                    throw AnonymousClass001.A0N();
                }
                c0bn = (C0BN) this.L$1;
                c58620TZt = (C58620TZt) this.L$0;
                C0AX.A01(obj);
            }
            Integer num = c0bn.element ? C0RG.A00 : C0RG.A01;
            TLL tll2 = this.this$0;
            C58620TZt c58620TZt3 = tll2.A02;
            c58620TZt3.A02.A03();
            c58620TZt3.A01 = Long.MIN_VALUE;
            MutableState.A01(tll2.A07, false);
            C57242SjU c57242SjU = new C57242SjU();
            c57242SjU.A00 = c58620TZt;
            c57242SjU.A01 = num;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c57242SjU;
        } catch (CancellationException e) {
            TLL tll3 = this.this$0;
            C58620TZt c58620TZt4 = tll3.A02;
            c58620TZt4.A02.A03();
            c58620TZt4.A01 = Long.MIN_VALUE;
            MutableState.A01(tll3.A07, false);
            throw e;
        }
    }
}
