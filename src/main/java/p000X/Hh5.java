package p000X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.os.Handler;
import android.view.View;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class Hh5 extends AnimatorListenerAdapter {

    /* renamed from: $t */
    public final int f2194$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    @NeverInline
    public Hh5(int i, Object obj, Object obj2, Object obj3) {
        this.f2194$t = i;
        this.A01 = obj;
        this.A00 = obj3;
        this.A02 = obj2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        C2JG c2jg;
        Function1 ed7;
        switch (this.f2194$t) {
            case 0:
                HTZ htz = (HTZ) this.A01;
                InterfaceC44543KyP interfaceC44543KyP = (InterfaceC44543KyP) this.A02;
                C118825ig c118825ig = (C118825ig) this.A00;
                AbstractC36766Hcw.A01(htz, c118825ig, new C44871L9k(AbstractC16250gj.A1H(htz, c118825ig)), interfaceC44543KyP);
                return;
            case 1:
                C24750yX.A0G(animator, 0);
                C40339JAi c40339JAi = (C40339JAi) this.A02;
                Iterator it = c40339JAi.A06.iterator();
                while (it.hasNext()) {
                    AbstractC22352AkD.A1R(it.next());
                }
                C36530HXh c36530HXh = (C36530HXh) this.A00;
                if (c36530HXh != null) {
                    c36530HXh.A00((C118825ig) this.A01, "BloksScreenTransition");
                }
                c40339JAi.A00 = null;
                c40339JAi.A07.clear();
                c40339JAi.A06.clear();
                animator.removeListener(this);
                return;
            case 2:
                C41845JqQ c41845JqQ = (C41845JqQ) this.A02;
                Object obj = ((C03R) this.A01).second;
                C62G c62gA00 = C41845JqQ.A00(c41845JqQ, 1.0f);
                C62G c62gA002 = C41845JqQ.A00(c41845JqQ, 0.0f);
                C62D c62d = new C62D(C62D.A0I, obj);
                c62d.A07 = c62gA00;
                C62D c62d2 = new C62D(C62D.A0J, obj);
                c62d2.A07 = c62gA00;
                C62D c62d3 = new C62D(C62D.A0K, obj);
                c62d3.A07 = c62gA002;
                C62D c62d4 = new C62D(C62D.A0L, obj);
                c62d4.A07 = c62gA002;
                C62D c62d5 = new C62D(C62D.A0F, obj);
                c62d5.A07 = c62gA002;
                c62d.A03();
                c62d2.A03();
                c62d3.A03();
                c62d4.A03();
                c62d5.A03();
                return;
            case 3:
            default:
                super.onAnimationEnd(animator);
                return;
            case 4:
                c2jg = (C2JG) this.A00;
                ed7 = new ED7(22, this.A01, this.A02);
                break;
            case 5:
                ((Handler) this.A01).postDelayed((Runnable) this.A00, ((C25253Bt8) this.A02).A00);
                return;
            case 6:
                AbstractC22354AkF.A1M((C45441zC) this.A01, 0.0f);
                c2jg = (C2JG) this.A00;
                ed7 = new C22405Al5(this.A02, 46);
                break;
        }
        c2jg.A05(ed7);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f2194$t) {
            case 1:
                C40339JAi c40339JAi = (C40339JAi) this.A02;
                Iterator it = c40339JAi.A07.iterator();
                while (it.hasNext()) {
                    AbstractC22352AkD.A1R(it.next());
                }
                C36530HXh c36530HXh = (C36530HXh) this.A00;
                if (c36530HXh != null) {
                    c36530HXh.A01((C118825ig) this.A01, "BloksScreenTransition", null, AbstractC93754aD.A0y("to", c40339JAi.A02, C18N.A17("from", c40339JAi.A04)));
                    break;
                }
                break;
            case 2:
            default:
                super.onAnimationStart(animator);
                break;
            case 3:
                ((View) this.A00).setVisibility(4);
                ((View) this.A01).setVisibility(4);
                ((View) this.A02).setVisibility(0);
                break;
        }
    }
}
