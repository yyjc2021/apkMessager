package com.facebook.zero.settings;

import android.content.Context;
import android.content.Intent;
import com.facebook.proxygen.TraceFieldType;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC10760Rg;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36440HSv;
import p000X.AbstractC93724aA;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C0M4;
import p000X.C18M;
import p000X.C18N;
import p000X.C1CO;
import p000X.C33651cP;
import p000X.C42033JuD;
import p000X.C4T5;
import p000X.C57261Sjt;
import p000X.InterfaceC76673fl;
import p000X.MDo;

/* loaded from: classes8.dex */
public final class MobileCenterURLHandler extends C4T5 {
    public Context A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public InterfaceC76673fl A05;

    @Override // p000X.C4T5
    public Intent A00(Context context, Intent intent) throws JSONException {
        Intent intentAu8 = AbstractC36440HSv.A0K().Au8(this.A00, AbstractC10760Rg.A0Z(C33651cP.A1C, C18M.A00(223)));
        if (intentAu8 == null) {
            C18N.A0I(this.A02).DBI("MobileCenterURLHandler", "Cannot navigate to mobile center, NT screen intent is null");
            return null;
        }
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        JSONObject jSONObjectA152 = AnonymousClass001.A15();
        try {
            jSONObjectA15.put(AbstractC93724aA.A00(291), "mobile_center");
            jSONObjectA15.put(AbstractC93724aA.A00(1513), true);
            jSONObjectA15.put(AbstractC93724aA.A00(1191), true);
            jSONObjectA15.put("hide-navbar-right", true);
            boolean zA1Z = AbstractC36438HSt.A1Z(this.A01);
            C57261Sjt c57261SjtA09 = AbstractC36435HSq.A13(this.A04).A09(AbstractC93754aD.A0N(context), "upsell_carrier_page");
            String str = c57261SjtA09 != null ? c57261SjtA09.A02 : "";
            jSONObjectA152.put("is_in_free_mode", zA1Z);
            jSONObjectA152.put("encrypted_subno", str);
            jSONObjectA152.put(TraceFieldType.NetworkType, AbstractC36438HSt.A0v(this.A03));
            jSONObjectA152.put("entry_point", "deeplink");
            intentAu8.putExtra("a", C42033JuD.A02(jSONObjectA15.toString())).putExtra(MDo.__redex_internal_original_name, C42033JuD.A02("/zero/fb/carrier_page/home_screen/")).putExtra("q", C42033JuD.A02(jSONObjectA152.toString()));
            return intentAu8;
        } catch (JSONException unused) {
            C18N.A0I(this.A02).DBI("MobileCenterURLHandler", AbstractC93724aA.A00(872));
            return null;
        }
    }

    @Override // p000X.C4T5
    public boolean A01() {
        AbstractC93764aE.A0i();
        return C18N.A1X(C1CO.A08(), 36315086654023087L);
    }
}
