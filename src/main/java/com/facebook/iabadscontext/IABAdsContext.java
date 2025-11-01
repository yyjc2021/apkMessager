package com.facebook.iabadscontext;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.browser.iabcontext.IABUIConfig;
import com.facebook.browser.iabcontext.IabCommonTrait;
import com.facebook.iabbwpextension.IABBwPExtension;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC22359AkK;
import p000X.AbstractC36441HSw;
import p000X.AbstractC44810L6p;
import p000X.AbstractC52926Pvo;
import p000X.AbstractC76793hO;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.AnonymousClass177;
import p000X.C0JW;
import p000X.C0RG;
import p000X.C18M;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C54144QqG;
import p000X.MJC;

/* loaded from: classes9.dex */
public final class IABAdsContext extends C0JW implements Parcelable, IabCommonTrait {
    public static final Parcelable.Creator CREATOR = new C54144QqG(8);
    public final IABUIConfig A00;
    public final IABAdsBwIntegrationExtension A01;
    public final IABAdsMetaCheckoutDataExtension A02;
    public final IABAdsMetaCheckoutPaymentsSDKDataExtension A03;
    public final IABAgenticSheetEntrypointPostClickDataExtension A04;
    public final IABBwPayPalExtension A05;
    public final IABDynamicAdsExtension A06;
    public final IABPostClickPersonalizationDataExtension A07;
    public final IABPostClickPersonalizationDataExtension A08;
    public final IABWatchAndBrowseWebToWAExtension A09;
    public final IgPromoAdsExtension A0A;
    public final ShopsExtensionData A0B;
    public final IABBwPExtension A0C;
    public final Integer A0D;
    public final Integer A0E;
    public final Integer A0F;
    public final Integer A0G;
    public final Integer A0H;
    public final Integer A0I;
    public final String A0J;
    public final String A0K;
    public final String A0L;
    public final String A0M;
    public final String A0N;
    public final String A0O;
    public final List A0P;
    public final List A0Q;
    public final Map A0R;
    public final Map A0S;
    public final Map A0T;
    public final IABAdsStateRestorationDataExtension A0U;
    public final IABBookmarkDataExtension A0V;

    public IABAdsContext(IABUIConfig iABUIConfig, IABAdsBwIntegrationExtension iABAdsBwIntegrationExtension, IABAdsMetaCheckoutDataExtension iABAdsMetaCheckoutDataExtension, IABAdsMetaCheckoutPaymentsSDKDataExtension iABAdsMetaCheckoutPaymentsSDKDataExtension, IABAdsStateRestorationDataExtension iABAdsStateRestorationDataExtension, IABAgenticSheetEntrypointPostClickDataExtension iABAgenticSheetEntrypointPostClickDataExtension, IABBookmarkDataExtension iABBookmarkDataExtension, IABBwPayPalExtension iABBwPayPalExtension, IABDynamicAdsExtension iABDynamicAdsExtension, IABPostClickPersonalizationDataExtension iABPostClickPersonalizationDataExtension, IABPostClickPersonalizationDataExtension iABPostClickPersonalizationDataExtension2, IABWatchAndBrowseWebToWAExtension iABWatchAndBrowseWebToWAExtension, IgPromoAdsExtension igPromoAdsExtension, ShopsExtensionData shopsExtensionData, IABBwPExtension iABBwPExtension, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, String str, String str2, String str3, String str4, String str5, String str6, List list, List list2, Map map, Map map2, Map map3) {
        C24750yX.A0G(list, 2);
        AbstractC93744aC.A1L(list2, 9, map);
        C24750yX.A0G(iABAdsMetaCheckoutDataExtension, 13);
        this.A0E = num;
        this.A0Q = list;
        this.A0K = str;
        this.A0D = num2;
        this.A0H = num3;
        this.A0I = num4;
        this.A0F = num5;
        this.A0O = str2;
        this.A0P = list2;
        this.A0R = map;
        this.A0J = str3;
        this.A0L = str4;
        this.A02 = iABAdsMetaCheckoutDataExtension;
        this.A0C = iABBwPExtension;
        this.A0A = igPromoAdsExtension;
        this.A0B = shopsExtensionData;
        this.A03 = iABAdsMetaCheckoutPaymentsSDKDataExtension;
        this.A09 = iABWatchAndBrowseWebToWAExtension;
        this.A01 = iABAdsBwIntegrationExtension;
        this.A07 = iABPostClickPersonalizationDataExtension;
        this.A08 = iABPostClickPersonalizationDataExtension2;
        this.A05 = iABBwPayPalExtension;
        this.A06 = iABDynamicAdsExtension;
        this.A0S = map2;
        this.A0T = map3;
        this.A0M = str5;
        this.A0V = iABBookmarkDataExtension;
        this.A0U = iABAdsStateRestorationDataExtension;
        this.A04 = iABAgenticSheetEntrypointPostClickDataExtension;
        this.A00 = iABUIConfig;
        this.A0N = str6;
        this.A0G = C0RG.A00;
    }

