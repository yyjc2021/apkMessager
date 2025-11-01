package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.facebook.errorreporting.lacrima.detector.broadcast.SecureShutdownBootBroadcastReceiver;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

/* renamed from: X.0Nz */
/* loaded from: classes.dex */
public final class C10040Nz implements InterfaceC09600Lq {
    @Override // p000X.InterfaceC09600Lq
    public ArrayList Aty() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new IntentFilter("android.intent.action.ACTION_SHUTDOWN"));
        arrayList.add(new IntentFilter("com.facebook.android.intent.action.ACTION_SHUTDOWN"));
        arrayList.add(new IntentFilter("com.instagram.android.intent.action.ACTION_SHUTDOWN"));
        return arrayList;
    }

    @Override // p000X.InterfaceC09600Lq
    public void CO9(Context context, Intent intent, C0NL c0nl) throws IOException {
        C20850qf.A00(context).A02("last_device_shutdown_s", Long.toString(AnonymousClass001.A06()));
        File file = SecureShutdownBootBroadcastReceiver.A00;
        if (file != null) {
            try {
                AnonymousClass001.A0F(file, "shut_down").createNewFile();
            } catch (IOException e) {
                AbstractC23000uN.A00().C3q("SecureShutdownBootBroadcastReceiverReceive", e, null);
                C18960nH.A0I("lacrima", "Could not create is_shutting_down marker file", e);
            }
        }
    }
}
