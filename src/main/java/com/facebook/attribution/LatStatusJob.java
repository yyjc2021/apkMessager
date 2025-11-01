package com.facebook.attribution;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import com.facebook.account.login.helper.credentialmanager.SignInWithGoogleFetchHelper;
import com.facebook.attribution.AttributionState;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.inject.FbInjector;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.profilo.provider.constants.ExternalProvider;
import com.facebook.profilo.provider.constants.ExternalProviders;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GoogleApiAvailability;
import java.io.IOException;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;
import p000X.AbstractC105824yC;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C02P;
import p000X.C09J;
import p000X.C0M4;
import p000X.C105834yD;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1CO;
import p000X.C1OD;
import p000X.C1QL;
import p000X.C1UK;
import p000X.C1Vd;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C30841Pv;
import p000X.C30851Pw;
import p000X.C3M9;
import p000X.C46470M7i;
import p000X.C62112rg;
import p000X.C7Z9;
import p000X.InterfaceC17960lN;
import p000X.InterfaceC89084Dk;
import p000X.InterfaceC93664a3;
import p000X.MMB;
import p000X.ServiceConnectionC158157bL;

/* loaded from: classes4.dex */
public final class LatStatusJob {
    public final C0M4 A04 = C271818c.A00(65648);
    public final C0M4 A05 = C271918d.A00(49604);
    public final C0M4 A03 = AbstractC93744aC.A0H();
    public final Context A02 = FbInjector.A00();
    public final C02P A00 = (C02P) AbstractC93734aB.A11();
    public final C0M4 A01 = C271818c.A00(67028);

