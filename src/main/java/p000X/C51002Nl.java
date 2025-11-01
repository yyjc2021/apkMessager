package p000X;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.collect.ImmutableSet;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.2Nl */
/* loaded from: classes2.dex */
public final class C51002Nl extends C0NB {
    public static final C28051Cd A06;
    public static final C28051Cd A07;
    public static final C28051Cd A08;
    public static final C28051Cd A09;
    public static final C28051Cd A0A;
    public static final C28051Cd A0B;
    public static final C28051Cd A0C;
    public static final C28051Cd A0D;
    public final Context A00;
    public final FbSharedPreferences A01;
    public final C51112Ny A02;
    public final C4GU A03;
    public final C51022Nn A04;
    public volatile C07780Cf A05;

    static {
        C28051Cd c28051Cd = (C28051Cd) AbstractC28041Cc.A05.A06("sandbox/");
        A0A = c28051Cd;
        C28051Cd c28051Cd2 = (C28051Cd) c28051Cd.A06("mqtt/");
        A0C = c28051Cd2;
        C28051Cd c28051Cd3 = (C28051Cd) c28051Cd.A06("web/");
        A0D = c28051Cd3;
        A0B = (C28051Cd) c28051Cd3.A06("sandbox");
        A09 = (C28051Cd) c28051Cd2.A06("server_tier");
        A08 = (C28051Cd) c28051Cd2.A06("sandbox");
        A07 = (C28051Cd) c28051Cd2.A06("delivery_sandbox");
        A06 = (C28051Cd) c28051Cd2.A06("asset_ids");
    }

