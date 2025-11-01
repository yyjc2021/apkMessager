package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Parcelable;
import kotlin.jvm.functions.Function1;

/* renamed from: X.HhM, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37027HhM extends BroadcastReceiver {
    public Context A00;
    public Handler A01;
    public HandlerThread A02;
    public Object A03;
    public Function1 A04;
    public Function1 A05;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        int i;
        int iA01 = C0DX.A01(-124742505);
        if (intent == null) {
            i = 1270981213;
        } else {
            Parcelable parcelableExtra = intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
            if (parcelableExtra == null) {
                i = -857749151;
            } else {
                if (intent.getIntExtra("android.bluetooth.device.extra.BOND_STATE", 10) == 10) {
                    this.A05.invoke(parcelableExtra);
                }
                i = -452562399;
            }
        }
        C0DX.A0D(i, iA01, intent);
    }
}
