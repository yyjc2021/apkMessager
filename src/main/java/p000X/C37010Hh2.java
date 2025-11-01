package p000X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Hh2, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37010Hh2 extends AnimatorListenerAdapter {
    public final /* synthetic */ float A00;
    public final /* synthetic */ C0Js A01;
    public final /* synthetic */ C45441zC A02;
    public final /* synthetic */ C45441zC A03;
    public final /* synthetic */ C1075453g A04;
    public final /* synthetic */ C1075453g A05;
    public final /* synthetic */ C2JG A06;
    public final /* synthetic */ C2JG A07;
    public final /* synthetic */ IOU A08;

    public C37010Hh2(C0Js c0Js, C45441zC c45441zC, C45441zC c45441zC2, C1075453g c1075453g, C1075453g c1075453g2, C2JG c2jg, C2JG c2jg2, IOU iou, float f) {
        this.A04 = c1075453g;
        this.A05 = c1075453g2;
        this.A01 = c0Js;
        this.A02 = c45441zC;
        this.A03 = c45441zC2;
        this.A00 = f;
        this.A06 = c2jg;
        this.A07 = c2jg2;
        this.A08 = iou;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        C2JG c2jg;
        Function1 function1;
        this.A04.A01(C18N.A0g());
        this.A05.A01(Long.valueOf(this.A01.now()));
        C45441zC c45441zC = this.A02;
        float fA00 = C18N.A00(c45441zC.A00);
        C45441zC c45441zC2 = this.A03;
        float fA002 = C18N.A00(c45441zC2.A00);
        Float fValueOf = Float.valueOf(this.A00);
        if (fA00 < fA002) {
            c45441zC.A00(fValueOf);
            c2jg = this.A06;
            function1 = C43882Kms.A00;
        } else {
            c45441zC2.A00(fValueOf);
            c2jg = this.A07;
            function1 = C43883Kmt.A00;
        }
        c2jg.A05(function1);
        Function0 function0 = this.A08.A01;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
