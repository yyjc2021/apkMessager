package com.facebook.oauthaccountlinking;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import p000X.AbstractC16250gj;
import p000X.AbstractC18180ln;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22361AkM;
import p000X.AbstractC44812L6r;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.C03R;
import p000X.C05A;
import p000X.C0RG;
import p000X.C18N;
import p000X.C18O;
import p000X.C1E6;
import p000X.C24750yX;
import p000X.C48438N5d;
import p000X.C49424Nnr;
import p000X.C62112rg;
import p000X.C99824lL;
import p000X.ECI;
import p000X.EnumC46666MKs;
import p000X.H91;
import p000X.InterfaceC12540aG;
import p000X.InterfaceC50856OfS;
import p000X.MKA;
import p000X.MKU;

/* loaded from: classes9.dex */
public abstract class OAuthAccountLinkingActivityBase extends FragmentActivity {
    public InterfaceC12540aG A01;
    public InterfaceC50856OfS A02;
    public String A03 = "";
    public Bundle A00 = new Bundle(0);
    public String A04 = "";

    public static final void A00(OAuthAccountLinkingActivityBase oAuthAccountLinkingActivityBase, Integer num, Long l, String str, String str2) {
        EnumC46666MKs enumC46666MKs;
        String string = oAuthAccountLinkingActivityBase.A00.getString(Property.SYMBOL_Z_ORDER_SOURCE);
        if (string == null) {
            string = "";
        }
        LinkedHashMap linkedHashMapA07 = C05A.A07(C18N.A17(Property.SYMBOL_Z_ORDER_SOURCE, string));
        C03R c03rA17 = C18N.A17("token_source", oAuthAccountLinkingActivityBase.A00.getString("token_source"));
        C03R c03rA172 = C18N.A17("ad_id", oAuthAccountLinkingActivityBase.A00.getString("ad_id"));
        Bundle bundle = oAuthAccountLinkingActivityBase.A00;
        String strA00 = AnonymousClass000.A00(26);
        Iterator it = AbstractC16250gj.A1H(AbstractC44812L6r.A1a("shopping_session_id", oAuthAccountLinkingActivityBase.A00.getString("shopping_session_id"), c03rA17, c03rA172, C18N.A17(strA00, bundle.getString(strA00)))).iterator();
        while (it.hasNext()) {
            C03R c03rA12 = AbstractC22353AkE.A12(it);
            Object obj = c03rA12.first;
            String str3 = (String) c03rA12.second;
            if (str3 != null && str3.length() != 0) {
                linkedHashMapA07.put(obj, str3);
            }
        }
        long jLongValue = l != null ? l.longValue() : oAuthAccountLinkingActivityBase.A00.getLong("expiry_time", 0L);
        InterfaceC12540aG interfaceC12540aG = oAuthAccountLinkingActivityBase.A01;
        String str4 = oAuthAccountLinkingActivityBase.A03;
        C24750yX.A0H(num, 1, str4);
        if (interfaceC12540aG != null) {
            C62112rg c62112rgA0A = C18O.A0A(interfaceC12540aG, "fx_third_party_account_linking");
            Integer num2 = jLongValue == 0 ? C0RG.A00 : jLongValue <= AnonymousClass001.A06() ? C0RG.A0C : C0RG.A01;
            if (c62112rgA0A.isSampled()) {
                switch (num.intValue()) {
                    case 2:
                        enumC46666MKs = EnumC46666MKs.A03;
                        break;
                    case 3:
                        enumC46666MKs = EnumC46666MKs.A04;
                        break;
                    case 4:
                        enumC46666MKs = EnumC46666MKs.A05;
                        break;
                    case 5:
                        enumC46666MKs = EnumC46666MKs.A07;
                        break;
                    case 6:
                        enumC46666MKs = EnumC46666MKs.A01;
                        break;
                    case 7:
                        enumC46666MKs = EnumC46666MKs.A06;
                        break;
                    case 8:
                        enumC46666MKs = EnumC46666MKs.A08;
                        break;
                    case 9:
                        enumC46666MKs = EnumC46666MKs.A02;
                        break;
                    case 10:
                        enumC46666MKs = EnumC46666MKs.A09;
                        break;
                    case 11:
                        enumC46666MKs = EnumC46666MKs.A0C;
                        break;
                    case 12:
                        enumC46666MKs = EnumC46666MKs.A0D;
                        break;
                    case 13:
                        enumC46666MKs = EnumC46666MKs.A0E;
                        break;
                    case 14:
                        enumC46666MKs = EnumC46666MKs.A0G;
                        break;
                    case 15:
                        enumC46666MKs = EnumC46666MKs.A0A;
                        break;
                    case 16:
                        enumC46666MKs = EnumC46666MKs.A0F;
                        break;
                    case 17:
                        enumC46666MKs = EnumC46666MKs.A0H;
                        break;
                    case 18:
                        enumC46666MKs = EnumC46666MKs.A0B;
                        break;
                    default:
                        enumC46666MKs = EnumC46666MKs.A0I;
                        break;
                }
                c62112rgA0A.A5q(enumC46666MKs, "event");
                c62112rgA0A.A6X("partner_integration_id", Long.valueOf(AbstractC93754aD.A0A(AbstractC18180ln.A0g(str4))));
                c62112rgA0A.A5q(MKA.OAUTH, "auth_mechanism");
                int iIntValue = num2.intValue();
                c62112rgA0A.A5q(iIntValue != 0 ? iIntValue != 1 ? MKU.AUTHENTICATED_EXPIRED : MKU.AUTHENTICATED_ACTIVE : MKU.UNAUTHENTICATED, "authentication_state");
                AbstractC22352AkD.A1E(c62112rgA0A, linkedHashMapA07);
                c62112rgA0A.A7f("error_message", str);
                c62112rgA0A.A7f("error_stacktrace", str2);
                c62112rgA0A.Beo();
            }
        }
    }

