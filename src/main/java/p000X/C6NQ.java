package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* renamed from: X.6NQ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6NQ extends BroadcastReceiver {
    public final /* synthetic */ C6NO A00;

    public C6NQ(C6NO c6no) {
        this.A00 = c6no;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(final Context context, Intent intent) {
        int iA01 = C0DX.A01(-2062227565);
        this.A00.A04.execute(new Runnable() { // from class: X.6NS
            public static final String __redex_internal_original_name = "NetworkTypeObserver$Receiver$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                C6NO.A01(context, this.A00);
            }
        });
        C0DX.A0D(-913555708, iA01, intent);
    }
}
