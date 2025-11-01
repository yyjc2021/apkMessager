package com.facebook.zero.cms;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC272018e;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0M4;
import p000X.C18N;
import p000X.C18O;
import p000X.C194619Gb;
import p000X.C1BN;
import p000X.C1D8;
import p000X.C1E6;
import p000X.C1O9;
import p000X.C1OB;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C27801Bb;
import p000X.C28991He;
import p000X.C36881iW;
import p000X.C49Y;
import p000X.C50e;
import p000X.C5GY;
import p000X.C7YV;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.C85303yD;
import p000X.C9CO;
import p000X.HMT;

/* loaded from: classes4.dex */
public final class ZeroCmsUtil implements HMT {
    public ListenableFuture A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public Map A05;
    public boolean A06;
    public final C0M4 A0B;
    public final List A0F;
    public final Context A0G;
    public final Object A0E = new Object();
    public final C0M4 A0C = C271818c.A00(16674);
    public final C0M4 A0J = AbstractC93744aC.A0I(67093);
    public final C0M4 A08 = AbstractC93744aC.A0G();
    public final C0M4 A0I = C271818c.A00(99357);
    public final C0M4 A0A = C271818c.A00(16702);
    public final C0M4 A0D = C271918d.A00(65997);
    public final C0M4 A09 = AbstractC93744aC.A0F();
    public final C0M4 A07 = C271818c.A00(99356);
    public final C0M4 A0H = C271818c.A00(16414);

    public ZeroCmsUtil() {
        Context contextA00 = FbInjector.A00();
        this.A0G = contextA00;
        this.A0B = new C27801Bb(contextA00, 65619);
        this.A00 = null;
        this.A05 = RegularImmutableMap.A03;
        this.A03 = null;
        this.A02 = null;
        this.A04 = null;
        this.A01 = null;
        this.A06 = false;
        this.A0F = AnonymousClass001.A0t();
    }

    public static void A00(ZeroCmsUtil zeroCmsUtil) {
        C0M4 c0m4 = zeroCmsUtil.A0C;
        if (c0m4.get() == null || !AbstractC93734aB.A0t(c0m4).A06("zero_cms_read_for_fb4a") || zeroCmsUtil.A06) {
            return;
        }
        ((C5GY) zeroCmsUtil.A0I.get()).A00(zeroCmsUtil);
        zeroCmsUtil.A06 = true;
    }

    public static void A01(ZeroCmsUtil zeroCmsUtil, Map map) {
        zeroCmsUtil.A05 = map;
        if (zeroCmsUtil.A04 != null && zeroCmsUtil.A01 != null) {
            ImmutableMap.copyOf(map);
        }
        Iterator it = zeroCmsUtil.A0F.iterator();
        if (it.hasNext()) {
            it.next();
            throw AnonymousClass001.A0R("onCmsChanged");
        }
        ((C49Y) zeroCmsUtil.A0B.get()).Cus("com.facebook.zero.UI_STRINGS_CHANGED");
    }

    public C85303yD A02(FbUserSession fbUserSession, boolean z) {
        C7YV c7yv = (C7YV) this.A0J.get();
        String strBGI = C18N.A0Q(this.A09).BGI(C18N.A0T(C18O.A0N().A0g), "");
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        if (!z) {
            strBGI = "";
        }
        graphQlQueryParamSetA0U.A06("hash", strBGI);
        C0M4 c0m4 = c7yv.A00;
        if (((C50e) c0m4.get()).A0I()) {
            graphQlQueryParamSetA0U.A05("carrier_id_override", Integer.valueOf(((C50e) c0m4.get()).A06()));
        }
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C194619Gb.class, null, "FetchCmsQuery", null, "fbandroid", null, 755885682, 0, 416148177L, 416148177L, false, true));
        AbstractC93754aD.A1B(c84793wtA0F, false);
        AbstractC272018e.A09(c7yv.A01, 66026);
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        AbstractC93734aB.A1N(c84793wtA0F, 453586272481763L);
        C85303yD c85303yDA03 = c1obA02.A03(c84793wtA0F);
        synchronized (this.A0E) {
            ListenableFuture listenableFuture = this.A00;
            if (listenableFuture != null) {
                listenableFuture.cancel(true);
            }
            this.A00 = c85303yDA03;
        }
        C1E6.A0C(this.A0H, new C9CO(fbUserSession, this, 3), c85303yDA03);
        return c85303yDA03;
    }

    public String A03(FbUserSession fbUserSession, String str, int i) {
        return A04(fbUserSession, str, this.A0G.getString(i));
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String A04(FbUserSession fbUserSession, String str, String str2) {
        boolean z;
        boolean z2;
        C0M4 c0m4 = this.A0C;
        if (c0m4.get() != null) {
            z = AbstractC93734aB.A0t(c0m4).A06("zero_cms_read_for_fb4a");
        }
        String strA0c = null;
        if (z) {
            if (this.A04 != null) {
                boolean z3 = this.A01 != null;
                if (!z3) {
                    C28991He c28991HeA0N = C18O.A0N();
                    C0M4 c0m42 = this.A09;
                    this.A01 = C18N.A0Q(c0m42).BGI(C18N.A0T(c28991HeA0N.A0f), null);
                    this.A04 = C18N.A0Q(c0m42).BGI(C18N.A0T(c28991HeA0N.A0i), null);
                    this.A03 = C18N.A0Q(c0m42).BGI(C18N.A0T(c28991HeA0N.A0g), null);
                    String strBGI = C18N.A0Q(c0m42).BGI(C18N.A0T(c28991HeA0N.A0h), null);
                    if (this.A01 == null || this.A04 == null || this.A03 == null || strBGI == null) {
                        z2 = false;
                    } else {
                        try {
                            JSONObject jSONObjectA18 = C18N.A18(strBGI);
                            LinkedHashMap linkedHashMapA10 = C18N.A10();
                            Iterator<String> itKeys = jSONObjectA18.keys();
                            while (itKeys.hasNext()) {
                                String strA0h = AnonymousClass001.A0h(itKeys);
                                linkedHashMapA10.put(strA0h, jSONObjectA18.getString(strA0h));
                            }
                            if (linkedHashMapA10.size() != 0) {
                                A01(this, linkedHashMapA10);
                            }
                        } catch (JSONException e) {
                            C18N.A0I(this.A08).softReport("ZeroCmsUtil", "Error while de-serializing cms data", e);
                        }
                        z2 = true;
                    }
                    if (!z2) {
                        A02(fbUserSession, false);
                    } else if (((C1D8) this.A07.get()).A00().toString().equals(this.A04) && C36881iW.A04(this.A0D).equals(this.A01)) {
                        strA0c = AnonymousClass001.A0c(str, this.A05);
                    }
                }
            }
        }
        return strA0c != null ? strA0c : str2;
    }

    @Override // p000X.HMT
    public void CDA() {
        A02(C1BN.A01(), false);
    }
}
