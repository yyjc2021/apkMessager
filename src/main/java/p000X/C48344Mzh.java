package p000X;

import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ResultReceiver;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.universallinks.receiver.InstallReferrerFetchJobIntentService;
import com.google.android.finsky.externalreferrer.IGetInstallReferrerService$Stub$Proxy;
import com.google.common.collect.ImmutableMap;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.Mzh, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48344Mzh {
    public final /* synthetic */ C48081MtI A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ InstallReferrerFetchJobIntentService A02;

    public C48344Mzh(C48081MtI c48081MtI, FbUserSession fbUserSession, InstallReferrerFetchJobIntentService installReferrerFetchJobIntentService) {
        this.A02 = installReferrerFetchJobIntentService;
        this.A01 = fbUserSession;
        this.A00 = c48081MtI;
    }

    public void A00() {
        C47781Mo9 c47781Mo9;
        InstallReferrerFetchJobIntentService installReferrerFetchJobIntentService = this.A02;
        C48081MtI c48081MtI = this.A00;
        try {
            if (c48081MtI.A00 != 2 || c48081MtI.A03 == null || c48081MtI.A02 == null) {
                throw AnonymousClass001.A0P("Service not connected. Please start a connection before using the service.");
            }
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putString("package_name", c48081MtI.A01.getPackageName());
            try {
                IGetInstallReferrerService$Stub$Proxy iGetInstallReferrerService$Stub$Proxy = (IGetInstallReferrerService$Stub$Proxy) c48081MtI.A03;
                int iA03 = C0DX.A03(-1688150585);
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
                    parcelObtain.writeInt(1);
                    bundleA0G.writeToParcel(parcelObtain, 0);
                    iGetInstallReferrerService$Stub$Proxy.A00.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    Bundle bundle = parcelObtain2.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcelObtain2) : null;
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-904788255, iA03);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    String string = bundle.getString("install_referrer");
                    ImmutableMap.Builder builderA0O = C18O.A0O();
                    if (string != null && string.length() != 0) {
                        Uri uriBuild = new Uri.Builder().encodedQuery(Uri.decode(string)).build();
                        Iterator<String> it = uriBuild.getQueryParameterNames().iterator();
                        while (it.hasNext()) {
                            String strA0h = AnonymousClass001.A0h(it);
                            String queryParameter = uriBuild.getQueryParameter(strA0h);
                            if (queryParameter != null) {
                                builderA0O.put(strA0h, queryParameter);
                            }
                        }
                    }
                    ImmutableMap immutableMapA0R = AbstractC93744aC.A0R(builderA0O);
                    bundle.getLong(AbstractC22351AkC.A00(566));
                    String strA00 = AbstractC22351AkC.A00(703);
                    bundle.getLong(strA00);
                    AbstractC272018e.A05(132379);
                    C47781Mo9 c47781Mo92 = installReferrerFetchJobIntentService.A02;
                    if (c47781Mo92 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    AbstractC272018e.A05(66284);
                    C273418w.A0C(c47781Mo92.A00).markerEnd(22749031, (short) 2);
                    Bundle bundleA0G2 = C18N.A0G();
                    bundleA0G2.putString("extra_referrer_uri", AbstractC165607oQ.A1A(immutableMapA0R, "utm_campaign"));
                    bundleA0G2.putString("extra_result_deferred_deep_link", AbstractC165607oQ.A1A(immutableMapA0R, "target_uri"));
                    bundleA0G2.putLong("extra_result_referrer_click_timestamp", bundle.getLong(strA00));
                    ResultReceiver resultReceiver = installReferrerFetchJobIntentService.A00;
                    C24750yX.A0F(resultReceiver);
                    resultReceiver.send(-1, bundleA0G2);
                    c48081MtI.A00 = 3;
                    ServiceConnection serviceConnection = c48081MtI.A02;
                    if (serviceConnection != null) {
                        c48081MtI.A01.unbindService(serviceConnection);
                        c48081MtI.A02 = null;
                    }
                    c48081MtI.A03 = null;
                    InstallReferrerFetchJobIntentService.A03(installReferrerFetchJobIntentService);
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(128906760, iA03);
                    throw th;
                }
            } catch (RemoteException e) {
                AbstractC44813L6s.A1A("RemoteException getting install referrer information");
                c48081MtI.A00 = 0;
                throw e;
            }
        } catch (RemoteException unused) {
            c47781Mo9 = installReferrerFetchJobIntentService.A02;
            if (c47781Mo9 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            C273418w.A0C(c47781Mo9.A00).markerEnd(22749031, (short) 3);
        } catch (RuntimeException unused2) {
            c47781Mo9 = installReferrerFetchJobIntentService.A02;
            if (c47781Mo9 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            C273418w.A0C(c47781Mo9.A00).markerEnd(22749031, (short) 3);
        }
    }
}
