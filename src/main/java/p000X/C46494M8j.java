package p000X;

import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.common.Feature;
import com.google.android.gms.internal.p137authapiphone.zzk;
import redex.C$StoreFenceHelper;

/* renamed from: X.M8j, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46494M8j extends AbstractC63342tl {
    @Override // p000X.C4LL
    public final /* synthetic */ IInterface A06(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        if (iInterfaceQueryLocalInterface instanceof zzk) {
            return iInterfaceQueryLocalInterface;
        }
        zzk zzkVar = new zzk();
        int iA03 = C0DX.A03(-1128324677);
        zzkVar.A00 = iBinder;
        zzkVar.A01 = "com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService";
        C0DX.A09(531508785, iA03);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C0DX.A09(320352559, C0DX.A03(1811029009));
        return zzkVar;
    }

    @Override // p000X.C4LL
    public final String A07() {
        return "com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService";
    }

    @Override // p000X.C4LL
    public final String A08() {
        return "com.google.android.gms.auth.api.phone.service.SmsRetrieverApiService.START";
    }

    @Override // p000X.C4LL
    public final boolean A0A() {
        return true;
    }

    @Override // p000X.C4LL
    public final Feature[] A0B() {
        return AbstractC47625MlU.A05;
    }
}
