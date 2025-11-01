package p000X;

import com.facebook.messaging.composer.OneLineComposerView;
import com.google.common.collect.ImmutableList;
import java.lang.ref.WeakReference;
import java.util.Set;

/* renamed from: X.AOu, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21492AOu implements Runnable {
    public static final String __redex_internal_original_name = "OneLineComposerView$SendMediaItemFromKeyboardRunnable";
    public WeakReference A00;
    public WeakReference A01;

    @Override // java.lang.Runnable
    public void run() {
        WeakReference weakReference = this.A00;
        if (weakReference.get() != null) {
            WeakReference weakReference2 = this.A01;
            if (weakReference2.get() != null) {
                OneLineComposerView oneLineComposerView = (OneLineComposerView) weakReference.get();
                Set set = OneLineComposerView.A1Z;
                C137526cQ c137526cQ = oneLineComposerView.A0S;
                Object obj = weakReference2.get();
                C136646ar.A0G(C5QV.A0F, c137526cQ.A00, AbstractC93724aA.A00(323), ImmutableList.m411of(obj));
            }
        }
    }
}
