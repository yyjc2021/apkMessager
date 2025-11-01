package p000X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Har */
/* loaded from: classes8.dex */
public final class C36642Har extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2164$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final boolean A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C36642Har(int i, Object obj, Object obj2, Object obj3, boolean z) {
        super(0);
        this.f2164$t = i;
        this.A01 = obj;
        this.A00 = obj2;
        this.A02 = obj3;
        this.A03 = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        int i;
        int i2;
        Function0 c8sD;
        Object obj;
        Object obj2;
        int i3;
        switch (this.f2164$t) {
            case 0:
                if (this.A03) {
                    return new C22608AoS(1, this.A01, this.A02, this.A00);
                }
                return null;
            case 1:
                AbstractC22352AkD.A1R(this.A02);
                boolean z = this.A03;
                C27641CzB c27641CzB = (C27641CzB) this.A01;
                Context context = (Context) this.A00;
                if (z) {
                    i = 225;
                } else {
                    c27641CzB.A01(context, AbstractC22351AkC.A00(34));
                    i = 94;
                }
                c27641CzB.A01(context, AbstractC22351AkC.A00(i));
                return C0Es.A00;
            case 2:
                C34231GDt c34231GDt = (C34231GDt) this.A01;
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                c34231GDt.A00(fbUserSession, String.valueOf(((ThreadKey) this.A02).A04));
                boolean z2 = this.A03;
                C24750yX.A0G(fbUserSession, 0);
                AbstractC78323kT.A00(EnumC78313kS.A1C, null, null, null, C18O.A0x(AbstractC165597oP.A00(595), z2 ? "seller" : "buyer"));
                return C0Es.A00;
            case 3:
                if (this.A03) {
                    Object obj3 = this.A00;
                    C1075453g c1075453g = (C1075453g) this.A01;
                    AbstractC22361AkM.A1K(c1075453g);
                    float[] fArrA1Y = AbstractC36435HSq.A1Y();
                    // fill-array-data instruction
                    fArrA1Y[0] = 0.0f;
                    fArrA1Y[1] = 1.0f;
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArrA1Y);
                    valueAnimatorOfFloat.setDuration(300L);
                    C36458HTw.A03(valueAnimatorOfFloat, obj3, 30);
                    c1075453g.A01(valueAnimatorOfFloat);
                    AbstractC42311tU.A00();
                    Animator animator = (Animator) c1075453g.A00;
                    if (animator != null) {
                        C0ID.A00(animator);
                    }
                }
                obj2 = this.A01;
                i3 = 13;
                c8sD = new C29685Dwe(obj2, i3);
                return AbstractC22352AkD.A0K(c8sD);
            case 4:
                if (this.A03) {
                    Object obj4 = this.A00;
                    C1075453g c1075453g2 = (C1075453g) this.A01;
                    AbstractC22361AkM.A1K(c1075453g2);
                    float[] fArrA1Y2 = AbstractC36435HSq.A1Y();
                    // fill-array-data instruction
                    fArrA1Y2[0] = 0.0f;
                    fArrA1Y2[1] = 1.0f;
                    ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(fArrA1Y2);
                    valueAnimatorOfFloat2.setDuration(300L);
                    C36458HTw.A03(valueAnimatorOfFloat2, obj4, 31);
                    c1075453g2.A01(valueAnimatorOfFloat2);
                    AbstractC42311tU.A00();
                    Animator animator2 = (Animator) c1075453g2.A00;
                    if (animator2 != null) {
                        C0ID.A00(animator2);
                    }
                }
                obj2 = this.A01;
                i3 = 19;
                c8sD = new C29685Dwe(obj2, i3);
                return AbstractC22352AkD.A0K(c8sD);
            case 5:
                return new C29728DxL(6, this.A02, this.A01, this.A00, this.A03);
            case 6:
                boolean z3 = this.A03;
                C36638Han c36638Han = (C36638Han) this.A02;
                C40706JOz c40706JOz = (C40706JOz) this.A01;
                if (z3) {
                    C24750yX.A0K(c40706JOz, "null cannot be cast to non-null type com.instagram.common.bloks.components.CommittedLayoutResult<com.instagram.common.bloks.signals.EvaluationContext>");
                    return new C39370Inr((C118825ig) this.A00, c40706JOz, c36638Han);
                }
                C24750yX.A0K(c40706JOz, "null cannot be cast to non-null type com.instagram.common.bloks.components.CommittedLayoutResult<com.instagram.common.bloks.BloksRenderTree.BloksRenderTreeState>");
                return new C36592Ha3((C118825ig) this.A00, c40706JOz, c36638Han);
            case 7:
                if (!this.A03 || (obj = this.A01) == null || this.A00 == null) {
                    return null;
                }
                return AbstractC22352AkD.A0K(C43751KkZ.A00(obj, this.A02, 8));
            case 8:
                IO5 io5 = (IO5) this.A02;
                int size = io5.A0D.size();
                int i4 = io5.A01;
                if (i4 >= 0 && i4 < size && this.A03) {
                    C1075453g c1075453g3 = (C1075453g) this.A00;
                    if (AbstractC22360AkL.A1X(c1075453g3)) {
                        ((C120855mo) this.A01).A01(i4, io5.A02);
                        c1075453g3.A01(C18N.A0g());
                    }
                }
                i2 = 47;
                c8sD = new C8sD(i2);
                return AbstractC22352AkD.A0K(c8sD);
            case 9:
                IO5 io52 = (IO5) this.A02;
                InterfaceC60216UDy interfaceC60216UDy = io52.A0E;
                int i5 = io52.A03;
                C39458IpM c39458IpM = (C39458IpM) AbstractC12100Xa.A0a(interfaceC60216UDy, i5);
                Iterator<E> it = io52.A0D.iterator();
                int i6 = 0;
                while (true) {
                    if (it.hasNext()) {
                        if (!C24750yX.areEqual(((JSK) it.next()).A00, c39458IpM != null ? c39458IpM.A03 : null)) {
                            i6++;
                        }
                    } else {
                        i6 = -1;
                    }
                }
                if (this.A03 && i6 > -1) {
                    C2JG c2jg = (C2JG) this.A00;
                    if (AbstractC165627oS.A08(c2jg) != i5) {
                        c2jg.A05(C43983Koa.A00(io52, 33));
                        ((C120855mo) this.A01).A02(C0RG.A0C, i6, 0);
                    }
                }
                i2 = 48;
                c8sD = new C8sD(i2);
                return AbstractC22352AkD.A0K(c8sD);
            default:
                return C38544IPl.A05((C479229a) this.A01, (C38544IPl) this.A02, (InterfaceC44182KsQ) this.A00, this.A03);
        }
    }
}
