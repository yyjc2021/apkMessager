package p000X;

import android.animation.Animator;
import java.util.List;
import java.util.concurrent.locks.ReadWriteLock;

/* renamed from: X.0IF, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0IF {
    public static final Animator.AnimatorPauseListener A00 = new Animator.AnimatorPauseListener() { // from class: X.0IG
        @Override // android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            try {
                ReadWriteLock readWriteLock = C0IH.A01;
                readWriteLock.readLock().lock();
                List list = C0IH.A00;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    ((InterfaceC14580dq) list.get(i)).A8R(animator);
                }
                readWriteLock.readLock().unlock();
            } catch (Throwable th) {
                AnonymousClass001.A1K(C0IH.A01);
                throw th;
            }
        }

        @Override // android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            try {
                ReadWriteLock readWriteLock = C0IH.A01;
                readWriteLock.readLock().lock();
                List list = C0IH.A00;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    ((InterfaceC14580dq) list.get(i)).A8S(animator);
                }
                AnonymousClass001.A1K(readWriteLock);
            } catch (Throwable th) {
                AnonymousClass001.A1K(C0IH.A01);
                throw th;
            }
        }
    };
}
