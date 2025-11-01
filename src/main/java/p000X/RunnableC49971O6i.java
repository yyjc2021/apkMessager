package p000X;

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.wearable.internal.zzfn;
import com.google.android.gms.wearable.internal.zzgp;
import com.google.android.gms.wearable.zzag;

/* renamed from: X.O6i, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final /* synthetic */ class RunnableC49971O6i implements Runnable {
    public static final String __redex_internal_original_name = "zzv";
    public /* synthetic */ zzfn A00;
    public /* synthetic */ zzgp A01;
    public /* synthetic */ zzag A02;

    @Override // java.lang.Runnable
    public final void run() {
        zzfn zzfnVar = this.A00;
        int iA03 = C0DX.A03(652419260);
        try {
            int iA032 = C0DX.A03(189960084);
            int iA033 = C0DX.A03(1595873466);
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeInterfaceToken(zzfnVar.A01);
            C0DX.A09(-2072631953, iA033);
            parcelObtain.writeInt(0);
            parcelObtain.writeByteArray(null);
            int iA034 = C0DX.A03(122668835);
            try {
                zzfnVar.A00.transact(1, parcelObtain, null, 1);
                parcelObtain.recycle();
                C0DX.A09(443049027, iA034);
                C0DX.A09(-644759487, iA032);
            } catch (Throwable th) {
                parcelObtain.recycle();
                C0DX.A09(-1262445610, iA034);
                throw th;
            }
        } catch (RemoteException e) {
            Log.e("WearableLS", "Failed to send a response back", e);
        }
        C0DX.A09(1871946065, iA03);
    }
}
