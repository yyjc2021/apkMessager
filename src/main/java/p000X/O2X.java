package p000X;

import android.os.Parcel;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialCreationOptions;
import com.google.android.gms.fido.fido2.zzf;
import com.google.android.gms.internal.fido.zza;

/* loaded from: classes9.dex */
public final /* synthetic */ class O2X implements OVK {
    public /* synthetic */ M8C A00;
    public /* synthetic */ PublicKeyCredentialCreationOptions A01;

    @Override // p000X.OVK
    public final void accept(Object obj, Object obj2) {
        zzf zzfVar = new zzf((AnonymousClass415) obj2);
        zza zzaVar = (zza) ((C4LL) obj).A04();
        PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptions = this.A01;
        int iA03 = C0DX.A03(1408861356);
        int iA032 = C0DX.A03(-583546164);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(zzaVar.A01);
        C0DX.A09(-746055467, iA032);
        parcelObtain.writeStrongBinder(zzfVar);
        if (publicKeyCredentialCreationOptions == null) {
            parcelObtain.writeInt(0);
        } else {
            parcelObtain.writeInt(1);
            publicKeyCredentialCreationOptions.writeToParcel(parcelObtain, 0);
        }
        zzaVar.A00(parcelObtain, 1);
        C0DX.A09(-947669095, iA03);
    }
}
