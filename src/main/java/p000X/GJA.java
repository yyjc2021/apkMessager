package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import com.facebook.earlyfetch.EarlyFetchController;
import com.facebook.inject.FbInjector;
import com.google.common.base.Platform;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GJA {
    public final C0M4 A01 = C271818c.A00(101306);
    public final C0M4 A05 = C271818c.A00(3);
    public final Set A07 = AbstractC272018e.A0B(FbInjector.A00(), 394);
    public final Set A08 = C272118f.A02(358);
    public final C0M4 A04 = C271818c.A00(98421);
    public final C0M4 A02 = AbstractC93744aC.A0G();
    public final C0M4 A03 = C271918d.A00(101180);
    public final C0M4 A06 = C271918d.A00(101179);
    public final C0M4 A00 = C271818c.A00(99721);

    /* JADX WARN: Removed duplicated region for block: B:224:0x0258 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(Context context, Uri uri, GJA gja, String str, String str2, boolean z) {
        InterfaceC15950gF c14560do;
        boolean zA0B;
        PackageInfo packageInfo;
        ApplicationInfo applicationInfo;
        String authority = uri.getAuthority();
        String path = uri.getPath();
        if ("fb_shorts".equals(authority) && "/viewer/".equals(path)) {
            return true;
        }
        Intent intentAu1 = ((HQV) gja.A01.get()).Au1(context, uri.toString());
        if ((!AbstractC17990lQ.A00(uri) || AbstractC17990lQ.A01(uri) || AbstractC14510di.A00(uri.getScheme())) && intentAu1 == null) {
            intentAu1 = AbstractC93734aB.A0D(uri);
            intentAu1.addFlags(268435456);
        }
        if (intentAu1 != null) {
            if (!Platform.stringIsNullOrEmpty(str)) {
                intentAu1.putExtra("native_template_url_launch_source", str);
            }
            if (!Platform.stringIsNullOrEmpty(str2)) {
                intentAu1.putExtra(AbstractC93724aA.A00(1411), str2);
                try {
                    Map map = (Map) ((C47P) gja.A04.get()).A0S(str2, HashMap.class);
                    if (map != null && map.get("entry_point") != null) {
                        intentAu1.putExtra("entry_point", AnonymousClass001.A0c("entry_point", map));
                    }
                } catch (Exception e) {
                    C0NH c0nhA0I = C18N.A0I(gja.A02);
                    C09E c09eA01 = C09D.A01("NTUrlUtil", "Error deserializing NATIVE_TEMPLATE_URL_EXTRAS");
                    c09eA01.A04 = e;
                    c0nhA0I.DBH(new C09D(c09eA01));
                }
            }
            Iterator<T> it = C28961Hb.A00(gja.A07, gja.A08, C28231Dh.A02(context, 395)).iterator();
            while (it.hasNext()) {
                ((C56092ew) it.next()).A03(intentAu1, uri.toString());
            }
            if (C34363GJy.A02.A00(uri.toString())) {
                return ((C34363GJy) gja.A03.get()).A00(context, intentAu1, uri.toString(), "nt_creation_sheet");
            }
            if ((!AbstractC14510di.A00(uri.getScheme()) && (intentAu1.getBooleanExtra("force_external_browser", false) || intentAu1.getBooleanExtra("force_external_activity", false))) || AbstractC14510di.A00.contains(uri.getScheme())) {
                ((C06I) gja.A05.get()).A00().A0B(context, intentAu1);
                return true;
            }
            C35709Gzc c35709Gzc = new C35709Gzc();
            c35709Gzc.A00 = intentAu1;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (!AnonymousClass001.A1Q(uri, "fb-service")) {
                if (z && AbstractC14510di.A00(uri.getScheme())) {
                    String string = uri.toString();
                    if (string != null && (C24750yX.A0W("fb-messenger-secure://rtccall/audio", 1, string) || C24750yX.A0W("fb-messenger-secure://rtccall/video", 1, string))) {
                        G1U g1u = (G1U) gja.A06.get();
                        String string2 = uri.toString();
                        C24750yX.A0G(context, 0);
                        boolean z2 = false;
                        try {
                            PackageManager packageManager = context.getPackageManager();
                            if (packageManager != null && (packageInfo = packageManager.getPackageInfo("com.facebook.orca", 0)) != null && (applicationInfo = packageInfo.applicationInfo) != null) {
                                z2 = applicationInfo.enabled;
                            }
                        } catch (PackageManager.NameNotFoundException | RuntimeException unused) {
                        }
                        if (z2) {
                            C0M4 c0m4 = g1u.A00.A00;
                            ((GQX) c0m4.get()).A02(intentAu1);
                            String str3 = (string2 == null || !(AbstractC18130li.A0V(string2, "rtccall/video", false) || AbstractC18130li.A0V(string2, "rtc_group_call/video", false))) ? "MESSENGER_AUDIO_CALL" : "MESSENGER_VIDEO_CALL";
                            Intent intentA08 = AnonymousClass001.A08("android.intent.action.VIEW");
                            if (string2 != null) {
                                intentA08.setData(C0C4.A04(string2));
                            }
                            intentA08.setFlags(335544320);
                            C0FN c0fnA0c = ECI.A0c(g1u.A01);
                            if (new C0FN(c0fnA0c.A00, str3, c0fnA0c.A02, c0fnA0c.A03).A0B(context, intentA08)) {
                                GQX gqx = (GQX) c0m4.get();
                                C24750yX.A0G(gqx, 0);
                                gqx.A03(intentA08, (short) 2);
                                return true;
                            }
                        } else if (new C15450fI(new C16070gR("android.intent.action.VIEW", 268435456, null), C0RG.A0Y).Bd4(context, AbstractC93734aB.A0H(C33651cP.A0d))) {
                            return true;
                        }
                    }
                    c14560do = new C15450fI(c35709Gzc, new C14000cq().A00(), C0RG.A01, true);
                } else {
                    if (!AbstractC14510di.A02.contains(uri.getScheme())) {
                        C15450fI c15450fI = new C15450fI(c35709Gzc, C0RG.A0Y);
                        if (uri.toString().startsWith(C33651cP.A0i) && (context instanceof Activity)) {
                            if (C18N.A1X(C1CO.A08(), 36310770220270954L)) {
                                ((EarlyFetchController) gja.A00.get()).onBeforeStartActivity(c35709Gzc.A00);
                            }
                            Activity activity = (Activity) context;
                            Intent intentA01 = c15450fI.A01(activity, uri);
                            if (intentA01 != null) {
                                zA0B = c15450fI.A00.A0F("FACEBOOK_NT_URI_MODULE").A0A(activity, intentA01, 4);
                                if (zA0B) {
                                }
                            }
                        } else {
                            Intent intentA012 = c15450fI.A01(context, uri);
                            if (intentA012 != null) {
                                zA0B = c15450fI.A00.A0F("FACEBOOK_NT_URI_MODULE").A0B(context, intentA012);
                                if (zA0B) {
                                    return true;
                                }
                            }
                        }
                    }
                    c14560do = C18N.A1X(C1CO.A08(), 2342156734363147846L) ? new C14560do(c35709Gzc) : new C14550dm(c35709Gzc);
                }
                return c14560do.Bd4(context, uri);
            }
            if (C18O.A0M().A0E(context, intentAu1) != null) {
                return true;
            }
        }
        return false;
    }
}
