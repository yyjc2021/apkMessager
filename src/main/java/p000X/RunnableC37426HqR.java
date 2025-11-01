package p000X;

import android.os.Handler;
import android.view.View;
import android.widget.EditText;
import java.lang.ref.Reference;

/* renamed from: X.HqR */
/* loaded from: classes8.dex */
public final class RunnableC37426HqR extends AbstractC52803Pte implements Runnable {
    public static final String __redex_internal_original_name = "EmojiTextWatcher$InitCallbackImpl";
    public Reference A00;

    @Override // p000X.AbstractC52803Pte
    public void A01() {
        Handler handler;
        View viewA0h = AbstractC36435HSq.A0h(this.A00);
        if (viewA0h == null || (handler = viewA0h.getHandler()) == null) {
            return;
        }
        handler.post(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        C42149JyU.A00((EditText) this.A00.get(), 1);
    }
}
