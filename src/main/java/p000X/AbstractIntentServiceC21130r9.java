package p000X;

import android.app.IntentService;
import android.content.Intent;

/* renamed from: X.0r9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractIntentServiceC21130r9 extends IntentService {
    public C03m A00;

    public abstract void A01(Intent intent);

    @Override // android.app.IntentService
    public final void onHandleIntent(Intent intent) {
        boolean zA00;
        if (intent != null) {
            if (!C07950Cz.A03().A04(this, intent, this)) {
                return;
            }
            synchronized (this) {
                zA00 = this.A00.A00();
            }
            if (!zA00) {
                return;
            }
        }
        A01(intent);
    }
}
