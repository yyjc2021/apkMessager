package p000X;

import android.os.Parcel;
import com.google.android.gms.internal.p137authapiphone.zza;
import com.google.android.gms.internal.p137authapiphone.zzai;

/* loaded from: classes9.dex */
public final /* synthetic */ class O2S implements OVK {
    public /* synthetic */ M8A A00;

    @Override // p000X.OVK
    public final void accept(Object obj, Object obj2) {
        zza zzaVar = (zza) ((C4LL) obj).A04();
        zzai zzaiVar = new zzai((AnonymousClass415) obj2);
        int iA03 = C0DX.A03(-839998888);
        int iA032 = C0DX.A03(1701337753);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(zzaVar.A01);
        C0DX.A09(-1514507378, iA032);
        AbstractC44810L6p.A18(zzaiVar, parcelObtain);
        int iA033 = C0DX.A03(-846835758);
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            AbstractC44812L6r.A1J(zzaVar.A00, parcelObtain, parcelObtain2, 1);
            parcelObtain.recycle();
            parcelObtain2.recycle();
            C0DX.A09(453442877, iA033);
            C0DX.A09(1050865251, iA03);
        } catch (Throwable th) {
            parcelObtain.recycle();
            parcelObtain2.recycle();
            C0DX.A09(221639151, iA033);
            throw th;
        }
    }
}
