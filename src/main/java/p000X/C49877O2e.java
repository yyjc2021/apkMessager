package p000X;

import android.os.Parcel;
import com.google.android.gms.auth.blockstore.StoreBytesData;
import com.google.android.gms.internal.auth_blockstore.zza;
import com.google.android.gms.internal.auth_blockstore.zzv;

/* renamed from: X.O2e */
/* loaded from: classes9.dex */
public final /* synthetic */ class C49877O2e implements OVK {
    public /* synthetic */ StoreBytesData A00;
    public /* synthetic */ C33451c1 A01;

    @Override // p000X.OVK
    public final void accept(Object obj, Object obj2) {
        zzv zzvVar = new zzv((AnonymousClass415) obj2);
        zza zzaVar = (zza) ((C4LL) obj).A04();
        StoreBytesData storeBytesData = this.A00;
        int iA03 = C0DX.A03(-1420689959);
        Parcel parcelA00 = zza.A00();
        AbstractC44810L6p.A18(zzvVar, parcelA00);
        if (storeBytesData == null) {
            parcelA00.writeInt(0);
        } else {
            parcelA00.writeInt(1);
            storeBytesData.writeToParcel(parcelA00, 0);
        }
        zzaVar.A01(parcelA00, 10);
        C0DX.A09(1116490358, iA03);
    }
}
