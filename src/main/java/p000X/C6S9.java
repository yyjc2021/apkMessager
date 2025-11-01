package p000X;

import android.net.Uri;
import com.facebook.common.dextricks.DexStore;
import com.facebook.graphql.enums.EnumHelper;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.mapbox.mapboxsdk.style.layers.Property;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONObject;

/* renamed from: X.6S9, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6S9 {
    public static final C6S9 A01 = new C6S9();
    public static final Set A02 = AbstractC061004r.A0G(new C6SA[]{C6SA.MEDIA_LABEL, C6SA.POST_LABEL, C6SA.WARNING_SCREENS, C6SA.POST_COVER, C6SA.UNSET_OR_UNRECOGNIZED_ENUM_VALUE});
    public static final C0K4 A03 = AnonymousClass016.A01(C6SB.A00);
    public static final C273418w A00 = C273518x.A00(65574);

    @NeverInline
    public static final Uri A00(C7AH c7ah) {
        String strA0W;
        Uri uriA04 = null;
        if (c7ah != null) {
            AbstractC187648sH abstractC187648sHA02 = c7ah.A02(C153527Fr.class, "favicon");
            C7A7 c7a7 = abstractC187648sHA02 != null ? new C7A7(abstractC187648sHA02.A00) : null;
            if (c7a7 != null && (strA0W = AbstractC93764aE.A0W(c7a7)) != null) {
                try {
                    uriA04 = C0C4.A04(strA0W);
                    return uriA04;
                } catch (SecurityException | UnsupportedOperationException unused) {
                    return uriA04;
                }
            }
        }
        return null;
    }

    public static final C186418px A01(C188558ug c188558ug) {
        EnumC188568uh enumC188568uhA0D;
        String strName;
        String strA0A = c188558ug.A0A("title");
        if (strA0A == null || (enumC188568uhA0D = c188558ug.A0D()) == null || (strName = enumC188568uhA0D.name()) == null) {
            return null;
        }
        String strA0A2 = c188558ug.A0A("action_url");
        Uri uriA0H = strA0A2 != null ? AbstractC93754aD.A0H(strA0A2, A03) : null;
        String strA0A3 = c188558ug.A0A("native_url");
        Uri uriA0H2 = strA0A3 != null ? AbstractC93754aD.A0H(strA0A3, A03) : null;
        String strA0A4 = c188558ug.A0A("target_id");
        Long lA0c = strA0A4 != null ? C18O.A0c(strA0A4) : null;
        if (uriA0H == null && uriA0H2 == null) {
            return null;
        }
        return new C186418px(new C130906Du(uriA0H, uriA0H2, null, null, lA0c, strName), strA0A);
    }

    public static final EnumC1294968a A02(C139066fH c139066fH) {
        AbstractC187648sH abstractC187648sHA02;
        if (c139066fH != null && (abstractC187648sHA02 = c139066fH.A02(C139076fI.class, "overlay")) != null) {
            JSONObject jSONObject = abstractC187648sHA02.A00;
            EnumC1294968a enumC1294968a = (EnumC1294968a) (jSONObject.isNull("overlayContentType") ? null : EnumHelper.A00(jSONObject.optString("overlayContentType"), EnumC1294968a.UNSET_OR_UNRECOGNIZED_ENUM_VALUE));
            if (enumC1294968a != null) {
                return enumC1294968a;
            }
        }
        return EnumC1294968a.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
    }

    public static final InterfaceC1519178w A03(C139066fH c139066fH) {
        InterfaceC1519178w c130906Du;
        AbstractC187648sH abstractC187648sHA02;
        C188558ug c188558ug;
        EnumC188568uh enumC188568uhA0D;
        if (c139066fH == null || (abstractC187648sHA02 = c139066fH.A02(C139196fU.class, "default_cta")) == null || (enumC188568uhA0D = (c188558ug = new C188558ug(abstractC187648sHA02.A00)).A0D()) == null) {
            c130906Du = C6FS.A1W;
        } else {
            String strA0A = c188558ug.A0A("target_id");
            Long lA0c = strA0A != null ? C18O.A0c(strA0A) : null;
            EnumC125845w6 enumC125845w6A00 = C6DK.A00(c188558ug);
            String strA0A2 = c188558ug.A0A("action_url");
            Uri uriA01 = strA0A2 != null ? C0C4.A01((C83953vD) A03.getValue(), strA0A2) : null;
            String strA0A3 = c188558ug.A0A("native_url");
            Uri uriA012 = strA0A3 != null ? C0C4.A01((C83953vD) A03.getValue(), strA0A3) : null;
            String string = enumC188568uhA0D.toString();
            C24750yX.A0C(string);
            String lowerCase = string.toLowerCase(Locale.ROOT);
            C24750yX.A0C(lowerCase);
            c130906Du = new C130906Du(uriA01, uriA012, enumC125845w6A00, null, lA0c, lowerCase);
        }
        return c130906Du;
    }

    public static final C139816gW A04(C7AB c7ab) {
        AbstractC187648sH abstractC187648sHA02;
        String strA0A;
        Uri uriA04;
        EnumC188708uv enumC188708uv;
        Integer num = (c7ab == null || (enumC188708uv = (EnumC188708uv) c7ab.A09("verified_type", EnumC188708uv.A01)) == null || enumC188708uv.ordinal() != 1) ? C0RG.A00 : C0RG.A0C;
        if (c7ab == null || (abstractC187648sHA02 = c7ab.A02(C7AC.class, "image")) == null || (strA0A = new C7A7(abstractC187648sHA02.A00).A0A("url")) == null) {
            return null;
        }
        try {
            uriA04 = C0C4.A04(strA0A);
        } catch (SecurityException | UnsupportedOperationException unused) {
            uriA04 = null;
        }
        String strA0A2 = c7ab.A0A("title");
        if (strA0A2 == null) {
            strA0A2 = "";
        }
        if (strA0A2.length() <= 0) {
            String strA0A3 = c7ab.A0A("subtitle");
            if (strA0A3 == null) {
                strA0A3 = "";
            }
            if (strA0A3.length() <= 0 && uriA04 == null) {
                return null;
            }
        }
        String strA0A4 = c7ab.A0A("title");
        if (strA0A4 == null) {
            strA0A4 = "";
        }
        String strA0A5 = c7ab.A0A("subtitle");
        if (strA0A5 == null) {
            strA0A5 = "";
        }
        return new C139816gW(uriA04, C6SD.A04, num, strA0A4, strA0A5);
    }

    public static final Integer A05(EnumC112775Qf enumC112775Qf) {
        if (enumC112775Qf == null) {
            return null;
        }
        int iOrdinal = enumC112775Qf.ordinal();
        if (iOrdinal == 3) {
            return C0RG.A01;
        }
        if (iOrdinal == 5) {
            return C0RG.A0C;
        }
        if (iOrdinal == 2) {
            return C0RG.A00;
        }
        if (iOrdinal == 8) {
            return C0RG.A0u;
        }
        if (iOrdinal == 9) {
            return C0RG.A15;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C139186fT A06(C139066fH c139066fH) {
        String strA0A;
        C7AJ c7ajA0D;
        C7A7 c7a7A0D;
        String strA0A2;
        int iOptInt;
        int iOptInt2;
        String strA0A3;
        String strOptString;
        C7AH c7ahA0D = c139066fH.A0D();
        C186328po c186328po = null;
        String strA0A4 = c7ahA0D != null ? c7ahA0D.A0A("title") : null;
        if (strA0A4 == null) {
            strA0A4 = "";
        }
        if (c7ahA0D == null || (strA0A = c7ahA0D.A0A("subtitle")) == null) {
            strA0A = "";
        }
        Uri uriA00 = A00(c7ahA0D);
        InterfaceC22064Af0 c139886ge = null;
        AbstractC187648sH abstractC187648sHA02 = c139066fH.A02(C153637Gc.class, "gating");
        if (abstractC187648sHA02 != null) {
            JSONObject jSONObject = abstractC187648sHA02.A00;
            C6SA c6sa = C6SA.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
            C24750yX.A0C(EnumHelper.A00(jSONObject.optString("type"), c6sa));
            if (A02.contains(AbstractC93754aD.A0j(c6sa, "type", jSONObject))) {
                EnumC78663l7 enumC78663l7 = EnumC78663l7.A02;
                if (jSONObject.isNull("description") || (strOptString = jSONObject.optString("description")) == null) {
                    strOptString = "";
                }
                c139886ge = new C139916gh(enumC78663l7, strOptString);
            } else {
                C7AH c7ahA0D2 = c139066fH.A0D();
                if (c7ahA0D2 != null && (c7ajA0D = c7ahA0D2.A0D()) != null && (c7a7A0D = c7ajA0D.A0D()) != null && (strA0A2 = c7a7A0D.A0A("mime_type")) != null && strA0A2.startsWith("image/")) {
                    C130776Dg c130776Dg = new C130776Dg();
                    c130776Dg.A0F = strA0A2;
                    JSONObject jSONObject2 = c7ajA0D.A00;
                    c130776Dg.A02 = jSONObject2.optInt(Property.ICON_TEXT_FIT_WIDTH);
                    c130776Dg.A01 = jSONObject2.optInt(Property.ICON_TEXT_FIT_HEIGHT);
                    c130776Dg.A01(String.valueOf(c7a7A0D.A0A("url")));
                    c139886ge = new C139886ge(new Photo(c130776Dg));
                }
            }
        }
        AbstractC187648sH abstractC187648sHA022 = c139066fH.A02(C139226fX.class, "header");
        C139816gW c139816gWA04 = A04(abstractC187648sHA022 != null ? new C7AB(abstractC187648sHA022.A00) : null);
        List listA07 = A07(c139066fH);
        if (c7ahA0D != null) {
            JSONObject jSONObject3 = c7ahA0D.A00;
            iOptInt = jSONObject3.optInt("max_title_num_lines");
            iOptInt2 = jSONObject3.optInt("max_subtitle_num_lines");
        } else {
            iOptInt = 1;
            iOptInt2 = 3;
        }
        AbstractC187648sH abstractC187648sHA023 = c139066fH.A02(C139096fK.class, DexStore.CONFIG_FILENAME);
        boolean zA0C = abstractC187648sHA023 != null ? new C139806gV(abstractC187648sHA023.A00).A0C("body_as_overlay") : false;
        C7AH c7ahA0D3 = c139066fH.A0D();
        Integer numA05 = A05(c7ahA0D3 != null ? (EnumC112775Qf) c7ahA0D3.A09("subtitle_decoration_type", EnumC112775Qf.UNSET_OR_UNRECOGNIZED_ENUM_VALUE) : null);
        if (strA0A4.length() == 0 && strA0A.length() == 0 && c139816gWA04 == null && c139886ge == null) {
            return null;
        }
        if (c7ahA0D != null && (strA0A3 = c7ahA0D.A0A("source_text")) != null) {
            c186328po = new C186328po(strA0A3, numA05, 2);
        }
        return new C139186fT(uriA00, c186328po, c139816gWA04, c139886ge, strA0A4, strA0A, listA07, iOptInt, iOptInt2, zA0C);
    }

    public final List A07(C139066fH c139066fH) {
        C186418px c186418pxA01;
        C188558ug c188558ugA0F;
        C188558ug c188558ugA0E;
        C186418px c186418pxA012 = null;
        C186418px c186418pxA013 = (c139066fH == null || (c188558ugA0E = c139066fH.A0E()) == null) ? null : A01(c188558ugA0E);
        if (c139066fH == null || (c188558ugA0F = c139066fH.A0F()) == null) {
            c186418pxA01 = null;
            if (c139066fH != null) {
            }
            return AbstractC061004r.A0C(new C186418px[]{c186418pxA013, c186418pxA01, c186418pxA012});
        }
        c186418pxA01 = A01(c188558ugA0F);
        C188558ug c188558ugA0G = c139066fH.A0G();
        if (c188558ugA0G != null) {
            c186418pxA012 = A01(c188558ugA0G);
        }
        return AbstractC061004r.A0C(new C186418px[]{c186418pxA013, c186418pxA01, c186418pxA012});
    }
}