    public static final void A03(OAuthAccountLinkingActivityBase oAuthAccountLinkingActivityBase, String str, String str2, boolean z) throws Exception {
        if (oAuthAccountLinkingActivityBase.A02 != null) {
            try {
                Object objA0n = AbstractC93754aD.A0n(C48438N5d.class);
                C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.facebook.oauthaccountlinking.OAuthAccountLinkingGetAccessTokenMutation.BuilderForAuthCode");
                C49424Nnr c49424Nnr = (C49424Nnr) objA0n;
                GraphQlQueryParamSet graphQlQueryParamSet = c49424Nnr.A01;
                graphQlQueryParamSet.A06("authCode", str);
                C24750yX.A0G(str2, 0);
                graphQlQueryParamSet.A06("state", str2);
                InterfaceC50856OfS interfaceC50856OfS = oAuthAccountLinkingActivityBase.A02;
                graphQlQueryParamSet.A06("surface", interfaceC50856OfS != null ? interfaceC50856OfS.B2w() : null);
                C99824lL c99824lLA00 = C49424Nnr.A00(c49424Nnr);
                c99824lLA00.setMaxToleratedCacheAgeMs(0L);
                c99824lLA00.setEnsureCacheWrite(false);
                H91 h91 = new H91(4, oAuthAccountLinkingActivityBase, z);
                FbUserSession fbUserSessionA0B = AbstractC22361AkM.A0B(oAuthAccountLinkingActivityBase);
                oAuthAccountLinkingActivityBase.getApplicationContext();
                C1E6.A0E(h91, AbstractC93744aC.A0T(fbUserSessionA0B, c99824lLA00), ECI.A18());
            } catch (Exception e) {
                if (!(e instanceof ClassNotFoundException) && !(e instanceof IllegalAccessException) && !(e instanceof InstantiationException) && !(e instanceof InvocationTargetException) && !(e instanceof NoSuchMethodException)) {
                    throw e;
                }
                throw AnonymousClass001.A0U(e);
            }
        }
    }
}
