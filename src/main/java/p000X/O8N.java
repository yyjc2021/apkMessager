package p000X;

import com.facebook.messaging.neue.nux.NeueNuxActivity;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class O8N implements Runnable {
    public static final String __redex_internal_original_name = "NeueNuxActivity$1";
    public final /* synthetic */ NeueNuxActivity A00;

    public O8N(NeueNuxActivity neueNuxActivity) {
        this.A00 = neueNuxActivity;
    }

    @Override // java.lang.Runnable
    public void run() {
        NeueNuxActivity neueNuxActivity = this.A00;
        boolean z = NeueNuxActivity.A0H;
        Iterator it = neueNuxActivity.A0D.iterator();
        if (it.hasNext()) {
            it.next();
            throw AnonymousClass001.A0R("onNeueNuxStarted");
        }
    }
}
