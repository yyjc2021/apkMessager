package androidx.compose.foundation.gestures;

import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22353AkE;
import p000X.AnonymousClass001;
import p000X.C03G;
import p000X.C09670Ly;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0BN;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C23950we;
import p000X.C57333SlX;
import p000X.C58620TZt;
import p000X.C59829TyL;
import p000X.InterfaceC09350Kg;
import p000X.S40;
import p000X.T9I;
import p000X.TYM;
import p000X.U7K;

@DebugMetadata(m488c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic$dispatchMouseWheelScroll$3", m489f = "MouseWheelScrollable.kt", i = {0, 0, 1, 1, 1, 2, 2}, m490l = {253, 266, 283}, m491m = "invokeSuspend", n = {"$this$userScroll", "requiredAnimation", "$this$userScroll", "requiredAnimation", "durationMillis", "$this$userScroll", "requiredAnimation"}, s = {"L$0", "L$1", "L$0", "L$1", "I$0", "L$0", "L$1"})
/* loaded from: classes11.dex */
public final class MouseWheelScrollingLogic$dispatchMouseWheelScroll$3 extends C0NU implements Function2 {
    public final /* synthetic */ C03G $animationState;
    public final /* synthetic */ float $speed;
    public final /* synthetic */ C03G $targetScrollDelta;
    public final /* synthetic */ C23950we $targetValue;
    public final /* synthetic */ ScrollingLogic $this_dispatchMouseWheelScroll;
    public final /* synthetic */ float $threshold;
    public int I$0;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ MouseWheelScrollingLogic this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MouseWheelScrollingLogic$dispatchMouseWheelScroll$3(MouseWheelScrollingLogic mouseWheelScrollingLogic, ScrollingLogic scrollingLogic, InterfaceC09350Kg interfaceC09350Kg, C23950we c23950we, C03G c03g, C03G c03g2, float f, float f2) {
        super(2, interfaceC09350Kg);
        this.$targetValue = c23950we;
        this.$animationState = c03g;
        this.$targetScrollDelta = c03g2;
        this.$threshold = f;
        this.this$0 = mouseWheelScrollingLogic;
        this.$speed = f2;
        this.$this_dispatchMouseWheelScroll = scrollingLogic;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C23950we c23950we = this.$targetValue;
        C03G c03g = this.$animationState;
        C03G c03g2 = this.$targetScrollDelta;
        float f = this.$threshold;
        MouseWheelScrollingLogic$dispatchMouseWheelScroll$3 mouseWheelScrollingLogic$dispatchMouseWheelScroll$3 = new MouseWheelScrollingLogic$dispatchMouseWheelScroll$3(this.this$0, this.$this_dispatchMouseWheelScroll, interfaceC09350Kg, c23950we, c03g, c03g2, f, this.$speed);
        mouseWheelScrollingLogic$dispatchMouseWheelScroll$3.L$0 = obj;
        return mouseWheelScrollingLogic$dispatchMouseWheelScroll$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((MouseWheelScrollingLogic$dispatchMouseWheelScroll$3) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x013c, code lost:
    
        if (androidx.compose.animation.core.SuspendAnimationKt.A01(new p000X.TYE(r1, r10.A02, r10.A04, r10.A05.getValue(), r9), r10, r25, new p000X.C59828TyK(4, r16, r3, r15, r12), r10.A01) == r4) goto L59;
     */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0192  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x0168 -> B:48:0x003d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x018f -> B:46:0x0036). Please report as a decompilation issue!!! */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        U7K u7k;
        C0BN c0bn;
        C0BN c0bn2;
        long j;
        MouseWheelScrollingLogic mouseWheelScrollingLogic;
        C03G c03g;
        C23950we c23950we;
        ScrollingLogic scrollingLogic;
        C03G c03g2;
        Object objA04 = obj;
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    int iA01 = this.I$0;
                    c0bn2 = (C0BN) this.L$1;
                    u7k = (U7K) this.L$0;
                    C0AX.A01(objA04);
                    if (!c0bn2.element) {
                        mouseWheelScrollingLogic = this.this$0;
                        c03g = this.$targetScrollDelta;
                        c23950we = this.$targetValue;
                        scrollingLogic = this.$this_dispatchMouseWheelScroll;
                        c03g2 = this.$animationState;
                        j = 50 - iA01;
                        this.L$0 = u7k;
                        this.L$1 = c0bn2;
                        this.L$2 = c0bn2;
                        this.label = 3;
                    } else {
                        if (c0bn2.element) {
                            return C0Es.A00;
                        }
                        c0bn2.element = false;
                        float fA00 = this.$targetValue.element - C58620TZt.A00((C58620TZt) this.$animationState.element);
                        if (!((C57333SlX) this.$targetScrollDelta.element).A02) {
                            float fAbs = Math.abs(fA00);
                            float f = this.$threshold;
                            if (fAbs >= f) {
                                float fSignum = Math.signum(fA00) * f;
                                MouseWheelScrollingLogic.A00(this.this$0, u7k, fSignum);
                                C03G c03g3 = this.$animationState;
                                C58620TZt c58620TZt = (C58620TZt) c03g3.element;
                                float fA002 = C58620TZt.A00(c58620TZt) + fSignum;
                                float f2 = ((S40) c58620TZt.A02).A00;
                                c03g3.element = new C58620TZt(S40.A00(f2), c58620TZt.A04, Float.valueOf(fA002), c58620TZt.A01, c58620TZt.A00, c58620TZt.A03);
                                iA01 = C09670Ly.A01(AbstractC165607oQ.A01(this.$targetValue.element, C58620TZt.A00((C58620TZt) this.$animationState.element)) / this.$speed);
                                if (iA01 > 100) {
                                    iA01 = 100;
                                }
                                MouseWheelScrollingLogic mouseWheelScrollingLogic2 = this.this$0;
                                C58620TZt c58620TZt2 = (C58620TZt) this.$animationState.element;
                                C23950we c23950we2 = this.$targetValue;
                                float f3 = c23950we2.element;
                                C59829TyL c59829TyL = new C59829TyL(0, c0bn2, this.$this_dispatchMouseWheelScroll, this.$targetScrollDelta, mouseWheelScrollingLogic2, c23950we2);
                                this.L$0 = u7k;
                                this.L$1 = c0bn2;
                                this.L$2 = null;
                                this.I$0 = iA01;
                                this.label = 2;
                                C23950we c23950we3 = new C23950we();
                                c23950we3.element = C58620TZt.A00(c58620TZt2);
                                Float f4 = new Float(f3);
                                TYM tym = new TYM(T9I.A01, iA01, 0);
                            }
                        }
                        MouseWheelScrollingLogic.A00(this.this$0, u7k, fA00);
                        mouseWheelScrollingLogic = this.this$0;
                        c03g = this.$targetScrollDelta;
                        c23950we = this.$targetValue;
                        scrollingLogic = this.$this_dispatchMouseWheelScroll;
                        c03g2 = this.$animationState;
                        this.L$0 = u7k;
                        this.L$1 = c0bn2;
                        this.L$2 = c0bn2;
                        this.label = 1;
                        j = 50;
                    }
                    objA04 = MouseWheelScrollingLogic.A04(mouseWheelScrollingLogic, scrollingLogic, this, c23950we, c03g, c03g2, j);
                    if (objA04 != c0ay) {
                        c0bn = c0bn2;
                        c0bn2.element = AnonymousClass001.A1U(objA04);
                        c0bn2 = c0bn;
                        if (c0bn2.element) {
                        }
                    }
                    return c0ay;
                }
                if (i != 3) {
                    throw AnonymousClass001.A0N();
                }
            }
            c0bn2 = (C0BN) this.L$2;
            c0bn = (C0BN) this.L$1;
            u7k = (U7K) this.L$0;
            C0AX.A01(objA04);
            c0bn2.element = AnonymousClass001.A1U(objA04);
            c0bn2 = c0bn;
            if (c0bn2.element) {
            }
        } else {
            C0AX.A01(objA04);
            u7k = (U7K) this.L$0;
            c0bn = new C0BN();
            c0bn.element = true;
            c0bn2 = c0bn;
            if (c0bn2.element) {
            }
        }
    }
}
