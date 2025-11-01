package p000X;

import android.os.IBinder;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import com.google.firebase.iid.zzm;

/* renamed from: X.5II, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5II {
    public final Messenger A00;
    public final zzm A01;

    public C5II(IBinder iBinder) throws RemoteException {
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if ("android.os.IMessenger".equals(interfaceDescriptor)) {
            this.A00 = new Messenger(iBinder);
            return;
        }
        if (!"com.google.android.gms.iid.IMessengerCompat".equals(interfaceDescriptor)) {
            String strValueOf = String.valueOf(interfaceDescriptor);
            Log.w("MessengerIpcClient", strValueOf.length() != 0 ? "Invalid interface descriptor: ".concat(strValueOf) : new String("Invalid interface descriptor: "));
            throw new RemoteException();
        }
        zzm zzmVar = new zzm();
        zzmVar.A00 = new Messenger(iBinder);
        this.A01 = zzmVar;
    }
}
