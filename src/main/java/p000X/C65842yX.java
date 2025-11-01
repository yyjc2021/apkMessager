package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

/* renamed from: X.2yX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C65842yX extends BroadcastReceiver {
    public C28711Fx A00;
    public C1G7 A01;
    public C675834s A02;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        int iA01 = C0DX.A01(-1072907436);
        C675834s c675834s = this.A02;
        ((C3JY) c675834s).A00 = System.currentTimeMillis();
        if (getResultCode() == -1) {
            String resultData = getResultData();
            Bundle resultExtras = getResultExtras(true);
            c675834s.A00 = new C1G8(resultData, resultExtras.getLong("timestamp", Long.MAX_VALUE), resultExtras.getString("origin"));
            this.A01.A00(c675834s);
        } else {
            ((C3JY) c675834s).A01 = C0RG.A0C;
        }
        C28601Fl c28601Fl = this.A01.A01;
        if (c28601Fl != null) {
            c28601Fl.A06(true);
        }
        C28711Fx c28711Fx = this.A00;
        if (c28711Fx != null) {
            c28711Fx.A00(c675834s);
        }
        C0DX.A0D(668942137, iA01, intent);
    }
}
