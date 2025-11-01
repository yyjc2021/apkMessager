package p000X;

import android.os.Parcel;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialRequestOptions;
import com.google.android.gms.fido.fido2.zzg;
import com.google.android.gms.internal.fido.zza;

/* loaded from: classes9.dex */
public final /* synthetic */ class O2Y implements OVK {
    public /* synthetic */ M8C A00;
    public /* synthetic */ PublicKeyCredentialRequestOptions A01;

    @Override // p000X.OVK
    public final void accept(Object obj, Object obj2) {
        zzg zzgVar = new zzg((AnonymousClass415) obj2);
        zza zzaVar = (zza) ((C4LL) obj).A04();
        PublicKeyCredentialRequestOptions publicKeyCredentialRequestOptions = this.A01;
        int iA03 = C0DX.A03(-371256735);
        int iA032 = C0DX.A03(-583546164);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(zzaVar.A01);
        C0DX.A09(-746055467, iA032);
        parcelObtain.writeStrongBinder(zzgVar);
        if (publicKeyCredentialRequestOptions == null) {
            parcelObtain.writeInt(0);
        } else {
            parcelObtain.writeInt(1);
            publicKeyCredentialRequestOptions.writeToParcel(parcelObtain, 0);
        }
        zzaVar.A00(parcelObtain, 2);
        C0DX.A09(1978984992, iA03);
    }
}
