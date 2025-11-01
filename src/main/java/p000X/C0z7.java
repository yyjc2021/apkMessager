package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.facebook.profilo.multiprocess.ProfiloIPCParcelable;
import redex.C$StoreFenceHelper;

/* renamed from: X.0z7, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0z7 extends C0z4 {
    public IBinder A00;
    public String A01;

    @Override // p000X.C0z4
    public ProfiloIPCParcelable A00() {
        IBinder iBinder = this.A00;
        ProfiloIPCParcelable profiloIPCParcelable = new ProfiloIPCParcelable();
        profiloIPCParcelable.A00 = iBinder;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return profiloIPCParcelable;
    }

    @Override // p000X.C0z4
    public String A01() {
        return "com.facebook.profilo.MAIN_PROCESS_STARTED_V5";
    }

    @Override // p000X.C0z4
    public String A02() {
        return "com.facebook.profilo.NON_MAIN_PROCESS_STARTED_V5";
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        int i;
        int iA01 = C0DX.A01(-232486732);
        String action = intent.getAction();
        AnonymousClass066.A00(action);
        if (action.equals("com.facebook.profilo.MAIN_PROCESS_STARTED_V5")) {
            A03(context, this.A01);
            i = -976131565;
        } else {
            i = -617955204;
        }
        C0DX.A0D(i, iA01, intent);
    }
}
