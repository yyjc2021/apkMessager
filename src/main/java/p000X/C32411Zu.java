package p000X;

import android.content.Context;
import android.content.SharedPreferences;
import com.facebook.inject.FbInjector;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.storage.monitor.fbapps.FBAppsStorageResourceMonitor;
import com.facebook.storage.trash.fbapps.FbTrashManager;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Zu */
/* loaded from: classes2.dex */
public final class C32411Zu {
    public final Context A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C28871Gq A08;
    public final Context A09;
    public final C273418w A0A;

    public C32411Zu() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A09 = contextA00;
        this.A0A = C273518x.A00(131128);
        this.A07 = C273518x.A00(131851);
        this.A02 = C273518x.A00(16422);
        this.A03 = C273518x.A00(65728);
        this.A05 = C273518x.A00(65992);
        this.A06 = C273518x.A00(68472);
        this.A04 = C273518x.A00(67582);
        this.A01 = C273518x.A00(66300);
        this.A00 = contextA00;
        this.A08 = C28871Gq.A04.A01(contextA00);
    }

    @NeverInline
    public static final LightweightQuickPerformanceLogger A00(C32411Zu c32411Zu) {
        return (LightweightQuickPerformanceLogger) C273418w.A0D(c32411Zu.A0A);
    }

    public C2O5 A01(String str) {
        JSONObject jSONObjectA15;
        C0NH c0nhA06;
        StringBuilder sbA0k;
        String str2;
        C50752Lm c50752Lm = (C50752Lm) this.A04.A00.get();
        C0K4 c0k4 = AbstractC50762Ln.A00;
        String string = ((SharedPreferences) c0k4.getValue()).getString(str, "shared_pref_store");
        if (string == null || string.length() == 0 || !"json_store".equals(string)) {
            C70443Kz c70443Kz = (C70443Kz) C273418w.A0D(c50752Lm.A01);
            C24750yX.A0G(c70443Kz, 1);
            C2O5 c2o5 = new C2O5(((C37621jq) C273418w.A0D(((C2O1) C273418w.A0D(c50752Lm.A00)).A00)).A01("cask_internals", "v1", str));
            C0M4 c0m4 = c70443Kz.A01.A00;
            FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4);
            C28051Cd c28051Cd = C70443Kz.A02;
            Set setAvC = fbSharedPreferencesA0R.AvC(C18O.A0K(c28051Cd, AbstractC10760Rg.A0M(str, '/')));
            HashMap mapA0w = AnonymousClass001.A0w();
            Iterator it = setAvC.iterator();
            while (it.hasNext()) {
                try {
                    String strBGH = C18N.A0R(c0m4).BGH((C28051Cd) it.next());
                    if (strBGH == null) {
                        strBGH = "{}";
                    }
                    jSONObjectA15 = C18N.A18(strBGH);
                } catch (JSONException unused) {
                    jSONObjectA15 = AnonymousClass001.A15();
                }
                if (jSONObjectA15.length() <= 0) {
                    c0nhA06 = C273418w.A06(c70443Kz.A00);
                    sbA0k = AnonymousClass001.A0k();
                    str2 = "Found an invalid JSON for plugin=";
                } else {
                    String strOptString = jSONObjectA15.optString("path", "");
                    C24750yX.A0C(strOptString);
                    if (strOptString.length() == 0) {
                        c0nhA06 = C273418w.A06(c70443Kz.A00);
                        sbA0k = AnonymousClass001.A0k();
                        str2 = "Found an JSON without path param for plugin=";
                    } else {
                        mapA0w.put(strOptString, jSONObjectA15);
                    }
                }
                c0nhA06.DBI("FBCaskMetadataStore", C18P.A0n(str2, str, sbA0k));
            }
            Iterator itA0t = C18O.A0t(mapA0w);
            while (itA0t.hasNext()) {
                String strA0h = AnonymousClass001.A0h(itA0t);
                JSONObject jSONObject = (JSONObject) mapA0w.get(strA0h);
                C24750yX.A0G(strA0h, 0);
                C4JC c4jcA06 = c28051Cd.A06(AbstractC10760Rg.A0M(str, '/'));
                C24750yX.A0C(c4jcA06);
                C28051Cd c28051CdA0K = C18O.A0K(c4jcA06, String.valueOf(strA0h.hashCode()));
                C48c c48cA0U = C18P.A0U(c0m4);
                c48cA0U.Cph(c28051CdA0K);
                c48cA0U.commit();
                if (jSONObject != null) {
                    c2o5.A02(strA0h, jSONObject);
                }
            }
            ((SharedPreferences) c0k4.getValue()).edit().putString(str, "json_store").apply();
        }
        return new C2O5(((C37621jq) ((C2O1) c50752Lm.A00.A00.get()).A00.A00.get()).A01("cask_internals", "v1", str));
    }

    public C32471a2 A02() {
        return ((C1a1) this.A06.A00.get()).A00();
    }

    public Executor A03(Integer num) {
        C24750yX.A0G(num, 0);
        return num.intValue() != 0 ? (C28371Dz) this.A03.A00.get() : (ExecutorService) this.A02.A00.get();
    }

    @NeverInline
    public boolean A04() {
        return ((FBAppsStorageResourceMonitor) this.A05.A00.get()).A03();
    }

    public boolean A05(File file) {
        C24750yX.A0G(file, 0);
        FbTrashManager fbTrashManager = (FbTrashManager) C273418w.A0D(this.A07);
        return (((C1GO) C273418w.A0D(fbTrashManager.A00)).A0I() || ((FBAppsStorageResourceMonitor) C273418w.A0D(fbTrashManager.A02)).A03() || file.isFile()) ? C0PT.A02(file) : file.renameTo(AnonymousClass001.A0F(fbTrashManager.A03, C18O.A0e())) || C0PT.A02(file);
    }
}
