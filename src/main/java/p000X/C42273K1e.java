package p000X;

import android.content.res.Resources;
import android.view.KeyEvent;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.concurrent.ScheduledFuture;

/* renamed from: X.K1e, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42273K1e implements TextView.OnEditorActionListener {
    public WeakReference A00;

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) throws Resources.NotFoundException {
        if (i != 3) {
            return false;
        }
        C42018Jtu c42018Jtu = (C42018Jtu) this.A00.get();
        if (c42018Jtu == null) {
            return true;
        }
        ScheduledFuture scheduledFuture = c42018Jtu.A0Q;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            c42018Jtu.A0Q = null;
        }
        C42018Jtu.A05(c42018Jtu, false, false);
        return true;
    }
}
