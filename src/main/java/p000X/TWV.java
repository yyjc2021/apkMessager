package p000X;

import android.content.DialogInterface;
import com.facebook.messaging.reactions.M4MessageReactionsReactorsFragment;

/* loaded from: classes11.dex */
public final class TWV implements DialogInterface.OnDismissListener {

    /* renamed from: $t */
    public final int f3335$t;
    public final Object A00;

    public TWV(Object obj, int i) {
        this.f3335$t = i;
        this.A00 = obj;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        int i = this.f3335$t;
        Object obj = this.A00;
        if (i == 0) {
            ((TCW) obj).A02 = false;
            return;
        }
        M4MessageReactionsReactorsFragment m4MessageReactionsReactorsFragment = (M4MessageReactionsReactorsFragment) obj;
        C93814aK c93814aK = m4MessageReactionsReactorsFragment.A05;
        if (c93814aK != null) {
            c93814aK.A04();
        }
        m4MessageReactionsReactorsFragment.A02.setAlpha(0.0f);
    }
}
