package p000X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import com.facebook.orca.R;
import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* renamed from: X.Hg2, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36952Hg2 {
    public static final C36952Hg2 A01 = new C36952Hg2();
    public static final long A00 = TimeUnit.SECONDS.toMillis(1);

    public static final long A00(Animator animator) {
        C24750yX.A0G(animator, 0);
        if (animator instanceof C37007Hgw) {
            C37007Hgw c37007Hgw = (C37007Hgw) animator;
            return (c37007Hgw.A02 * c37007Hgw.A01) + A00(c37007Hgw.A03);
        }
        if (!(animator instanceof C36956Hg6)) {
            if (animator instanceof C36951Hg1) {
                return ((ValueAnimator) animator).getCurrentPlayTime();
            }
            return 0L;
        }
        List list = ((C36956Hg6) animator).A02;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C18N.A1R(arrayListA1R, A00((Animator) it.next()));
        }
        Number number = (Number) AbstractC12100Xa.A0I(arrayListA1R);
        if (number != null) {
            return number.longValue();
        }
        return 0L;
    }

    @NeverInline
    public static final long A01(Animator animator) {
        C24750yX.A0G(animator, 0);
        return animator.getTotalDuration();
    }

    @NeverInline
    public static final Animator A02(C118825ig c118825ig, String str) {
        C24750yX.A0G(str, 1);
        return (Animator) ((AbstractMap) c118825ig.A00(R.id._name_removed__res_0x7f0b0234)).get(str);
    }

    @NeverInline
    public static final void A03(Animator animator, long j) {
        C24750yX.A0G(animator, 0);
        animator.setStartDelay(animator.getStartDelay() + j);
    }

    public static final void A04(Animator animator, long j) {
        C24750yX.A0G(animator, 0);
        if (animator instanceof C37007Hgw) {
            C37007Hgw c37007Hgw = (C37007Hgw) animator;
            long jA04 = AbstractC066207a.A04(j, 0L, c37007Hgw.getDuration());
            long j2 = c37007Hgw.A02;
            c37007Hgw.A01 = (int) (jA04 / j2);
            A04(c37007Hgw.A03, jA04 % j2);
            return;
        }
        if (animator instanceof C36956Hg6) {
            Iterator it = ((C36956Hg6) animator).A02.iterator();
            while (it.hasNext()) {
                A04((Animator) it.next(), j);
            }
        } else if (animator instanceof C36951Hg1) {
            ((ValueAnimator) animator).setCurrentPlayTime(j);
        }
    }

    @NeverInline
    public static final void A05(Animator animator, C118825ig c118825ig, C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP) {
        C24750yX.A0G(animator, 0);
        animator.addListener(new C37011Hh6(0, c118825ig, interfaceC44543KyP, c36624HaZ));
    }

    @NeverInline
    public static final void A06(Animator animator, C118825ig c118825ig, String str) {
        C18P.A1I(animator, str);
        Animator animator2 = (Animator) ((AbstractMap) c118825ig.A00(R.id._name_removed__res_0x7f0b0234)).put(str, animator);
        if (animator2 != null) {
            animator2.cancel();
            AbstractC36971HgL.A02("BloksAnimation", String.format("Found previously started animator with key %s. Canceling it.", str));
        }
    }

    public final void A07(C118825ig c118825ig, String str, String str2, boolean z) {
        C24750yX.A0G(str, 1);
        Animator animator = (Animator) ((AbstractMap) c118825ig.A00(R.id._name_removed__res_0x7f0b0234)).get(str);
        if (animator != null) {
            if (animator.isStarted()) {
                C0ID.A00(animator);
                return;
            }
            C36530HXh c36530HXhAZ8 = c118825ig.A02.Abr().AZ8();
            animator.addListener(new C36953Hg3(c118825ig, c36530HXhAZ8, str, z));
            animator.addPauseListener(new C36954Hg4(c36530HXhAZ8, str));
            C0ID.A00(animator);
            if (c36530HXhAZ8 != null) {
                c36530HXhAZ8.A01(c118825ig, str, str2, null);
            }
        }
    }
}
