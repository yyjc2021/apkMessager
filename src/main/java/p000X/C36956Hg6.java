package p000X;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Hg6 */
/* loaded from: classes8.dex */
public final class C36956Hg6 extends Animator {
    public long A00;
    public long A01;
    public final List A02;
    public final Integer A03;

    public C36956Hg6(Integer num, List list) {
        Animator animator;
        this.A03 = num;
        this.A02 = list;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            long jA01 = C36952Hg2.A01((Animator) it.next());
            if (jA01 == -1) {
                this.A00 = -1L;
                break;
            }
            this.A00 = Math.max(this.A00, jA01);
        }
        if (this.A00 == -1 || this.A02.isEmpty()) {
            return;
        }
        int iIntValue = this.A03.intValue();
        if (iIntValue == 0 || iIntValue == 2) {
            animator = null;
            long j = 0;
            for (Animator animator2 : this.A02) {
                long jA012 = C36952Hg2.A01(animator2);
                if (jA012 >= j) {
                    animator = animator2;
                    j = jA012;
                }
            }
            if (animator == null) {
                throw AnonymousClass001.A0O();
            }
        } else {
            if (iIntValue != 1) {
                throw C18N.A16();
            }
            animator = (Animator) AbstractC12100Xa.A0W(this.A02);
        }
        C36896Hf6.A00(animator, this, 2);
    }

    public static final void A00(C36956Hg6 c36956Hg6, Function1 function1) {
        ArrayList<Animator.AnimatorListener> listeners = c36956Hg6.getListeners();
        if (listeners != null) {
            for (Object obj : AbstractC12100Xa.A0m(listeners)) {
                if (obj == null) {
                    C24750yX.A0F(obj);
                }
                function1.invoke(obj);
            }
        }
    }

    @Override // android.animation.Animator
    public void cancel() {
        Iterator it = this.A02.iterator();
        while (it.hasNext()) {
            ((Animator) it.next()).cancel();
        }
        A00(this, new L9C(this, 10));
    }

    @Override // android.animation.Animator
    public void end() {
        Iterator it = this.A02.iterator();
        while (it.hasNext()) {
            ((Animator) it.next()).end();
        }
    }

    @Override // android.animation.Animator
    public long getDuration() {
        return this.A00;
    }

    @Override // android.animation.Animator
    public long getStartDelay() {
        return this.A01;
    }

    @Override // android.animation.Animator
    public long getTotalDuration() {
        long j = this.A00;
        return j != -1 ? j + this.A01 : j;
    }

    @Override // android.animation.Animator
    public boolean isRunning() {
        Iterator it = this.A02.iterator();
        while (it.hasNext()) {
            if (((Animator) it.next()).isRunning()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.animation.Animator
    public boolean isStarted() {
        Iterator it = this.A02.iterator();
        while (it.hasNext()) {
            if (((Animator) it.next()).isStarted()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.animation.Animator
    public void pause() {
        super.pause();
        if (isPaused()) {
            Iterator it = this.A02.iterator();
            while (it.hasNext()) {
                ((Animator) it.next()).pause();
            }
        }
    }

    @Override // android.animation.Animator
    public void resume() {
        super.resume();
        if (isPaused()) {
            return;
        }
        Iterator it = this.A02.iterator();
        while (it.hasNext()) {
            ((Animator) it.next()).resume();
        }
    }

    @Override // android.animation.Animator
    public Animator setDuration(long j) {
        return this;
    }

    @Override // android.animation.Animator
    public void setInterpolator(TimeInterpolator timeInterpolator) {
        Iterator it = this.A02.iterator();
        while (it.hasNext()) {
            ((Animator) it.next()).setInterpolator(timeInterpolator);
        }
    }

    @Override // android.animation.Animator
    public void setStartDelay(long j) {
        this.A01 = j;
        for (Animator animator : this.A02) {
            if (animator instanceof C36956Hg6) {
                animator.setStartDelay(j);
            } else {
                C36952Hg2.A03(animator, j);
            }
        }
    }

    @Override // android.animation.Animator
    public void start() {
        List list = this.A02;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C0ID.A00((Animator) it.next());
        }
        A00(this, new L9C(this, 11));
        if (list.isEmpty()) {
            A00(this, new L9C(this, 12));
        }
    }
}
