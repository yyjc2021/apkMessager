package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import androidx.work.impl.workers.DiagnosticsWorker;
import p000X.C0DX;
import p000X.C101804pE;
import p000X.C101894pN;
import p000X.C44L;

/* loaded from: classes9.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {
    public static final String A00 = C101804pE.A00("DiagnosticsRcvr");

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        int i;
        int iA01 = C0DX.A01(-568300422);
        if (intent == null) {
            i = 1846912412;
        } else {
            C101804pE.A01();
            String str = A00;
            try {
                C44L.A00(context).A03(new C101894pN(DiagnosticsWorker.class).A00());
            } catch (IllegalStateException e) {
                C101804pE.A01();
                Log.e(str, "WorkManager is not initialized", e);
            }
            i = 1341755024;
        }
        C0DX.A0D(i, iA01, intent);
    }
}
