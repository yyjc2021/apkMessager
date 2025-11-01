package p000X;

import android.os.Parcel;
import com.google.android.gms.auth.blockstore.RetrieveBytesRequest;
import com.google.android.gms.internal.auth_blockstore.zza;
import com.google.android.gms.internal.auth_blockstore.zzw;

/* renamed from: X.O2f */
/* loaded from: classes9.dex */
public final /* synthetic */ class C49878O2f implements OVK {
    public /* synthetic */ RetrieveBytesRequest A00;
    public /* synthetic */ C33451c1 A01;

    @Override // p000X.OVK
    public final void accept(Object obj, Object obj2) {
        zzw zzwVar = new zzw((AnonymousClass415) obj2);
        zza zzaVar = (zza) ((C4LL) obj).A04();
        RetrieveBytesRequest retrieveBytesRequest = this.A00;
        int iA03 = C0DX.A03(1776433802);
        Parcel parcelA00 = zza.A00();
        AbstractC44810L6p.A18(zzwVar, parcelA00);
        if (retrieveBytesRequest == null) {
            parcelA00.writeInt(0);
        } else {
            parcelA00.writeInt(1);
            retrieveBytesRequest.writeToParcel(parcelA00, 0);
        }
        zzaVar.A01(parcelA00, 12);
        C0DX.A09(1362986913, iA03);
    }
}
