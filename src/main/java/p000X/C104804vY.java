package p000X;

import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.RemoteException;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.4vY */
/* loaded from: classes4.dex */
public final class C104804vY {
    public static final List A06 = Arrays.asList("app_install", "registration_start", "registration_complete", "login", "thread_list_visible");
    public final Context A00;
    public final C35291fi A01;
    public final FbSharedPreferences A04;
    public final InterfaceC88614Az A05;
    public final C0M4 A03 = new C271918d(49424);
    public final C4BJ A02 = (C4BJ) C272118f.A01(66262);

    public C104804vY() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C35291fi c35291fi = (C35291fi) C272118f.A01(65723);
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) C272118f.A01(65663);
        InterfaceC88614Az interfaceC88614Az = (InterfaceC88614Az) C272118f.A01(147528);
        this.A00 = contextA00;
        this.A01 = c35291fi;
        this.A04 = fbSharedPreferences;
        this.A05 = interfaceC88614Az;
    }

    public void A00(final FbUserSession fbUserSession, final String str) {
        this.A05.DDo(C0RG.A0C, C0RG.A01, new Runnable() { // from class: X.4vZ
            public static final String __redex_internal_original_name = "NewPlatformLogger$1";

            /* JADX WARN: Removed duplicated region for block: B:22:0x0072 A[Catch: Exception -> 0x0121, TryCatch #2 {Exception -> 0x0121, blocks: (B:7:0x0032, B:9:0x003b, B:11:0x0046, B:12:0x004a, B:14:0x0057, B:16:0x005b, B:18:0x0069, B:36:0x00bc, B:39:0x00dd, B:47:0x00ed, B:48:0x00ee, B:22:0x0072, B:24:0x008d, B:26:0x0099, B:28:0x009f, B:29:0x00a7, B:32:0x00b3, B:31:0x00ac, B:40:0x00de, B:42:0x00e2, B:43:0x00e9), top: B:58:0x0032, inners: #0, #1 }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void run() throws RemoteException {
                AdvertisingIdClient.Info infoA00;
                String str2;
                boolean z;
                C104804vY c104804vY = this;
                String str3 = str;
                if (C104804vY.A06.contains(str3) && C18N.A1W(c104804vY.A04, C18N.A0S(((C29051Hk) ((C104844vi) c104804vY.A03.get()).A00.get()).A04(AbstractC28041Cc.A0B, "config/neue/logged_platform_event/"), str3))) {
                    return;
                }
                try {
                    String str4 = null;
                    if (c104804vY.A02.BYw()) {
                        Context context = c104804vY.A00;
                        if (GooglePlayServicesUtil.A01(context, 12451000) == 0) {
                            infoA00 = AdvertisingIdClient.A00(context);
                        } else {
                            infoA00 = null;
                            Uri uriA04 = C0C4.A04("content://com.facebook.katana.provider.AttributionIdProvider");
                            ContentProviderClient contentProviderClientA00 = C09J.A00(c104804vY.A00.getContentResolver(), uriA04, -1649803997);
                            if (contentProviderClientA00 != null) {
                                try {
                                    Cursor cursorQuery = contentProviderClientA00.query(uriA04, new String[]{"aid"}, null, null, null);
                                    if (cursorQuery != null) {
                                        string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndex("aid")) : null;
                                        cursorQuery.close();
                                    }
                                } catch (Exception e) {
                                    C18960nH.A0H("NewPlatformLogger", "Caught unexpected exception in getAttributionId()", e);
                                }
                            }
                            str4 = string;
                            if (AbstractC29281Ij.A0A(string)) {
                                return;
                            }
                        }
                    }
                    C2R7 c2r7 = new C2R7("platform_conversion_tracking_event");
                    if (infoA00 == null || (str2 = infoA00.A00) == null) {
                        str2 = "";
                    }
                    c2r7.A0E("advertiser_id", str2);
                    c2r7.A0E("attribution", str4);
                    if (infoA00 != null) {
                        z = infoA00.A01 ? false : true;
                    }
                    c2r7.A0G("advertiser_tracking_enabled", z);
                    c2r7.A0G("application_tracking_enabled", true);
                    c2r7.A0E("funnel_step", str3);
                    c2r7.A0E("pigeon_reserved_keyword_module", "platform_conversion_tracking");
                    C35291fi c35291fi = c104804vY.A01;
                    if (C104834vh.A00 == null) {
                        synchronized (C104834vh.class) {
                            if (C104834vh.A00 == null) {
                                C104834vh.A00 = new C104834vh(c35291fi);
                            }
                        }
                    }
                    C104834vh.A00.A02(c2r7);
                    c104804vY.A04.edit().putBoolean((C28051Cd) ((C29051Hk) ((C104844vi) c104804vY.A03.get()).A00.get()).A05(AbstractC28041Cc.A0B, "config/neue/logged_platform_event/", true).A06(str3), true).commit();
                } catch (Exception e2) {
                    C18960nH.A0H("NewPlatformLogger", "Unable to log install", e2);
                }
            }
        }, "Log platform app event.");
    }
}
