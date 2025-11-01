package p000X;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.zat;
import com.google.android.gms.internal.base.zaa;
import com.google.android.gms.signin.internal.zae;
import com.google.android.gms.signin.internal.zaf;
import com.google.android.gms.signin.internal.zai;
import com.google.android.gms.signin.internal.zak;
import redex.C$StoreFenceHelper;

/* renamed from: X.M8u */
/* loaded from: classes9.dex */
public final class C46502M8u extends AbstractC63342tl implements InterfaceC50850OfM {
    public Bundle A00;
    public C34951f2 A01;
    public Integer A02;

    @Override // p000X.C4LL
    public final Bundle A03() {
        this.A0F.getPackageName();
        return this.A00;
    }

    @Override // p000X.C4LL
    public final /* synthetic */ IInterface A06(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        if (iInterfaceQueryLocalInterface instanceof zaf) {
            return iInterfaceQueryLocalInterface;
        }
        zaf zafVar = new zaf("com.google.android.gms.signin.internal.ISignInService", iBinder);
        C0DX.A09(1700845582, C0DX.A03(-1717546403));
        return zafVar;
    }

    @Override // p000X.C4LL
    public final String A07() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // p000X.C4LL
    public final String A08() {
        return "com.google.android.gms.signin.service.START";
    }

    @Override // p000X.C4LL, p000X.InterfaceC880048b
    public final boolean Crm() {
        return true;
    }

    @Override // p000X.InterfaceC50850OfM
    public final void DMw(zae zaeVar) {
        try {
            String strA00 = AbstractC76793hO.A00(251);
            Account account = new Account(strA00, "com.google");
            GoogleSignInAccount googleSignInAccountA04 = strA00.equals(account.name) ? NOG.A00(this.A0F).A04() : null;
            Integer num = this.A02;
            C1ZW.A02(num);
            int iIntValue = num.intValue();
            zat zatVar = new zat();
            zatVar.A00 = 2;
            zatVar.A02 = account;
            zatVar.A01 = iIntValue;
            zatVar.A03 = googleSignInAccountA04;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            zaa zaaVar = (zaa) A04();
            zai zaiVar = new zai();
            zaiVar.A00 = 1;
            zaiVar.A01 = zatVar;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            int iA03 = C0DX.A03(2108055427);
            Parcel parcelA00 = zaaVar.A00();
            parcelA00.writeInt(1);
            zaiVar.writeToParcel(parcelA00, 0);
            AbstractC44810L6p.A18(zaeVar, parcelA00);
            zaaVar.A02(parcelA00, 12);
            C0DX.A09(-1036543505, iA03);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                ConnectionResult connectionResult = new ConnectionResult(8, null);
                zak zakVar = new zak();
                zakVar.A00 = 1;
                zakVar.A01 = connectionResult;
                zakVar.A02 = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                zaeVar.DMt(zakVar);
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e);
            }
        }
    }
}
