package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.facebook.account.login.helper.credentialmanager.SignInWithGoogleFetchHelper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.vision.zzk;
import com.google.android.gms.internal.vision.zzl;
import com.google.android.gms.internal.vision.zzn;
import com.google.android.gms.internal.vision.zzo;
import com.google.android.gms.internal.vision.zzp;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class MYE {
    public Context A00;
    public zzk A01;
    public Object A02;
    public Object A03;
    public String A04;
    public String A05;
    public String A06;
    public boolean A07;
    public boolean A08;

    public final Object A00() {
        Object obj;
        C48737NPs c48737NPsA05;
        IInterface iInterface;
        zzl zzlVar;
        synchronized (this.A02) {
            obj = this.A03;
            if (obj == null) {
                try {
                    c48737NPsA05 = C48737NPs.A05(this.A00, C48737NPs.A08, this.A05);
                } catch (C46679MLh unused) {
                    String str = this.A06;
                    String str2 = String.format("%s.%s", "com.google.android.gms.vision", str);
                    try {
                        c48737NPsA05 = C48737NPs.A05(this.A00, C48737NPs.A0A, str2);
                    } catch (C46679MLh e) {
                        Object[] objArr = {str2};
                        if (Log.isLoggable("Vision", 6)) {
                            boolean zIsLoggable = Log.isLoggable("Vision", 3);
                            String str3 = String.format("Error loading optional module %s", objArr);
                            if (zIsLoggable) {
                                Log.e("Vision", str3, e);
                            } else {
                                String strValueOf = String.valueOf(e);
                                StringBuilder sbA0k = AbstractC44813L6s.A0k(C18O.A04(str3) + 2, C18O.A04(strValueOf));
                                sbA0k.append(str3);
                                Log.e("Vision", C18P.A0n(": ", strValueOf, sbA0k));
                            }
                        }
                        if (!this.A07) {
                            Intent intentA03 = AbstractC76803hP.A03();
                            intentA03.setClassName(SignInWithGoogleFetchHelper.PROVIDER_PACKAGE, "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
                            intentA03.putExtra("com.google.android.gms.vision.DEPENDENCIES", str);
                            intentA03.setAction("com.google.android.gms.vision.DEPENDENCY");
                            this.A00.sendBroadcast(intentA03);
                            this.A07 = true;
                        }
                        c48737NPsA05 = null;
                    }
                }
                if (c48737NPsA05 != null) {
                    try {
                        Context context = this.A00;
                        IBinder iBinderA09 = c48737NPsA05.A09("com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator");
                        zzl zzlVar2 = null;
                        zzlVar2 = null;
                        if (iBinderA09 != null) {
                            IInterface iInterfaceQueryLocalInterface = iBinderA09.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator");
                            if (iInterfaceQueryLocalInterface instanceof zzn) {
                                IInterface iInterface2 = (zzn) iInterfaceQueryLocalInterface;
                                iInterface = iInterface2;
                                if (iInterface2 != null) {
                                }
                            } else {
                                zzp zzpVar = new zzp();
                                int iA03 = C0DX.A03(-1638587878);
                                zzpVar.A00 = iBinderA09;
                                zzpVar.A01 = "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator";
                                C0DX.A09(-1751965058, iA03);
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                C0DX.A09(-237881695, C0DX.A03(-420278230));
                                iInterface = zzpVar;
                            }
                            ObjectWrapper objectWrapper = new ObjectWrapper(context);
                            zzk zzkVar = this.A01;
                            C1ZW.A02(zzkVar);
                            zzp zzpVar2 = (zzp) iInterface;
                            int iA032 = C0DX.A03(996171622);
                            Parcel parcelA00 = zzpVar2.A00();
                            AbstractC44810L6p.A18(objectWrapper, parcelA00);
                            if (zzkVar == null) {
                                parcelA00.writeInt(0);
                            } else {
                                parcelA00.writeInt(1);
                                zzkVar.writeToParcel(parcelA00, 0);
                            }
                            Parcel parcelA01 = zzpVar2.A01(parcelA00);
                            IBinder strongBinder = parcelA01.readStrongBinder();
                            if (strongBinder == null) {
                                zzlVar = null;
                            } else {
                                IInterface iInterfaceQueryLocalInterface2 = strongBinder.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
                                if (iInterfaceQueryLocalInterface2 instanceof zzl) {
                                    zzlVar = (zzl) iInterfaceQueryLocalInterface2;
                                } else {
                                    zzo zzoVar = new zzo();
                                    int iA033 = C0DX.A03(-1638587878);
                                    zzoVar.A00 = strongBinder;
                                    zzoVar.A01 = "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector";
                                    C0DX.A09(-1751965058, iA033);
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    C0DX.A09(145437329, C0DX.A03(55434940));
                                    zzlVar = zzoVar;
                                }
                            }
                            parcelA01.recycle();
                            C0DX.A09(-1837134743, iA032);
                            zzlVar2 = zzlVar;
                        }
                        this.A03 = zzlVar2;
                    } catch (C46679MLh | RemoteException e2) {
                        Log.e(this.A04, "Error creating remote native handle", e2);
                    }
                }
                boolean z = this.A08;
                if (!z && this.A03 == null) {
                    Log.w(this.A04, "Native handle not yet available. Reverting to no-op handle.");
                    this.A08 = true;
                } else if (z && this.A03 != null) {
                    Log.w(this.A04, "Native handle is now available.");
                }
                obj = this.A03;
            }
        }
        return obj;
    }
}
