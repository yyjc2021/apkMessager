package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Process;
import com.facebook.profilo.multiprocess.ProfiloIPCParcelable;

/* renamed from: X.0z4, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0z4 extends BroadcastReceiver {
    public abstract ProfiloIPCParcelable A00();

    public abstract String A01();

    public abstract String A02();

    public final void A03(Context context, String str) {
        Intent intentA08 = AnonymousClass001.A08(A02());
        intentA08.putExtra("pid", Process.myPid());
        ProfiloIPCParcelable profiloIPCParcelableA00 = A00();
        if (profiloIPCParcelableA00 != null) {
            intentA08.putExtra("parcel", profiloIPCParcelableA00);
        }
        context.sendBroadcast(intentA08, str);
    }
}
