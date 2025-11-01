package p000X;

import android.accounts.Account;
import android.os.Bundle;
import android.os.Parcel;
import com.google.android.gms.internal.auth.zza;
import com.google.android.gms.internal.auth.zzw;

/* renamed from: X.O2g, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final /* synthetic */ class C49879O2g implements OVK {
    public /* synthetic */ Account A00;
    public /* synthetic */ Bundle A01;
    public /* synthetic */ M8D A02;
    public /* synthetic */ String A03;

    @Override // p000X.OVK
    public final void accept(Object obj, Object obj2) {
        zza zzaVar = (zza) ((C4LL) obj).A04();
        zzw zzwVar = new zzw((AnonymousClass415) obj2);
        Account account = this.A00;
        String str = this.A03;
        Bundle bundle = this.A01;
        int iA03 = C0DX.A03(1258638941);
        Parcel parcelA00 = zzaVar.A00();
        AbstractC44810L6p.A18(zzwVar, parcelA00);
        NHV.A00(parcelA00, account);
        parcelA00.writeString(str);
        NHV.A00(parcelA00, bundle);
        zzaVar.A02(parcelA00, 1);
        C0DX.A09(1270717686, iA03);
    }
}
