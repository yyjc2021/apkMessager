package p000X;

import android.content.Context;
import android.os.Vibrator;

/* loaded from: classes10.dex */
public final class QHI {
    public Vibrator A00;
    public final Context A01;

    public QHI(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.A01 = applicationContext;
        this.A00 = (Vibrator) applicationContext.getSystemService("vibrator");
    }
}
