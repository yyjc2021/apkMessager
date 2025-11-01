package com.google.android.gms.internal.play_billing;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p000X.AbstractC44812L6r;
import p000X.C0DX;
import p000X.NNw;

/* loaded from: classes9.dex */
public final class zzq implements IInterface, zzs {
    public final IBinder A00;

    public zzq(IBinder iBinder) {
        this("com.android.vending.billing.IInAppBillingService", iBinder);
        C0DX.A09(-54439185, C0DX.A03(-1240290399));
    }

    public static Bundle A00(Parcel parcel, zzq zzqVar, int i) {
        Parcel parcelA03 = zzqVar.A03(parcel, i);
        Bundle bundle = (Bundle) NNw.A00(parcelA03, Bundle.CREATOR);
        parcelA03.recycle();
        return bundle;
    }

    public static void A01(Parcel parcel, String str, int i) {
        parcel.writeInt(i);
        parcel.writeString("com.facebook.orca");
        parcel.writeString(str);
    }

    private final Parcel A02() {
        int iA03 = C0DX.A03(-1274318119);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken("com.android.vending.billing.IInAppBillingService");
        C0DX.A09(-795885213, iA03);
        return parcelObtain;
    }

    private final Parcel A03(Parcel parcel, int i) {
        int iA03 = C0DX.A03(191137988);
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                AbstractC44812L6r.A1J(this.A00, parcel, parcelObtain, i);
                parcel.recycle();
                C0DX.A09(1188140812, iA03);
                return parcelObtain;
            } catch (RuntimeException e) {
                parcelObtain.recycle();
                C0DX.A09(1426428882, iA03);
                throw e;
            }
        } catch (Throwable th) {
            parcel.recycle();
            C0DX.A09(1628576773, iA03);
            throw th;
        }
    }

    private final void A04(Parcel parcel) {
        int iA03 = C0DX.A03(392477384);
        Parcel parcelObtain = Parcel.obtain();
        try {
            AbstractC44812L6r.A1J(this.A00, parcel, parcelObtain, 1301);
            parcel.recycle();
            parcelObtain.recycle();
            C0DX.A09(-518716256, iA03);
        } catch (Throwable th) {
            parcel.recycle();
            parcelObtain.recycle();
            C0DX.A09(-1956641975, iA03);
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzs
    public final int DNe(String str) {
        int iA03 = C0DX.A03(-638272200);
        Parcel parcelA02 = A02();
        A01(parcelA02, str, 3);
        Parcel parcelA03 = A03(parcelA02, 5);
        int i = parcelA03.readInt();
        parcelA03.recycle();
        C0DX.A09(-1484769603, iA03);
        return i;
    }

    @Override // com.google.android.gms.internal.play_billing.zzs
    public final int DNz(Bundle bundle, String str, int i) {
        int iA03 = C0DX.A03(-1198202798);
        Parcel parcelA02 = A02();
        A01(parcelA02, str, i);
        NNw.A02(parcelA02, bundle);
        Parcel parcelA03 = A03(parcelA02, 10);
        int i2 = parcelA03.readInt();
        parcelA03.recycle();
        C0DX.A09(72009387, iA03);
        return i2;
    }

    @Override // com.google.android.gms.internal.play_billing.zzs
    public final Bundle DO6(Bundle bundle, String str) {
        int iA03 = C0DX.A03(1246135016);
        Parcel parcelA02 = A02();
        A01(parcelA02, str, 9);
        NNw.A02(parcelA02, bundle);
        Bundle bundleA00 = A00(parcelA02, this, 902);
        C0DX.A09(152304438, iA03);
        return bundleA00;
    }

    @Override // com.google.android.gms.internal.play_billing.zzs
    public final Bundle DOE(Bundle bundle, String str) {
        int iA03 = C0DX.A03(272557791);
        Parcel parcelA02 = A02();
        A01(parcelA02, str, 9);
        NNw.A02(parcelA02, bundle);
        Bundle bundleA00 = A00(parcelA02, this, 12);
        C0DX.A09(1058619827, iA03);
        return bundleA00;
    }

    @Override // com.google.android.gms.internal.play_billing.zzs
    public final Bundle DOK(String str, String str2) {
        int iA03 = C0DX.A03(-1307383102);
        Parcel parcelA02 = A02();
        A01(parcelA02, str, 3);
        parcelA02.writeString(str2);
        parcelA02.writeString(null);
        Bundle bundleA00 = A00(parcelA02, this, 3);
        C0DX.A09(-364791396, iA03);
        return bundleA00;
    }

    @Override // com.google.android.gms.internal.play_billing.zzs
    public final Bundle DOO(Bundle bundle, String str, String str2, int i) {
        int iA03 = C0DX.A03(970179152);
        Parcel parcelA02 = A02();
        A01(parcelA02, str, i);
        parcelA02.writeString(str2);
        parcelA02.writeString(null);
        NNw.A02(parcelA02, bundle);
        Bundle bundleA00 = A00(parcelA02, this, 8);
        C0DX.A09(-1636542717, iA03);
        return bundleA00;
    }

    @Override // com.google.android.gms.internal.play_billing.zzs
    public final Bundle DOV(String str, String str2, Bundle bundle) {
        int iA03 = C0DX.A03(1867122103);
        Parcel parcelA02 = A02();
        A01(parcelA02, str, 6);
        parcelA02.writeString(str2);
        NNw.A02(parcelA02, bundle);
        Bundle bundleA00 = A00(parcelA02, this, 9);
        C0DX.A09(-2143232390, iA03);
        return bundleA00;
    }

    @Override // com.google.android.gms.internal.play_billing.zzs
    public final Bundle DOY(String str, String str2) {
        int iA03 = C0DX.A03(-744358610);
        Parcel parcelA02 = A02();
        A01(parcelA02, str, 3);
        parcelA02.writeString(str2);
        Bundle bundleA00 = A00(parcelA02, this, 4);
        C0DX.A09(1149163865, iA03);
        return bundleA00;
    }

    @Override // com.google.android.gms.internal.play_billing.zzs
    public final Bundle DOc(Bundle bundle, String str, String str2, int i) {
        int iA03 = C0DX.A03(277151362);
        Parcel parcelA02 = A02();
        A01(parcelA02, str, i);
        parcelA02.writeString(str2);
        NNw.A02(parcelA02, bundle);
        Bundle bundleA00 = A00(parcelA02, this, 11);
        C0DX.A09(1936986514, iA03);
        return bundleA00;
    }

    @Override // com.google.android.gms.internal.play_billing.zzs
    public final Bundle DOf(Bundle bundle, String str) {
        int iA03 = C0DX.A03(-1186087047);
        Parcel parcelA02 = A02();
        A01(parcelA02, str, 3);
        NNw.A02(parcelA02, bundle);
        Bundle bundleA00 = A00(parcelA02, this, 2);
        C0DX.A09(250668223, iA03);
        return bundleA00;
    }

    @Override // com.google.android.gms.internal.play_billing.zzs
    public final Bundle DOi(Bundle bundle, Bundle bundle2, String str, int i) {
        int iA03 = C0DX.A03(1543223846);
        Parcel parcelA02 = A02();
        A01(parcelA02, str, i);
        NNw.A02(parcelA02, bundle);
        NNw.A02(parcelA02, bundle2);
        Bundle bundleA00 = A00(parcelA02, this, 901);
        C0DX.A09(-2333570, iA03);
        return bundleA00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.play_billing.zzs
    public final void DOn(Bundle bundle, zzj zzjVar) {
        int iA03 = C0DX.A03(-1126904459);
        Parcel parcelA02 = A02();
        parcelA02.writeInt(18);
        parcelA02.writeString("com.facebook.orca");
        NNw.A02(parcelA02, bundle);
        parcelA02.writeStrongBinder(zzjVar);
        A04(parcelA02);
        C0DX.A09(2041077629, iA03);
    }

    @Override // com.google.android.gms.internal.play_billing.zzs
    public final int DOx(int i, String str) {
        int iA03 = C0DX.A03(1533316962);
        Parcel parcelA02 = A02();
        A01(parcelA02, str, i);
        Parcel parcelA03 = A03(parcelA02, 1);
        int i2 = parcelA03.readInt();
        parcelA03.recycle();
        C0DX.A09(1329997573, iA03);
        return i2;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        int iA03 = C0DX.A03(-484911195);
        IBinder iBinder = this.A00;
        C0DX.A09(631168460, iA03);
        return iBinder;
    }

    public zzq(String str, IBinder iBinder) {
        int iA03 = C0DX.A03(678282863);
        this.A00 = iBinder;
        C0DX.A09(-1496362575, iA03);
    }
}
