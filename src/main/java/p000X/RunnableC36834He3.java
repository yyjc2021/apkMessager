package p000X;

import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;

/* renamed from: X.He3, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC36834He3 implements Runnable {
    public static final String __redex_internal_original_name = "Touch_expansionKt$setupTouchDelegates$1";
    public final /* synthetic */ C36585HZv A00;
    public final /* synthetic */ List A01;

    public RunnableC36834He3(C36585HZv c36585HZv, List list) {
        this.A00 = c36585HZv;
        this.A01 = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (Object parent = this.A00; (parent instanceof ViewGroup) && !(parent instanceof C36783HdD); parent = ((View) parent).getParent()) {
            TouchDelegate touchDelegate = ((View) parent).getTouchDelegate();
            if (touchDelegate instanceof C36852HeN) {
                ((C36852HeN) touchDelegate).A00(this.A01);
            } else if (touchDelegate == null) {
                ViewGroup viewGroup = (ViewGroup) parent;
                viewGroup.setTouchDelegate(new C36852HeN(viewGroup, this.A01));
            }
        }
    }
}