    public C51002Nl() {
        Context contextA00 = FbInjector.A00();
        this.A00 = contextA00;
        C51022Nn c51022Nn = (C51022Nn) C272118f.A01(16781);
        this.A04 = c51022Nn;
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) C272118f.A01(65663);
        this.A01 = fbSharedPreferences;
        C63732ub c63732ub = new C63732ub(this, 6);
        this.A03 = c63732ub;
        fbSharedPreferences.CmY(c63732ub, ImmutableSet.A06(A07, A09, A08, C51042Np.A03, A06));
        String packageName = contextA00.getPackageName();
        if (!packageName.contains("com.instagram.lite")) {
            packageName.contains("com.instagram.android");
        }
        this.A05 = new C07780Cf(new JSONObject());
        fbSharedPreferences.CmV(new Runnable() { // from class: X.2Nq
            public static final String __redex_internal_original_name = "MqttConnectionConfigManager$2";

            public RunnableC51052Nq() {
            }

            @Override // java.lang.Runnable
            public void run() {
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                FbUserSession fbUserSession = C19p.A07;
                C1BN.A06(interfaceC90234Iy);
                C51002Nl c51002Nl = this.A00;
                C28051Cd c28051Cd = C51002Nl.A0B;
                c51002Nl.A04();
                c51002Nl.A05();
            }
        });
        C51112Ny c51112Ny = new C51112Ny(this);
        this.A02 = c51112Ny;
        c51022Nn.A00 = c51112Ny;
    }

    public static JSONObject A00(C51002Nl c51002Nl, C28051Cd c28051Cd) {
        C19F c19f = (C19F) c51002Nl.A01;
        C24750yX.A0G(c28051Cd, 1);
        String strA3Y = c19f.A3Y(c28051Cd, "");
        JSONObject jSONObject = new JSONObject();
        if (AbstractC29281Ij.A0A(strA3Y)) {
            return jSONObject;
        }
        try {
            return new JSONObject(strA3Y);
        } catch (JSONException e) {
            C18960nH.A09(C51002Nl.class, "", e, C18N.A1Z());
            return jSONObject;
        }
    }

    @Override // p000X.C0NB
    public C07780Cf A03() {
        return this.A05;
    }

    @Override // p000X.C0NB
    public void A04() {
        int i;
        JSONObject jSONObjectA00 = A00(this, C51042Np.A03);
        A02(jSONObjectA00);
        FbSharedPreferences fbSharedPreferences = this.A01;
        C28051Cd c28051Cd = A09;
        C19F c19f = (C19F) fbSharedPreferences;
        C24750yX.A0G(c28051Cd, 1);
        String strA3Y = c19f.A3Y(c28051Cd, "default");
        C28051Cd c28051Cd2 = A08;
        C24750yX.A0G(c28051Cd2, 1);
        String strBGH = c19f.BGH(c28051Cd2);
        C28051Cd c28051Cd3 = A07;
        String strA0Z = null;
        C24750yX.A0G(c28051Cd3, 1);
        String strBGH2 = c19f.BGH(c28051Cd3);
        if (TextUtils.isEmpty(strBGH2)) {
            C28051Cd c28051Cd4 = A0B;
            C24750yX.A0G(c28051Cd4, 1);
            String strBGH3 = c19f.BGH(c28051Cd4);
            if (!AbstractC29281Ij.A0A(strBGH3)) {
                strA0Z = AbstractC10760Rg.A0Z("www.", strBGH3);
            }
        } else {
            strA0Z = strBGH2;
        }
        try {
            if (!TextUtils.isEmpty(strBGH) && !"sandbox".equals(strA3Y)) {
                if (strBGH.contains(":")) {
                    String[] strArrSplit = strBGH.split(":", 2);
                    strBGH = strArrSplit[0];
                    i = Integer.parseInt(strArrSplit[1]);
                } else {
                    i = 8883;
                }
                if (!TextUtils.isEmpty(strBGH)) {
                    jSONObjectA00.put("host_name_v6", strBGH);
                    jSONObjectA00.put("default_port", i);
                    jSONObjectA00.put("backup_port", i);
                    jSONObjectA00.put("use_ssl", false);
                    jSONObjectA00.put("use_compression", false);
                }
            }
            if (!TextUtils.isEmpty(strA0Z) && (strA0Z.contains(".od") || strA0Z.contains(".sb") || strA0Z.contains("devvm"))) {
                jSONObjectA00.put("php_sandbox_host_name", strA0Z);
            }
        } catch (Throwable th) {
            C18960nH.A0I("ConnectionConfigManager", "Failed to parse mqtt sandbox URL", th);
        }
        C07780Cf c07780CfA00 = AbstractC07790Cg.A00(this.A00, jSONObjectA00);
        C28051Cd c28051Cd5 = A06;
        C24750yX.A0G(c28051Cd5, 1);
        String strBGH4 = c19f.BGH(c28051Cd5);
        HashMap map = new HashMap();
        if (strBGH4 != null) {
            try {
                JSONObject jSONObjectA18 = C18N.A18(strBGH4);
                Iterator<String> itKeys = jSONObjectA18.keys();
                while (itKeys.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(itKeys);
                    map.put(strA0h, Long.valueOf(jSONObjectA18.getLong(strA0h)));
                }
            } catch (JSONException e) {
                C18960nH.A09(C51002Nl.class, "", e, C18N.A1Z());
            }
        }
        c07780CfA00.A02 = map;
        c07780CfA00.A01 = !"sandbox".equals(c19f.A3Y(c28051Cd, "default")) ? "edge-mqtt-fallback.facebook.com" : null;
        if (c07780CfA00.equals(this.A05)) {
            return;
        }
        this.A05 = c07780CfA00;
    }

    @Override // p000X.C0NB
    public void A05() {
        C072009u c072009u = C072009u.A00;
        Context context = this.A00;
        if (context == null) {
            C11M.A01(context);
            throw C0RU.createAndThrow();
        }
        C072109v c072109v = new C072109v(context, null, c072009u, null);
        Intent intent = new Intent("com.facebook.rti.mqtt.ACTION_MQTT_CONFIG_CHANGED");
        String packageName = context.getPackageName();
        c072109v.A02(intent);
        AbstractC072209w.A01(intent, c072109v, packageName);
    }
}
