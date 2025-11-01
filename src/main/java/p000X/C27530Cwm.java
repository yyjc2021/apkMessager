package p000X;

import android.os.Handler;
import android.view.ViewPropertyAnimator;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Cwm */
/* loaded from: classes6.dex */
public final class C27530Cwm {
    public Function0 A00;
    public final ConcurrentLinkedQueue A01 = new ConcurrentLinkedQueue();
    public final Handler A02 = AnonymousClass001.A09();

    public final void A00() {
        ConcurrentLinkedQueue concurrentLinkedQueue = this.A01;
        if (concurrentLinkedQueue.isEmpty()) {
            Function0 function0 = this.A00;
            if (function0 != null) {
                function0.invoke();
            }
        } else {
            C27205Cqa c27205Cqa = (C27205Cqa) concurrentLinkedQueue.poll();
            if (c27205Cqa != null) {
                Handler handler = this.A02;
                final C43757Kkf c43757Kkf = new C43757Kkf(this, 43);
                C24750yX.A0G(handler, 0);
                Iterator it = c27205Cqa.A01.iterator();
                while (it.hasNext()) {
                    ((ViewPropertyAnimator) it.next()).start();
                }
                handler.postDelayed(new Runnable() { // from class: X.Df6
                    public static final String __redex_internal_original_name = "PlayTogetherAnimatorSet$sam$java_lang_Runnable$0";

                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        c43757Kkf.invoke();
                    }
                }, c27205Cqa.A00);
            }
        }
        Iterator it2 = concurrentLinkedQueue.iterator();
        while (it2.hasNext()) {
            it2.next();
        }
    }
}
