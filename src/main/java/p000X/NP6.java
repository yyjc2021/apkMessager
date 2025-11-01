package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebookpay.offsite.models.message.MessageAvailabilityResponseId$Companion;
import com.google.common.collect.ImmutableMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class NP6 {
    public static final C0M4 A00 = C271818c.A00(131219);

    public static final BTF A00(Context context) throws PackageManager.NameNotFoundException {
        int i = 0;
        EnumC46654MKg enumC46654MKg = null;
        try {
        } catch (PackageManager.NameNotFoundException e) {
            C18960nH.A0H("DirectInstallSamsungUtil", "Fallback to old Samsung install API", e);
            enumC46654MKg = EnumC46654MKg.OEM_FALLBACK_OEM_STORE_NOT_FOUND;
        }
        if (context.getPackageManager() == null) {
            return new BTF(0, 8, EnumC46654MKg.OEM_FALLBACK_INVALID_CONTEXT);
        }
        ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo("com.sec.android.app.samsungapps", 128);
        C24750yX.A0C(applicationInfo);
        Bundle bundle = ((PackageItemInfo) applicationInfo).metaData;
        if (bundle != null && (i = bundle.getInt("com.sec.android.app.samsungapps.GalaxyStoreDownloadService.vesrion", -1)) < 1) {
            enumC46654MKg = EnumC46654MKg.OEM_FALLBACK_UNSUPPORTED_OEM_STORE_VERSION;
        }
        return new BTF(i, 8, enumC46654MKg);
    }

    public static C46077Lpe A01(Uri uri) {
        C0NH c0nhA0D = C18O.A0D();
        String queryParameter = uri.getQueryParameter("directinstall_data");
        String queryParameter2 = uri.getQueryParameter("package_name");
        if (queryParameter2 == null) {
            c0nhA0D.DBI("DirectInstallUriHandler", "PackageName is null for fbrpc uri");
        } else if (queryParameter != null) {
            try {
                JSONObject jSONObjectA18 = C18N.A18(queryParameter);
                String queryParameter3 = uri.getQueryParameter("app_id");
                if (queryParameter3 == null) {
                    queryParameter3 = ConstantsKt.CAMERA_ID_FRONT;
                }
                String strOptString = jSONObjectA18.optString("dso_id");
                String strOptString2 = jSONObjectA18.optString("referrer");
                String strOptString3 = jSONObjectA18.optString("store_id");
                String string = uri.toString();
                C18P.A1J(string, strOptString);
                AbstractC93754aD.A1M(strOptString2, strOptString3);
                C46077Lpe c46077Lpe = new C46077Lpe();
                c46077Lpe.A05 = string;
                c46077Lpe.A00 = queryParameter3;
                c46077Lpe.A01 = strOptString;
                c46077Lpe.A02 = queryParameter2;
                c46077Lpe.A03 = strOptString2;
                c46077Lpe.A04 = strOptString3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c46077Lpe;
            } catch (JSONException e) {
                c0nhA0D.softReport("DirectInstallUriHandler", "Exception during parsing fbrpc url.", e);
                return null;
            }
        }
        return null;
    }

    public static Map A02() throws PackageManager.NameNotFoundException {
        String str;
        String string;
        String string2;
        try {
            C48144Mud c48144Mud = ((InterfaceC60123U9b) A00.get()).B46().A00;
            MY1 my1 = (MY1) c48144Mud.A01.get();
            C24750yX.A0C(my1);
            C60002nv c60002nv = c48144Mud.A00;
            C24750yX.A0C(c60002nv);
            C03R c03rA17 = C18N.A17("is_eligible", String.valueOf(my1.A00()));
            C03R c03rA172 = C18N.A17("is_preloaded", String.valueOf(my1.A04));
            C03R c03rA173 = C18N.A17("is_preloads_operational", String.valueOf(my1.A05));
            C03R c03rA174 = C18N.A17("is_app_install_allowed", String.valueOf(my1.A01));
            C03R c03rA175 = C18N.A17("is_app_manager_restricted", String.valueOf(my1.A03));
            C03R c03rA176 = C18N.A17("has_neko_api", String.valueOf(my1.A02));
            Integer num = my1.A00.A00;
            C03R c03rA177 = C18N.A17("is_neko_enabled", String.valueOf(C18O.A1W(num, C0RG.A0u)));
            switch (num.intValue()) {
                case 0:
                    str = "ERROR_RESOLVING_AUTHORITY";
                    break;
                case 1:
                    str = "NO_SUCH_AUTHORITY";
                    break;
                case 2:
                    str = "ERROR_COMPONENT_SETTINGS";
                    break;
                case 3:
                    str = "SETTINGS_DEFAULT_DISABLED";
                    break;
                case 4:
                    str = "SETTINGS_DISABLED";
                    break;
                case 5:
                    str = "SETTINGS_UNEXPECTED";
                    break;
                default:
                    str = MessageAvailabilityResponseId$Companion.AVAILABLE;
                    break;
            }
            C03R c03rA178 = C18N.A17("provider_availability_status", str);
            C60032ny c60032ny = c60002nv.A00;
            C60112o6 c60112o6A00 = c60032ny.A00();
            Integer numValueOf = c60112o6A00 != null ? Integer.valueOf(c60112o6A00.A01) : null;
            String string3 = numValueOf != null ? numValueOf.toString() : null;
            String str2 = "";
            if (string3 == null) {
                string3 = "";
            }
            C03R c03rA179 = C18N.A17("app_manager_api_level", string3);
            C60112o6 c60112o6A002 = c60032ny.A00();
            String str3 = c60112o6A002 != null ? c60112o6A002.A06 : null;
            if (str3 == null) {
                str3 = "";
            }
            C03R c03rA1710 = C18N.A17("app_manager_version_name", str3);
            C60112o6 c60112o6A003 = c60032ny.A00();
            Integer numValueOf2 = c60112o6A003 != null ? Integer.valueOf(c60112o6A003.A02) : null;
            if (numValueOf2 == null || (string = numValueOf2.toString()) == null) {
                string = "";
            }
            C03R c03rA1711 = C18N.A17(C18M.A00(945), string);
            C60112o6 c60112o6A004 = c60032ny.A00();
            Integer numValueOf3 = c60112o6A004 != null ? Integer.valueOf(c60112o6A004.A00) : null;
            if (numValueOf3 != null && (string2 = numValueOf3.toString()) != null) {
                str2 = string2;
            }
            return C05A.A0D(c03rA17, c03rA172, c03rA173, c03rA174, c03rA175, c03rA176, c03rA177, c03rA178, c03rA179, c03rA1710, c03rA1711, C18N.A17("app_manager_android_target_sdk", str2));
        } catch (RuntimeException e) {
            C18O.A0D().softReport("DirectInstallUriHandler", "Error while building Oxygen eligibility data", e);
            return ImmutableMap.m424of((Object) "error", (Object) String.valueOf(e.getMessage()));
        }
    }

    public static void A03(Context context, Intent intent, String str, String str2, String str3) {
        C48230Mwg c48230Mwg = (C48230Mwg) AbstractC272018e.A05(101228);
        String strA00 = AbstractC47253Mf0.A00(context);
        Map mapA02 = A02();
        NNP nnpA00 = c48230Mwg.A00(intent, new C23951BSo(str2, str, str3, strA00, 6));
        QuickPerformanceLogger quickPerformanceLogger = nnpA00.A05;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerStart(279584123, 0);
            quickPerformanceLogger.markerStart(279585582);
            BTH bth = nnpA00.A04;
            if (bth.A01 != null) {
                quickPerformanceLogger.markerAnnotate(279585582, "dso_id", 1);
            }
            if (bth.A00 != null) {
                quickPerformanceLogger.markerAnnotate(279585582, "app_id", 1);
            }
            String str4 = bth.A03;
            if (str4 != null) {
                quickPerformanceLogger.markerAnnotate(279585582, "tracking_token", str4);
            }
            String str5 = bth.A02;
            if (str5 != null) {
                quickPerformanceLogger.markerAnnotate(279585582, "oxygen_app_manager_id", str5);
            }
        }
        NNP.A00(null, nnpA00, null, "CTA_CLICK", null, mapA02);
    }

    public static void A04(Context context, EnumC46654MKg enumC46654MKg, String str, String str2, String str3) {
        AbstractC44812L6r.A1F(context);
        NNP.A00(enumC46654MKg, ((C48230Mwg) AbstractC272018e.A05(101228)).A00(null, new C23951BSo(str, str2, str3, AbstractC47253Mf0.A00(context), 6)), null, "FALLBACK_TO_OEM_LAYOUT", null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A05(Context context, Uri uri, String str, String str2, String str3, String str4) throws PackageManager.NameNotFoundException {
        C46111Lqa c46111LqaA00;
        EnumC46654MKg enumC46654MKg;
        String queryParameter;
        boolean zBindService;
        ResolveInfo resolveInfo;
        ServiceInfo serviceInfo;
        String str5;
        if (NKQ.A01()) {
            return false;
        }
        AbstractC44812L6r.A1F(context);
        if (str4.equals("neon_android_store") && C18N.A1X(C1CO.A08(), 2342159912642359194L)) {
            C48144Mud c48144Mud = ((InterfaceC60123U9b) A00.get()).B46().A00;
            MY1 my1 = (MY1) c48144Mud.A01.get();
            C24750yX.A0C(my1);
            C24750yX.A0C(c48144Mud.A00);
            boolean zA00 = my1.A00();
            boolean z = !zA00;
            if (!zA00) {
                NNP.A00(EnumC46654MKg.OEM_FALLBACK_UNSUPPORTED_OEM_STORE_VERSION, ((C48230Mwg) AbstractC272018e.A05(101228)).A00(null, new C23951BSo(str2, str, str3, AbstractC47253Mf0.A00(context), 6)), null, "FALLBACK_TO_OEM_LAYOUT", null, A02());
            }
            if (!z) {
            }
        } else if (str4.equals("digital_turbine_store")) {
            C46807MQx c46807MQx = (C46807MQx) C28231Dh.A01(context, 132554);
            if (!C18N.A1X(AbstractC93744aC.A0L(c46807MQx.A01), 36316903428599705L)) {
                List<ResolveInfo> listQueryIntentServices = c46807MQx.A00.getPackageManager().queryIntentServices(AnonymousClass001.A08("com.digitalturbine.ignite.cl.IgniteRemoteService"), 0);
                C24750yX.A0C(listQueryIntentServices);
                if (listQueryIntentServices.isEmpty() || (resolveInfo = (ResolveInfo) AbstractC12100Xa.A0V(listQueryIntentServices)) == null || (serviceInfo = resolveInfo.serviceInfo) == null || (str5 = ((PackageItemInfo) serviceInfo).packageName) == null) {
                    zBindService = false;
                } else {
                    ServiceConnectionC48753NQz serviceConnectionC48753NQz = new ServiceConnectionC48753NQz();
                    Intent intentA03 = AbstractC76803hP.A03();
                    intentA03.setClassName(str5, "com.digitalturbine.ignite.cl.IgniteRemoteService");
                    zBindService = c46807MQx.A00.bindService(intentA03, serviceConnectionC48753NQz, 513);
                    c46807MQx.A00.unbindService(serviceConnectionC48753NQz);
                }
                boolean z2 = !zBindService;
                if (!zBindService) {
                    A04(context, EnumC46654MKg.OEM_FALLBACK_UNSUPPORTED_OEM_STORE_VERSION, str2, str, str3);
                }
                if (!z2) {
                    BTF btfA00 = A00(context);
                    if (!C18N.A1X(C1CO.A08(), 36318531217799095L) || (queryParameter = uri.getQueryParameter("market_package_name")) == null || !queryParameter.equals("com.sec.android.app.samsungapps") || A00(context).A00 >= 1) {
                        String queryParameter2 = uri.getQueryParameter("market_package_name");
                        if (queryParameter2 == null || !queryParameter2.equals("com.xiaomi.mipicks")) {
                            c46111LqaA00 = C46111Lqa.A00(null, false);
                            if (c46111LqaA00.A01) {
                                return false;
                            }
                            enumC46654MKg = c46111LqaA00.A00;
                        } else {
                            PackageManager packageManager = context.getPackageManager();
                            C24750yX.A0F(packageManager);
                            if (!C24750yX.areEqual(NKE.A00(packageManager, "com.xiaomi.discover", "22.11.09.732"), C46111Lqa.A00(null, false))) {
                                c46111LqaA00 = NKE.A00(packageManager, "com.xiaomi.mipicks", "18.6.0");
                                if (C24750yX.areEqual(c46111LqaA00, C46111Lqa.A00(null, false))) {
                                }
                                if (c46111LqaA00.A01) {
                                }
                            }
                        }
                    } else {
                        enumC46654MKg = (EnumC46654MKg) btfA00.A01;
                    }
                    A04(context, enumC46654MKg, str2, str, str3);
                }
            }
        }
        return true;
    }
}