    @Override // com.facebook.browser.iabcontext.IabCommonTrait
    public List Aem() {
        return this.A0P;
    }

    @Override // com.facebook.browser.iabcontext.IabCommonTrait
    public Integer AgX() {
        return this.A0G;
    }

    @Override // com.facebook.browser.iabcontext.IabCommonTrait
    public List AlT() {
        return this.A0Q;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof IABAdsContext) {
                IABAdsContext iABAdsContext = (IABAdsContext) obj;
                if (!C24750yX.areEqual(this.A0E, iABAdsContext.A0E) || !C24750yX.areEqual(this.A0Q, iABAdsContext.A0Q) || !C24750yX.areEqual(this.A0K, iABAdsContext.A0K) || !C24750yX.areEqual(this.A0D, iABAdsContext.A0D) || !C24750yX.areEqual(this.A0H, iABAdsContext.A0H) || !C24750yX.areEqual(this.A0I, iABAdsContext.A0I) || !C24750yX.areEqual(this.A0F, iABAdsContext.A0F) || !C24750yX.areEqual(this.A0O, iABAdsContext.A0O) || !C24750yX.areEqual(this.A0P, iABAdsContext.A0P) || !C24750yX.areEqual(this.A0R, iABAdsContext.A0R) || !C24750yX.areEqual(this.A0J, iABAdsContext.A0J) || !C24750yX.areEqual(this.A0L, iABAdsContext.A0L) || !C24750yX.areEqual(this.A02, iABAdsContext.A02) || !C24750yX.areEqual(this.A0C, iABAdsContext.A0C) || !C24750yX.areEqual(this.A0A, iABAdsContext.A0A) || !C24750yX.areEqual(this.A0B, iABAdsContext.A0B) || !C24750yX.areEqual(this.A03, iABAdsContext.A03) || !C24750yX.areEqual(this.A09, iABAdsContext.A09) || !C24750yX.areEqual(this.A01, iABAdsContext.A01) || !C24750yX.areEqual(this.A07, iABAdsContext.A07) || !C24750yX.areEqual(this.A08, iABAdsContext.A08) || !C24750yX.areEqual(this.A05, iABAdsContext.A05) || !C24750yX.areEqual(this.A06, iABAdsContext.A06) || !C24750yX.areEqual(this.A0S, iABAdsContext.A0S) || !C24750yX.areEqual(this.A0T, iABAdsContext.A0T) || !C24750yX.areEqual(this.A0M, iABAdsContext.A0M) || !C24750yX.areEqual(this.A0V, iABAdsContext.A0V) || !C24750yX.areEqual(this.A0U, iABAdsContext.A0U) || !C24750yX.areEqual(this.A04, iABAdsContext.A04) || !C24750yX.areEqual(this.A00, iABAdsContext.A00) || !C24750yX.areEqual(this.A0N, iABAdsContext.A0N)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((((((((((((((((((((((((((AnonymousClass002.A03(this.A02, (((AnonymousClass002.A03(this.A0R, AnonymousClass002.A03(this.A0P, (((((((((((AnonymousClass002.A03(this.A0Q, AnonymousClass001.A00(this.A0E) * 31) + C18P.A05(this.A0K)) * 31) + AnonymousClass001.A00(this.A0D)) * 31) + AnonymousClass001.A00(this.A0H)) * 31) + AnonymousClass001.A00(this.A0I)) * 31) + AnonymousClass001.A00(this.A0F)) * 31) + C18P.A05(this.A0O)) * 31)) + C18P.A05(this.A0J)) * 31) + C18P.A05(this.A0L)) * 31) + AnonymousClass001.A00(this.A0C)) * 31) + AnonymousClass001.A00(this.A0A)) * 31) + AnonymousClass001.A00(this.A0B)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AnonymousClass001.A00(this.A09)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AnonymousClass001.A00(this.A07)) * 31) + AnonymousClass001.A00(this.A08)) * 31) + AnonymousClass001.A00(this.A05)) * 31) + AnonymousClass001.A00(this.A06)) * 31) + AnonymousClass001.A00(this.A0S)) * 31) + AnonymousClass001.A00(this.A0T)) * 31) + C18P.A05(this.A0M)) * 31) + AnonymousClass001.A00(this.A0V)) * 31) + AnonymousClass001.A00(this.A0U)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A00)) * 31) + AbstractC93734aB.A04(this.A0N);
    }

    public String toString() throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        jSONObjectA15.put("type", AbstractC52926Pvo.A00(this.A0G));
        jSONObjectA15.put("click_ids", new JSONArray((Collection) this.A0P));
        List list = this.A0Q;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(((MJC) it.next()).value);
        }
        jSONObjectA15.put("eligible_experience_types", new JSONArray((Collection) arrayListA1R));
        Integer num = this.A0E;
        if (num != null) {
            jSONObjectA15.put("impression_time", num.intValue());
        }
        String str = this.A0K;
        if (str != null) {
            jSONObjectA15.put("ad_id", str);
        }
        String str2 = this.A0O;
        if (str2 != null) {
            jSONObjectA15.put(C18M.A00(913), str2);
        }
        Integer num2 = this.A0H;
        if (num2 != null) {
            jSONObjectA15.put(C18M.A00(526), num2.intValue());
        }
        Integer num3 = this.A0I;
        if (num3 != null) {
            jSONObjectA15.put("pivot_type", num3.intValue());
        }
        Integer num4 = this.A0F;
        if (num4 != null) {
            jSONObjectA15.put("adfinder_story_type", num4.intValue());
        }
        Integer num5 = this.A0D;
        if (num5 != null) {
            jSONObjectA15.put("imp_signature", num5.intValue());
        }
        String str3 = this.A0L;
        if (str3 != null) {
            jSONObjectA15.put("ad_page_name", str3);
        }
        ShopsExtensionData shopsExtensionData = this.A0B;
        if (shopsExtensionData != null) {
            JSONObject jSONObjectA152 = AnonymousClass001.A15();
            jSONObjectA152.put("referral_experience", shopsExtensionData.A06);
            jSONObjectA152.put("referral_page", shopsExtensionData.A08);
            jSONObjectA152.put("referral_module", shopsExtensionData.A07);
            jSONObjectA152.put(AbstractC76793hO.A00(632), shopsExtensionData.A05);
            jSONObjectA152.put(C18M.A00(477), shopsExtensionData.A03);
            jSONObjectA152.put("product_ids", new JSONArray((Collection) shopsExtensionData.A0C));
            jSONObjectA152.put("surface_session", shopsExtensionData.A0B);
            jSONObjectA152.put("subtotal_with_promos_applied_amount", shopsExtensionData.A01);
            jSONObjectA152.put("subtotal_with_promos_applied_currency", shopsExtensionData.A09);
            jSONObjectA152.put("subtotal_without_promos_applied_amount", shopsExtensionData.A02);
            jSONObjectA152.put("subtotal_without_promos_applied_currency", shopsExtensionData.A0A);
            jSONObjectA15.put("shops", jSONObjectA152);
        }
        IABAgenticSheetEntrypointPostClickDataExtension iABAgenticSheetEntrypointPostClickDataExtension = this.A04;
        if (iABAgenticSheetEntrypointPostClickDataExtension != null) {
            jSONObjectA15.put("page_profile_pic_uri_string", iABAgenticSheetEntrypointPostClickDataExtension.A00);
        }
        return C24750yX.A03(jSONObjectA15);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        C18P.A0y(parcel, this.A0E);
        Iterator itA12 = AbstractC22359AkK.A12(parcel, this.A0Q);
        while (itA12.hasNext()) {
            C18N.A1D(parcel, (MJC) itA12.next());
        }
        parcel.writeString(this.A0K);
        C18P.A0y(parcel, this.A0D);
        C18P.A0y(parcel, this.A0H);
        C18P.A0y(parcel, this.A0I);
        C18P.A0y(parcel, this.A0F);
        parcel.writeString(this.A0O);
        parcel.writeStringList(this.A0P);
        Map map = this.A0R;
        parcel.writeInt(map.size());
        Iterator itA122 = AnonymousClass001.A12(map);
        while (itA122.hasNext()) {
            Map.Entry entryA0z = AbstractC44810L6p.A0z(itA122);
            C18N.A1D(parcel, (MJC) entryA0z.getKey());
            ((DisclaimerText) entryA0z.getValue()).writeToParcel(parcel, i);
        }
        parcel.writeString(this.A0J);
        parcel.writeString(this.A0L);
        this.A02.writeToParcel(parcel, i);
        parcel.writeParcelable(this.A0C, i);
        IgPromoAdsExtension igPromoAdsExtension = this.A0A;
        if (igPromoAdsExtension == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            igPromoAdsExtension.writeToParcel(parcel, i);
        }
        ShopsExtensionData shopsExtensionData = this.A0B;
        if (shopsExtensionData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            shopsExtensionData.writeToParcel(parcel, i);
        }
        IABAdsMetaCheckoutPaymentsSDKDataExtension iABAdsMetaCheckoutPaymentsSDKDataExtension = this.A03;
        if (iABAdsMetaCheckoutPaymentsSDKDataExtension == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            iABAdsMetaCheckoutPaymentsSDKDataExtension.writeToParcel(parcel, i);
        }
        IABWatchAndBrowseWebToWAExtension iABWatchAndBrowseWebToWAExtension = this.A09;
        if (iABWatchAndBrowseWebToWAExtension == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            iABWatchAndBrowseWebToWAExtension.writeToParcel(parcel, i);
        }
        IABAdsBwIntegrationExtension iABAdsBwIntegrationExtension = this.A01;
        if (iABAdsBwIntegrationExtension == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            iABAdsBwIntegrationExtension.writeToParcel(parcel, i);
        }
        IABPostClickPersonalizationDataExtension iABPostClickPersonalizationDataExtension = this.A07;
        if (iABPostClickPersonalizationDataExtension == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            iABPostClickPersonalizationDataExtension.writeToParcel(parcel, i);
        }
        IABPostClickPersonalizationDataExtension iABPostClickPersonalizationDataExtension2 = this.A08;
        if (iABPostClickPersonalizationDataExtension2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            iABPostClickPersonalizationDataExtension2.writeToParcel(parcel, i);
        }
        IABBwPayPalExtension iABBwPayPalExtension = this.A05;
        if (iABBwPayPalExtension == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            iABBwPayPalExtension.writeToParcel(parcel, i);
        }
        IABDynamicAdsExtension iABDynamicAdsExtension = this.A06;
        if (iABDynamicAdsExtension == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            iABDynamicAdsExtension.writeToParcel(parcel, i);
        }
        Map map2 = this.A0S;
        if (map2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(map2.size());
            Iterator itA123 = AnonymousClass001.A12(map2);
            while (itA123.hasNext()) {
                parcel.writeString((String) AbstractC36441HSw.A0D(parcel, itA123));
            }
        }
        Map map3 = this.A0T;
        if (map3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(map3.size());
            Iterator itA124 = AnonymousClass001.A12(map3);
            while (itA124.hasNext()) {
                Map.Entry entryA0z2 = AbstractC44810L6p.A0z(itA124);
                parcel.writeParcelable((Parcelable) entryA0z2.getKey(), i);
                parcel.writeParcelable((Parcelable) entryA0z2.getValue(), i);
            }
        }
        parcel.writeString(this.A0M);
        IABBookmarkDataExtension iABBookmarkDataExtension = this.A0V;
        if (iABBookmarkDataExtension == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            iABBookmarkDataExtension.writeToParcel(parcel, i);
        }
        IABAdsStateRestorationDataExtension iABAdsStateRestorationDataExtension = this.A0U;
        if (iABAdsStateRestorationDataExtension == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            iABAdsStateRestorationDataExtension.writeToParcel(parcel, i);
        }
        IABAgenticSheetEntrypointPostClickDataExtension iABAgenticSheetEntrypointPostClickDataExtension = this.A04;
        if (iABAgenticSheetEntrypointPostClickDataExtension == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            iABAgenticSheetEntrypointPostClickDataExtension.writeToParcel(parcel, i);
        }
        parcel.writeParcelable(this.A00, i);
        parcel.writeString(this.A0N);
    }
}
