package com.facebook.push.adm;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.pushlite.model.PushInfraMetaData;
import com.google.common.base.Preconditions;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC059703u;
import p000X.AbstractC07770Ce;
import p000X.AbstractC156357Uv;
import p000X.AbstractC50862Ofx;
import p000X.AbstractC58892l4;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0Js;
import p000X.C0M4;
import p000X.C0T3;
import p000X.C18960nH;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C271918d;
import p000X.C273418w;
import p000X.C4G1;
import p000X.C5G2;
import p000X.C82863sq;
import p000X.C82873sr;
import p000X.EnumC110885Ia;
import p000X.InterfaceC17960lN;
import p000X.N2S;

/* loaded from: classes9.dex */
public class ADMJobIntentService extends C0T3 {
    public final C0M4 A00 = C271918d.A00(132529);

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // p000X.C0T3
    public void A05(Intent intent) throws JSONException {
        String action;
        Object string;
        if (intent == null || (action = intent.getAction()) == null) {
            return;
        }
        FbUserSession fbUserSessionA02 = C18O.A0C().A02();
        switch (action.hashCode()) {
            case -1350309703:
                if (action.equals("registration")) {
                    ((N2S) this.A00.get()).A01(fbUserSessionA02, intent);
                    break;
                }
                break;
            case 581448473:
                if (action.equals("message_received")) {
                    N2S n2s = (N2S) this.A00.get();
                    Bundle bundleExtra = intent.getBundleExtra("bundle");
                    if (bundleExtra != null) {
                        AbstractC93754aD.A1A((InterfaceC17960lN) n2s.A00.get(), C18P.A0V(n2s.A02), ((C4G1) n2s.A03.get()).A06);
                        JSONObject jSONObjectA15 = AnonymousClass001.A15();
                        String string2 = null;
                        try {
                            Iterator itA0z = AnonymousClass001.A0z(bundleExtra);
                            while (itA0z.hasNext()) {
                                String strA0h = AnonymousClass001.A0h(itA0z);
                                if (strA0h.equals("params")) {
                                    String string3 = bundleExtra.getString(strA0h);
                                    Preconditions.checkNotNull(string3);
                                    string = C18N.A18(string3);
                                } else {
                                    string = bundleExtra.getString(strA0h);
                                }
                                jSONObjectA15.put(strA0h, string);
                                if (strA0h.equals("PushNotifId")) {
                                    string2 = bundleExtra.getString("PushNotifId");
                                }
                            }
                            jSONObjectA15.toString();
                        } catch (JSONException e) {
                            C18960nH.A0H("ADMServiceHelper", "Push notification parse exception", e);
                            C82873sr c82873sr = (C82873sr) n2s.A04.get();
                            c82873sr.A02.get();
                            c82873sr.A08("messaging_push_notif", C18M.A00(1981), C82863sq.A00(Property.SYMBOL_Z_ORDER_SOURCE, "ADM", "push_id", string2, "exception", e.toString(), AbstractC50862Ofx.A00(42), AbstractC059703u.A00(e)));
                            AbstractC58892l4.A01();
                        }
                        PushInfraMetaData pushInfraMetaDataA01 = PushInfraMetaData.Companion.A01(intent);
                        C5G2 c5g2 = (C5G2) n2s.A01.get();
                        String string4 = jSONObjectA15.toString();
                        EnumC110885Ia enumC110885Ia = EnumC110885Ia.A02;
                        AbstractC93754aD.A1K(fbUserSessionA02, pushInfraMetaDataA01);
                        c5g2.A00(this, AbstractC156357Uv.A00((C0Js) C273418w.A0D(c5g2.A01), enumC110885Ia, pushInfraMetaDataA01, null, string4, null, null, null), fbUserSessionA02);
                        break;
                    }
                }
                break;
            case 1228402434:
                if (action.equals("registration_error")) {
                    ((N2S) this.A00.get()).A00(intent);
                    break;
                }
                break;
        }
    }

    @Override // p000X.C0T3, android.app.Service
    public void onCreate() {
        int iA00 = AbstractC07770Ce.A00(this, 1153209990);
        int iA04 = C0DX.A04(1160065218);
        super.onCreate();
        C0DX.A0A(-885411812, iA04);
        AbstractC07770Ce.A02(418907501, iA00);
    }
}
