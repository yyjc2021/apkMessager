package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.SuspendAnimationKt;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC066207a;
import p000X.AbstractC22353AkE;
import p000X.AbstractC57330SlU;
import p000X.AbstractC57344Slk;
import p000X.AbstractC57737SuL;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C18N;
import p000X.C23950we;
import p000X.C58591TYo;
import p000X.C58620TZt;
import p000X.C59828TyK;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC60040U5a;
import p000X.InterfaceC60041U5b;
import p000X.InterfaceC60042U5c;
import p000X.TCN;
import p000X.THY;
import p000X.TYD;
import p000X.TYJ;
import p000X.TYS;
import p000X.TYT;
import p000X.TYX;
import p000X.U7M;
import redex.C$StoreFenceHelper;

@DebugMetadata(m488c = "androidx.compose.foundation.gestures.DefaultFlingBehavior$performFling$2", m489f = "Scrollable.kt", i = {0, 0}, m490l = {981}, m491m = "invokeSuspend", n = {"velocityLeft", "animationState"}, s = {"L$0", "L$1"})
/* loaded from: classes11.dex */
public final class DefaultFlingBehavior$performFling$2 extends C0NU implements Function2 {
    public final /* synthetic */ float $initialVelocity;
    public final /* synthetic */ U7M $this_performFling;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ C58591TYo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultFlingBehavior$performFling$2(C58591TYo c58591TYo, U7M u7m, InterfaceC09350Kg interfaceC09350Kg, float f) {
        super(2, interfaceC09350Kg);
        this.$initialVelocity = f;
        this.this$0 = c58591TYo;
        this.$this_performFling = u7m;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        return new DefaultFlingBehavior$performFling$2(this.this$0, this.$this_performFling, interfaceC09350Kg, this.$initialVelocity);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((DefaultFlingBehavior$performFling$2) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Not initialized variable reg: 10, insn: 0x016f: IPUT (r0v5 ?? I:float), (r10 I:X.0we) X.0we.element float, block:B:33:0x015f */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x015f: IGET (r0 I:X.U5c) = (r8 I:X.TZt) X.TZt.A04 X.U5c, block:B:33:0x015f */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.TZt] */
    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        ?? r8;
        C23950we c23950we;
        float f;
        Object obj2 = C0AY.A02;
        int i = this.label;
        try {
        } catch (CancellationException unused) {
            c23950we.element = C18N.A00(((TYT) r8.A04).A00.invoke(r8.A02));
        }
        if (i == 0) {
            C0AX.A01(obj);
            f = this.$initialVelocity;
            if (Math.abs(f) > 1.0f) {
                c23950we = new C23950we();
                c23950we.element = f;
                C23950we c23950we2 = new C23950we();
                C58620TZt c58620TZtA00 = AbstractC57344Slk.A00(f);
                C58591TYo c58591TYo = this.this$0;
                InterfaceC60040U5a interfaceC60040U5a = c58591TYo.A01;
                C59828TyK c59828TyK = new C59828TyK(3, c58591TYo, c23950we, this.$this_performFling, c23950we2);
                this.L$0 = c23950we;
                this.L$1 = c58620TZtA00;
                this.label = 1;
                Object value = c58620TZtA00.A05.getValue();
                AbstractC57330SlU abstractC57330SlU = c58620TZtA00.A02;
                InterfaceC60042U5c interfaceC60042U5c = c58620TZtA00.A04;
                InterfaceC60041U5b interfaceC60041U5b = ((TYJ) interfaceC60040U5a).A00;
                TYX tyx = new TYX();
                tyx.A03 = interfaceC60041U5b;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                TYD tyd = new TYD();
                tyd.A05 = tyx;
                tyd.A04 = interfaceC60042U5c;
                tyd.A06 = value;
                AbstractC57330SlU abstractC57330SlU2 = (AbstractC57330SlU) ((TYT) interfaceC60042U5c).A01.invoke(value);
                tyd.A02 = abstractC57330SlU2;
                tyd.A03 = THY.A00(abstractC57330SlU);
                Function1 function1 = ((TYT) tyd.A04).A00;
                AbstractC57330SlU abstractC57330SlUA01 = tyx.A00;
                if (abstractC57330SlUA01 == null) {
                    abstractC57330SlUA01 = THY.A01(abstractC57330SlU2);
                    tyx.A00 = abstractC57330SlUA01;
                }
                int iA02 = abstractC57330SlUA01.A02();
                for (int i2 = 0; i2 < iA02; i2++) {
                    InterfaceC60041U5b interfaceC60041U5b2 = tyx.A03;
                    float fA01 = abstractC57330SlU2.A01(i2);
                    float fA012 = abstractC57330SlU.A01(i2);
                    double dA00 = TCN.A00(((TYS) interfaceC60041U5b2).A00, fA012);
                    double d = AbstractC57737SuL.A00;
                    abstractC57330SlUA01.A04(i2, fA01 + (((float) (r1.A00 * r1.A01 * Math.exp((d / (d - 1.0d)) * dA00))) * Math.signum(fA012)));
                }
                tyd.A07 = function1.invoke(abstractC57330SlUA01);
                AbstractC57330SlU abstractC57330SlUA012 = tyx.A02;
                if (abstractC57330SlUA012 == null) {
                    abstractC57330SlUA012 = THY.A01(abstractC57330SlU2);
                    tyx.A02 = abstractC57330SlUA012;
                }
                int iA022 = abstractC57330SlUA012.A02();
                long jMax = 0;
                for (int i3 = 0; i3 < iA022; i3++) {
                    jMax = Math.max(jMax, ((long) (Math.exp(TCN.A00(((TYS) tyx.A03).A00, abstractC57330SlU.A01(i3)) / (AbstractC57737SuL.A00 - 1.0d)) * 1000.0d)) * 1000000);
                }
                tyd.A00 = jMax;
                AbstractC57330SlU abstractC57330SlUA00 = THY.A00(tyx.BMw(abstractC57330SlU2, abstractC57330SlU, jMax));
                tyd.A01 = abstractC57330SlUA00;
                int iA023 = abstractC57330SlUA00.A02();
                for (int i4 = 0; i4 < iA023; i4++) {
                    AbstractC57330SlU abstractC57330SlU3 = tyd.A01;
                    abstractC57330SlU3.A04(i4, AbstractC066207a.A01(abstractC57330SlU3.A01(i4), -0.0f, 0.0f));
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                Object objA01 = SuspendAnimationKt.A01(tyd, c58620TZtA00, this, c59828TyK, Long.MIN_VALUE);
                if (objA01 != obj2) {
                    objA01 = C0Es.A00;
                }
                if (objA01 == obj2) {
                    return obj2;
                }
            }
            return new Float(f);
        }
        if (i != 1) {
            throw AnonymousClass001.A0N();
        }
        c23950we = (C23950we) this.L$0;
        C0AX.A01(obj);
        f = c23950we.element;
        return new Float(f);
    }
}
