package p000X;

import android.animation.Animator;
import java.util.List;
import java.util.concurrent.locks.ReadWriteLock;

/* renamed from: X.0ID */
/* loaded from: classes.dex */
public abstract class C0ID {
    public static final Animator.AnimatorListener A00 = new Animator.AnimatorListener() { // from class: X.0IE
        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            try {
                ReadWriteLock readWriteLock = C0IH.A01;
                readWriteLock.readLock().lock();
                List list = C0IH.A00;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    ((InterfaceC14580dq) list.get(i)).A8Q(animator);
                }
                readWriteLock.readLock().unlock();
                animator.removeListener(C0ID.A00);
                animator.removePauseListener(C0IF.A00);
            } catch (Throwable th) {
                AnonymousClass001.A1K(C0IH.A01);
                throw th;
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    };

    public static void A00(Animator animator) {
        if (animator != null) {
            Animator.AnimatorListener animatorListener = A00;
            animator.removeListener(animatorListener);
            animator.addListener(animatorListener);
            Animator.AnimatorPauseListener animatorPauseListener = C0IF.A00;
            animator.removePauseListener(animatorPauseListener);
            animator.addPauseListener(animatorPauseListener);
            Throwable th = new Throwable();
            try {
                ReadWriteLock readWriteLock = C0IH.A01;
                readWriteLock.readLock().lock();
                List list = C0IH.A00;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    ((InterfaceC14580dq) list.get(i)).A8T(animator, th);
                }
                readWriteLock.readLock().unlock();
                animator.start();
            } catch (Throwable th2) {
                AnonymousClass001.A1K(C0IH.A01);
                throw th2;
            }
        }
    }
}