    /* JADX WARN: Code restructure failed: missing block: B:214:0x0237, code lost:
    
        if (r6 != null) goto L220;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:250:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:306:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(LatStatusJob latStatusJob, final FbUserSession fbUserSession) {
        String str;
        Boolean bool;
        Cursor cursorA01;
        String installerPackageName;
        C62112rg c62112rgA0K;
        AttributionState attributionState;
        ViewerContext viewerContextAx1 = ((InterfaceC89084Dk) latStatusJob.A04.get()).Ax1();
        if (viewerContextAx1 == ViewerContext.A01) {
            return;
        }
        try {
            long j = Long.parseLong(viewerContextAx1.mUserId);
            int iA00 = C1Vd.A00(AbstractC105824yC.A00, C1CO.A08(), 1);
            if (iA00 < 1) {
                iA00 = 1;
            }
            C105834yD c105834yD = (C105834yD) latStatusJob.A05.get();
            Context applicationContext = latStatusJob.A02.getApplicationContext();
            final InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) latStatusJob.A03.get();
            InterfaceC93664a3 interfaceC93664a3 = new InterfaceC93664a3(fbUserSession, interfaceC17960lN) { // from class: X.4yE
                public static final String __redex_internal_original_name = "AttributionIdUpdate";
                public final InterfaceC17960lN A00;
                public final FbUserSession A01;

                {
                    this.A01 = fbUserSession;
                    this.A00 = interfaceC17960lN;
                }

                @Override // p000X.InterfaceC93664a3
                public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
                    C7Z9 c7z9 = (C7Z9) obj;
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    arrayListA0t.add(new BasicNameValuePair("attribution", c7z9.A02));
                    arrayListA0t.add(new BasicNameValuePair("fb_device", c7z9.A07));
                    arrayListA0t.add(new BasicNameValuePair("family_device_id", c7z9.A03));
                    arrayListA0t.add(new BasicNameValuePair("gms_advertiser_id", c7z9.A01.A00));
                    arrayListA0t.add(new BasicNameValuePair("tracking_enabled", Boolean.toString(!r3.A01)));
                    arrayListA0t.add(new BasicNameValuePair("gms_interop_fix", Boolean.toString(c7z9.A08)));
                    arrayListA0t.add(new BasicNameValuePair("previous_advertising_id", c7z9.A06));
                    String str2 = c7z9.A05;
                    if (str2 != null) {
                        arrayListA0t.add(new BasicNameValuePair("oxygen_attribution", str2));
                    }
                    String str3 = c7z9.A04;
                    if (str3 != null) {
                        arrayListA0t.add(new BasicNameValuePair("fb4a_last_installer_package_name", str3));
                    }
                    C864640t c864640t = new C864640t();
                    c864640t.A0D = "postNewAttributionId";
                    c864640t.A0E = "POST";
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append(c7z9.A00);
                    sbA0k.append("/");
                    c864640t.A0F = AnonymousClass001.A0e("attributions", sbA0k);
                    c864640t.A0J = arrayListA0t;
                    c864640t.A06 = C0RG.A01;
                    return c864640t.A01();
                }

                @Override // p000X.InterfaceC93664a3
                public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
                    AbstractC38141kx abstractC38141kxA0G;
                    C7Z9 c7z9 = (C7Z9) obj;
                    AbstractC38141kx abstractC38141kxA01 = c867842a.A01();
                    boolean zA0R = false;
                    if (abstractC38141kxA01 != null && (abstractC38141kxA0G = abstractC38141kxA01.A0G("should_relay_android_id")) != null) {
                        zA0R = abstractC38141kxA0G.A0R();
                    }
                    return new AttributionState(Boolean.valueOf(!r0.A01), c7z9.A02, c7z9.A01.A00, c7z9.A00, this.A00.now(), zA0R);
                }
            };
            boolean z = latStatusJob.A00.ordinal() == 1;
            c105834yD.A00 = iA00;
            C0M4 c0m4 = c105834yD.A02;
            C0M4 c0m42 = ((AttributionStateSerializer) c0m4.get()).A00;
            AttributionState attributionState2 = null;
            String strBGI = ((FbSharedPreferences) c0m42.get()).BGI(AttributionStateSerializer.A00("AttributionId"), null);
            long jAxM = ((FbSharedPreferences) c0m42.get()).AxM(AttributionStateSerializer.A00("UserId"), -1L);
            long jAxM2 = ((FbSharedPreferences) c0m42.get()).AxM(AttributionStateSerializer.A00("Timestamp"), -1L);
            boolean zAc7 = ((FbSharedPreferences) c0m42.get()).Ac7(AttributionStateSerializer.A00("ExposeAndroidId"), false);
            String strBGI2 = ((FbSharedPreferences) c0m42.get()).BGI(AttributionStateSerializer.A00("PreviousAdvertisingId"), null);
            Boolean boolAsBooleanObject = ((FbSharedPreferences) c0m42.get()).AcA(AttributionStateSerializer.A00("IsTrackingEnabled")).asBooleanObject();
            boolean zIsEmpty = TextUtils.isEmpty(strBGI);
            boolean z2 = zIsEmpty;
            if (!zIsEmpty) {
                int i = (jAxM > (-1L) ? 1 : (jAxM == (-1L) ? 0 : -1));
                z2 = i;
                if (i != 0) {
                    int i2 = (jAxM2 > (-1L) ? 1 : (jAxM2 == (-1L) ? 0 : -1));
                    z2 = i2;
                    if (i2 != 0) {
                        attributionState2 = new AttributionState(boolAsBooleanObject, strBGI, strBGI2, jAxM, jAxM2, zAc7);
                        z2 = i2;
                    }
                }
            }
            String strA03 = ((C30851Pw) c105834yD.A06.get()).A03();
            str = "";
            String strA04 = ((C30841Pv) c105834yD.A04.get()).A04(C1QL.A0r);
            if (strA04 == null) {
                strA04 = "";
            }
            if (attributionState2 != null) {
                String str2 = attributionState2.A04;
                str = str2 != null ? str2 : "";
                bool = attributionState2.A02;
            } else {
                bool = null;
            }
            int iA05 = GoogleApiAvailability.A00.A05(applicationContext, 12451000);
            AdvertisingIdClient.Info infoA00 = null;
            ServiceConnectionC158157bL serviceConnectionC158157bL = z2;
            if (iA05 == 0) {
                try {
                    infoA00 = AdvertisingIdClient.A00(applicationContext);
                    serviceConnectionC158157bL = z2;
                } catch (C46470M7i | MMB | IOException e) {
                    C105834yD.A00(c105834yD, e, "Failure while using Google Mobile Service sdk to read advertising id.", 3);
                    serviceConnectionC158157bL = e;
                }
            }
            boolean z3 = false;
            Cursor cursor = serviceConnectionC158157bL;
            if (infoA00 == null) {
                try {
                    serviceConnectionC158157bL = new ServiceConnectionC158157bL();
                    Intent intentA08 = AnonymousClass001.A08("com.google.android.gms.ads.identifier.service.START");
                    intentA08.setPackage(SignInWithGoogleFetchHelper.PROVIDER_PACKAGE);
                    if (applicationContext.bindService(intentA08, serviceConnectionC158157bL, 513)) {
                        try {
                            if (serviceConnectionC158157bL.A01.compareAndSet(true, true)) {
                                throw AnonymousClass001.A0P("Binder already consumed");
                            }
                            Object objTake = serviceConnectionC158157bL.A00.take();
                            C24750yX.A0C(objTake);
                            IBinder iBinder = (IBinder) objTake;
                            C24750yX.A0G(iBinder, 1);
                            ExternalProvider externalProvider = ExternalProviders.A07;
                            externalProvider.A00().A00(256, 6, 22, -2128714281, externalProvider.A00().A00(256, 6, 21, 1751764136, 0, 0L), 0L);
                            int iA002 = externalProvider.A00().A00(256, 6, 21, 383815394, 0, 0L);
                            Parcel parcelObtain = Parcel.obtain();
                            C24750yX.A0C(parcelObtain);
                            Parcel parcelObtain2 = Parcel.obtain();
                            C24750yX.A0C(parcelObtain2);
                            try {
                                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                                iBinder.transact(1, parcelObtain, parcelObtain2, 0);
                                parcelObtain2.readException();
                                String string = parcelObtain2.readString();
                                parcelObtain2.recycle();
                                parcelObtain.recycle();
                                externalProvider.A00().A00(256, 6, 22, -1531222204, iA002, 0L);
                                int iA003 = externalProvider.A00().A00(256, 6, 21, 2132521693, 0, 0L);
                                Parcel parcelObtain3 = Parcel.obtain();
                                C24750yX.A0C(parcelObtain3);
                                Parcel parcelObtain4 = Parcel.obtain();
                                C24750yX.A0C(parcelObtain4);
                                try {
                                    parcelObtain3.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                                    parcelObtain3.writeInt(1);
                                    iBinder.transact(2, parcelObtain3, parcelObtain4, 0);
                                    parcelObtain4.readException();
                                    boolean z4 = parcelObtain4.readInt() != 0;
                                    parcelObtain4.recycle();
                                    parcelObtain3.recycle();
                                    externalProvider.A00().A00(256, 6, 22, 367081637, iA003, 0L);
                                    AdvertisingIdClient.Info info = new AdvertisingIdClient.Info(string, z4);
                                    z3 = true;
                                    try {
                                        applicationContext.unbindService(serviceConnectionC158157bL);
                                        infoA00 = info;
                                        cursor = serviceConnectionC158157bL;
                                    } catch (RemoteException | InterruptedException e2) {
                                        e = e2;
                                        infoA00 = info;
                                        C105834yD.A00(c105834yD, e, "Failure acquiring Google Mobile Service id via interop.", 4);
                                        cursor = serviceConnectionC158157bL;
                                    }
                                } catch (Throwable th) {
                                    parcelObtain4.recycle();
                                    parcelObtain3.recycle();
                                    externalProvider.A00().A00(256, 6, 22, 231815262, iA003, 0L);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                parcelObtain2.recycle();
                                parcelObtain.recycle();
                                externalProvider.A00().A00(256, 6, 22, 1412556162, iA002, 0L);
                                throw th2;
                            }
                        } catch (Throwable th3) {
                            applicationContext.unbindService(serviceConnectionC158157bL);
                            throw th3;
                        }
                    }
                } catch (RemoteException | InterruptedException e3) {
                    e = e3;
                }
                if (C105834yD.A01(c105834yD, 2)) {
                    C105834yD.A00(c105834yD, null, "Fail to get advertising info.", 2);
                    return;
                }
                return;
            }
            if (attributionState2 != null && bool != null && attributionState2.A01 == j && infoA00.A01 != bool.booleanValue() && infoA00.A00.equals(attributionState2.A04)) {
                if (((InterfaceC17960lN) c105834yD.A03.get()).now() <= attributionState2.A00 + (iA00 * 3600000)) {
                    return;
                }
            }
            c0m4.get();
            String strA0e = C18O.A0e();
            C0M4 c0m43 = c105834yD.A01;
            C3M9 c3m9 = (C3M9) c0m43.get();
            String string2 = null;
            try {
                try {
                    cursorA01 = C09J.A01((ContentResolver) c3m9.A01.get(), C3M9.A04, null, null, null, null, 213707783);
                } catch (Exception e4) {
                    e = e4;
                    cursorA01 = null;
                } catch (Throwable th4) {
                    throw th4;
                }
                if (cursorA01 != null) {
                    try {
                        boolean zMoveToFirst = cursorA01.moveToFirst();
                        cursor = cursorA01;
                        if (zMoveToFirst) {
                            int columnIndex = cursorA01.getColumnIndex(C18M.A00(956));
                            cursor = cursorA01;
                            if (columnIndex >= 0) {
                                string2 = cursorA01.getString(columnIndex);
                                cursor = cursorA01;
                            }
                        }
                    } catch (Exception e5) {
                        e = e5;
                        C18N.A0I(c3m9.A02).softReport(AnonymousClass001.A0Y(c3m9), "Failure acquiring oxygen attribution.", e);
                        cursor = cursorA01;
                        if (cursorA01 != null) {
                            cursor.close();
                        }
                        installerPackageName = ((PackageManager) ((C3M9) c0m43.get()).A03.get()).getInstallerPackageName("com.facebook.katana");
                        C7Z9 c7z9 = new C7Z9(infoA00, strA0e, str, strA03, strA04, string2, installerPackageName, j, z3);
                        if (!z) {
                        }
                        Integer numValueOf = Integer.valueOf(iA05);
                        c62112rgA0K = AbstractC93734aB.A0K(!C18N.A1X(C1CO.A08(), 36314485358928356L) ? C1OD.A03 : C1OD.A02, AbstractC93754aD.A0K(), "ads_tracking_status");
                        if (c62112rgA0K.isSampled()) {
                        }
                    }
                    cursor.close();
                }
                try {
                    installerPackageName = ((PackageManager) ((C3M9) c0m43.get()).A03.get()).getInstallerPackageName("com.facebook.katana");
                } catch (Exception unused) {
                    installerPackageName = null;
                }
                C7Z9 c7z92 = new C7Z9(infoA00, strA0e, str, strA03, strA04, string2, installerPackageName, j, z3);
                if (!z) {
                    try {
                        attributionState = (AttributionState) ((C1UK) c105834yD.A05.get()).A08(interfaceC93664a3, c7z92);
                    } catch (Exception e6) {
                        C105834yD.A00(c105834yD, e6, "Failure while creating and sending attribution state through AttributionIdUpdate.", 5);
                    }
                    if (attributionState != null) {
                        ((AttributionStateSerializer) c0m4.get()).A02(attributionState);
                    } else {
                        ((AttributionStateSerializer) c0m4.get()).A02(new AttributionState(Boolean.valueOf(!r2.A01), c7z92.A02, c7z92.A01.A00, c7z92.A00, C18P.A0D(c105834yD.A03), false));
                    }
                }
                Integer numValueOf2 = Integer.valueOf(iA05);
                c62112rgA0K = AbstractC93734aB.A0K(!C18N.A1X(C1CO.A08(), 36314485358928356L) ? C1OD.A03 : C1OD.A02, AbstractC93754aD.A0K(), "ads_tracking_status");
                if (c62112rgA0K.isSampled()) {
                    return;
                }
                c62112rgA0K.A7f("advertiser_id", infoA00.A00);
                c62112rgA0K.A5N("tracking_enabled", Boolean.valueOf(!infoA00.A01));
                c62112rgA0K.A7f("google_play_service_installation", numValueOf2 != null ? numValueOf2.toString() : null);
                if (!C18N.A1X(C1CO.A08(), 36314485358666211L)) {
                    c62112rgA0K.A7f("previous_advertiser_id", str);
                }
                c62112rgA0K.Beo();
                AttributionStateSerializer attributionStateSerializer = (AttributionStateSerializer) c0m4.get();
                AttributionStateSerializer.A01(attributionStateSerializer, 2);
                AttributionStateSerializer.A01(attributionStateSerializer, 3);
                AttributionStateSerializer.A01(attributionStateSerializer, 4);
                AttributionStateSerializer.A01(attributionStateSerializer, 5);
            } finally {
            }
        } catch (NumberFormatException unused2) {
        }
    }
}
