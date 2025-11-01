package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* loaded from: classes10.dex */
public final class Oqs extends BroadcastReceiver {
    public final /* synthetic */ C158297bb A00;

    public Oqs(C158297bb c158297bb) {
        this.A00 = c158297bb;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        int iA01 = C0DX.A01(-1538322072);
        final C158297bb c158297bb = this.A00;
        c158297bb.A04.post(new Runnable() { // from class: X.RLD
            public static final String __redex_internal_original_name = "StreamVolumeManager$VolumeChangeReceiver$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                C158297bb.A00(c158297bb);
            }
        });
        C0DX.A0D(-1223611804, iA01, intent);
    }
}
