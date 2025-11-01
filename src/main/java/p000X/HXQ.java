package p000X;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.meta.metaai.imagine.creation.model.ImagineCanvasParams;
import com.meta.metaai.imagine.edit.model.ImagineEditCanvasParams;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class HXQ extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2148$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final Object A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HXQ(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        super(0);
        this.f2148$t = i;
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = obj3;
        this.A03 = obj4;
        this.A07 = obj5;
        this.A06 = obj6;
        this.A05 = obj7;
        this.A04 = obj8;
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x01f1  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        Function0 c29685Dwe;
        Object obj;
        C2JG c2jg;
        boolean z;
        switch (this.f2148$t) {
            case 0:
                return new C22818AsC(AbstractC22353AkE.A0A(this.A07), (C2JG) this.A05, (C2JG) this.A03, (C2JG) this.A00, (C2JG) this.A06, (C2JG) this.A01, (C2JG) this.A02, (C2JG) this.A04);
            case 1:
                C25106BqZ.A05((C45441zC) this.A00, (C45441zC) this.A03, (C45441zC) this.A04, (C1075453g) this.A01, (C1075453g) this.A02, (C2H4) this.A06, 700L, 700L);
                c2jg = (C2JG) this.A05;
                z = true;
                AbstractC22355AkG.A1P(c2jg, z);
                return C0Es.A00;
            case 2:
                C479229a c479229a = (C479229a) this.A04;
                C1075453g c1075453g = (C1075453g) this.A01;
                C45441zC c45441zC = (C45441zC) this.A05;
                C45441zC c45441zC2 = (C45441zC) this.A06;
                C45441zC c45441zC3 = (C45441zC) this.A00;
                C45441zC c45441zC4 = (C45441zC) this.A02;
                C45441zC c45441zC5 = (C45441zC) this.A03;
                C08020Dh c08020Dh = AbstractC08010Dg.A00;
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(C18N.A00(c45441zC.A00), AbstractC08010Dg.A01.A06(0, AbstractC165637oT.A05(c479229a, 44.0d)));
                valueAnimatorOfFloat.setDuration(1700L);
                C36458HTw.A03(valueAnimatorOfFloat, c45441zC, 36);
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(C18N.A00(c45441zC2.A00), -330.0f);
                valueAnimatorOfFloat2.setDuration(2000L);
                C36458HTw.A03(valueAnimatorOfFloat2, c45441zC2, 37);
                ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(C18N.A00(c45441zC3.A00), 0.0f);
                valueAnimatorOfFloat3.setDuration(1700L);
                valueAnimatorOfFloat3.setInterpolator(new AccelerateInterpolator());
                C36458HTw.A03(valueAnimatorOfFloat3, c45441zC3, 32);
                ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(C18N.A00(c45441zC4.A00), 30.0f, -30.0f);
                valueAnimatorOfFloat4.setDuration(1300L);
                C36458HTw.A03(valueAnimatorOfFloat4, c45441zC4, 35);
                ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(C18N.A00(c45441zC5.A00), 1.0f);
                valueAnimatorOfFloat5.setDuration(200L);
                C36458HTw.A03(valueAnimatorOfFloat5, c45441zC5, 34);
                ValueAnimator valueAnimatorOfFloat6 = ValueAnimator.ofFloat(1.0f, 0.3f);
                valueAnimatorOfFloat6.setDuration(1500L);
                valueAnimatorOfFloat6.setInterpolator(new AccelerateInterpolator());
                C36458HTw.A03(valueAnimatorOfFloat6, c45441zC5, 33);
                AnimatorSet animatorSetA0Q = AbstractC36435HSq.A0Q();
                animatorSetA0Q.playSequentially(valueAnimatorOfFloat5, valueAnimatorOfFloat6);
                AbstractC22361AkM.A1K(c1075453g);
                AnimatorSet animatorSetA0Q2 = AbstractC36435HSq.A0Q();
                animatorSetA0Q2.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2, valueAnimatorOfFloat3, valueAnimatorOfFloat4, animatorSetA0Q);
                C0ID.A00(animatorSetA0Q2);
                c1075453g.A01(animatorSetA0Q2);
                c29685Dwe = new C29685Dwe(c1075453g, 36);
                return AbstractC22352AkD.A0K(c29685Dwe);
            case 3:
                ((C41790Jnc) this.A03).A01(C37881HzX.A00);
                ((JXy) AbstractC165617oR.A0o(this.A02)).A01();
                IR9 ir9 = (IR9) this.A07;
                C41998JtT c41998JtT = (C41998JtT) this.A06;
                C40988JaI c40988JaI = (C40988JaI) this.A00;
                C41792Jnf c41792Jnf = (C41792Jnf) this.A05;
                int iIntValue = IR9.A05(ir9).intValue();
                ThreadKey threadKey = ir9.A08;
                if (iIntValue != 1) {
                    c41792Jnf.A05(threadKey.A1T(), c41998JtT.A01);
                } else {
                    c40988JaI.A04(threadKey.A1T());
                    c40988JaI.A05.clear();
                }
                LiveData liveData = ir9.A05;
                if (liveData != null) {
                    liveData.removeObserver((Observer) this.A04);
                }
                c41998JtT.A04.removeObserver((Observer) this.A01);
                c41998JtT.A05();
                return C0Es.A00;
            case 4:
                C1075453g c1075453g2 = (C1075453g) this.A05;
                boolean zA1X = AbstractC22360AkL.A1X(c1075453g2);
                C1075453g c1075453g3 = (C1075453g) this.A03;
                boolean zA1X2 = AbstractC22360AkL.A1X(c1075453g3);
                C1075453g c1075453g4 = (C1075453g) this.A04;
                AbstractC42311tU.A00();
                C94M c94m = (C94M) this.A07;
                long j = C94M.A0F;
                boolean z2 = c94m.A0A;
                c1075453g2.A01(Boolean.valueOf(z2));
                boolean z3 = c94m.A09;
                c1075453g3.A01(Boolean.valueOf(z3));
                boolean z4 = false;
                c1075453g4.A01(false);
                ((C2JG) this.A00).A01();
                if (z2 && !zA1X) {
                    z4 = true;
                }
                boolean z5 = c94m.A08;
                if (z5 && z3) {
                    if (!z2) {
                        obj = this.A06;
                    } else if (!zA1X2) {
                        obj = this.A01;
                    }
                    AbstractC22352AkD.A1R(obj);
                    c29685Dwe = new C8sD(32);
                } else {
                    if (z2) {
                        if (z5) {
                            if (z4) {
                                obj = this.A02;
                                AbstractC22352AkD.A1R(obj);
                            }
                        }
                        c29685Dwe = new C8sD(32);
                    }
                    obj = this.A06;
                    AbstractC22352AkD.A1R(obj);
                    c29685Dwe = new C8sD(32);
                }
                return AbstractC22352AkD.A0K(c29685Dwe);
            case 5:
                Function0 function0 = (Function0) this.A07;
                function0.invoke();
                ((C2JG) this.A01).A01();
                Function1 function1 = (Function1) this.A02;
                Float fValueOf = Float.valueOf(0.0f);
                function1.invoke(fValueOf);
                Function1 function12 = (Function1) this.A03;
                function12.invoke(fValueOf);
                Function1 function13 = (Function1) this.A05;
                function13.invoke(fValueOf);
                JWL jwl = (JWL) AbstractC22353AkE.A0t(this.A00);
                Function1 function14 = (Function1) this.A04;
                Function1 function15 = (Function1) this.A06;
                C24750yX.A0G(function14, 1);
                C18P.A1K(function15, function1);
                AnimatorSet animatorSetA00 = AbstractC41949JsJ.A00(AbstractC41949JsJ.A01, function14);
                AnimatorSet animatorSetA002 = AbstractC41949JsJ.A00(AbstractC41949JsJ.A00, function12);
                AnimatorSet animatorSetA0Q3 = AbstractC36435HSq.A0Q();
                AbstractC36436HSr.A0v(animatorSetA00, animatorSetA002, animatorSetA0Q3);
                AnimatorSet animatorSetA003 = AbstractC41949JsJ.A00(AbstractC41949JsJ.A02, function13);
                AnimatorSet animatorSetA004 = AbstractC41949JsJ.A00(AbstractC41949JsJ.A03, function15);
                AnimatorSet animatorSetA0Q4 = AbstractC36435HSq.A0Q();
                AbstractC36436HSr.A0v(animatorSetA003, animatorSetA004, animatorSetA0Q4);
                AnimatorSet animatorSetA0Q5 = AbstractC36435HSq.A0Q();
                AbstractC36436HSr.A0v(animatorSetA0Q3, animatorSetA0Q4, animatorSetA0Q5);
                ValueAnimator valueAnimatorA01 = AbstractC41949JsJ.A01(new AccelerateDecelerateInterpolator(), function1, 0.0f, 1.0f, 300L);
                AnimatorSet animatorSetA0Q6 = AbstractC36435HSq.A0Q();
                animatorSetA0Q6.playSequentially(animatorSetA0Q5, valueAnimatorA01);
                jwl.A00();
                jwl.A01 = true;
                jwl.A00 = animatorSetA0Q6;
                animatorSetA0Q6.addListener(new C42044JuV(function0, jwl, 2));
                C0ID.A00(animatorSetA0Q6);
                return C0Es.A00;
            case 6:
                AbstractC41947JsH.A00((Context) this.A01, (AnonymousClass473) this.A02, (ImagineCanvasParams) this.A00, (InterfaceC44183KsR) this.A03, (Function0) this.A05, (Function0) this.A04, (Function1) this.A07, (Function1) this.A06);
                return C0Es.A00;
            case 7:
                JJR.A00((Context) this.A00, (InterfaceC44163Ks7) this.A04, (AnonymousClass473) this.A02, (ImagineEditCanvasParams) this.A01, (InterfaceC44183KsR) this.A03, (Function0) this.A05, (Function1) this.A07, (Function1) this.A06);
                return C0Es.A00;
            default:
                if (AbstractC165627oS.A1Y((C2JG) this.A03)) {
                    Function1 function16 = ((IRQ) this.A07).A09;
                    c2jg = (C2JG) this.A04;
                    function16.invoke(c2jg.A00());
                    z = !AbstractC165627oS.A1Y(c2jg);
                    AbstractC22355AkG.A1P(c2jg, z);
                }
                return C0Es.A00;
        }
    }
}
