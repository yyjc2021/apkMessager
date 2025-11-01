package p000X;

import android.app.BroadcastOptions;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import com.google.common.base.Preconditions;

/* renamed from: X.2tD */
/* loaded from: classes2.dex */
public abstract class AbstractC63032tD extends C4DX {
    public final C0M4 A00;
    public final C0M4 A01;
    public final Context A02;
    public final String A03;

    public AbstractC63032tD(Context context, Handler handler, String str) {
        super(handler);
        this.A00 = C273518x.A00(131091);
        this.A01 = C271918d.A00(82743);
        if (context != null) {
            this.A02 = context;
            if (str != null) {
                this.A03 = str;
                return;
            }
            Preconditions.checkNotNull(str);
        } else {
            Preconditions.checkNotNull(context);
        }
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C4DX
    public void A00(BroadcastReceiver broadcastReceiver) {
        if (!C18N.A1X(C18N.A0N(this.A00), 36320871975240629L)) {
            this.A02.unregisterReceiver(broadcastReceiver);
            return;
        }
        C97114gh c97114gh = (C97114gh) this.A01.get();
        c97114gh.A00(broadcastReceiver);
        if (c97114gh.A03()) {
            Context context = this.A02;
            C24750yX.A0G(context, 0);
            context.unregisterReceiver(c97114gh);
        }
    }

    @Override // p000X.C4DX
    public void A01(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, Handler handler) {
        if (!C18N.A1X(C18N.A0N(this.A00), 36320871975240629L)) {
            C03Z.A01(broadcastReceiver, this.A02, intentFilter, handler, this.A03, true);
            return;
        }
        C97114gh c97114gh = (C97114gh) this.A01.get();
        c97114gh.A02(this.A02, intentFilter, this.A03);
        c97114gh.A01(broadcastReceiver, handler);
    }

    @Override // p000X.C49Y
    public void Cur(Intent intent) {
        if (Build.VERSION.SDK_INT < 34) {
            this.A02.sendBroadcast(intent, this.A03);
            return;
        }
        BroadcastOptions broadcastOptionsMakeBasic = BroadcastOptions.makeBasic();
        broadcastOptionsMakeBasic.setShareIdentityEnabled(true);
        this.A02.sendBroadcast(intent, this.A03, broadcastOptionsMakeBasic.toBundle());
    }
}
