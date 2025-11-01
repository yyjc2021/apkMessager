package com.facebook.privacy.audience.uafprivacyoption;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.facebook.common.util.StringLocaleUtil;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import p000X.AbstractC36434HSp;
import p000X.AbstractC47335MgN;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.AnonymousClass177;
import p000X.C0JW;
import p000X.C0RG;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C44839L7x;
import p000X.MGU;
import p000X.MGV;
import p000X.Pej;

@AutoGenJsonDeserializer
@AutoGenJsonSerializer
/* loaded from: classes11.dex */
public final class UAFPrivacyOption extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C44839L7x(17);

    @JsonProperty("currentTagExpansion")
    public final MGU currentTagExpansion;

    @JsonProperty("descriptionText")
    public final String descriptionText;

    @JsonProperty("excludedMembers")
    public final ImmutableList<UAFPrivacyAudienceMember> excludedMembers;

    @JsonProperty("explanation")
    public final String explanation;

    @JsonProperty("iconImage")
    public final UAFPrivacyImage iconImage;

    /* renamed from: id */
    @JsonProperty("id")
    public final String f3810id;

    @JsonProperty("includedMembers")
    public final ImmutableList<UAFPrivacyAudienceMember> includedMembers;

    @JsonProperty("infoType")
    public final Pej infoType;

    @JsonProperty("isEarlyAccessOn")
    public final boolean isEarlyAccessOn;

    @JsonProperty("isMostRecent")
    public final boolean isMostRecent;

    @JsonProperty("isPrimary")
    public final boolean isPrimary;

    @JsonProperty("isSelected")
    public final boolean isSelected;

    @JsonProperty("label")
    public final String label;

    @JsonProperty("legacyGraphApiPrivacyJson")
    public final String legacyGraphApiPrivacyJson;

    @JsonProperty("name")
    public final String name;

    @JsonProperty("privacyPostParam")
    public final String privacyPostParam;

    @JsonProperty("privacyRowInput")
    public final UAFPrivacyRowInput privacyRowInput;

    @JsonProperty("savedCustomPrivacyType")
    public final MGV savedCustomPrivacyType;

    @JsonProperty("tagExpansionOptions")
    public final ImmutableList<MGU> tagExpansionOptions;

    @JsonProperty("type")
    public final String type;

    public UAFPrivacyOption(UAFPrivacyImage uAFPrivacyImage, Pej pej, MGU mgu, UAFPrivacyRowInput uAFPrivacyRowInput, MGV mgv, ImmutableList immutableList, ImmutableList immutableList2, ImmutableList immutableList3, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z, boolean z2, boolean z3, boolean z4) {
        C24750yX.A0G(mgu, 13);
        C24750yX.A0G(pej, 14);
        C24750yX.A0G(immutableList, 16);
        C24750yX.A0G(immutableList2, 17);
        this.name = str;
        this.label = str2;
        this.legacyGraphApiPrivacyJson = str3;
        this.privacyPostParam = str4;
        this.explanation = str5;
        this.descriptionText = str6;
        this.f3810id = str7;
        this.type = str8;
        this.isEarlyAccessOn = z;
        this.isPrimary = z2;
        this.isSelected = z3;
        this.isMostRecent = z4;
        this.currentTagExpansion = mgu;
        this.infoType = pej;
        this.savedCustomPrivacyType = mgv;
        this.excludedMembers = immutableList;
        this.includedMembers = immutableList2;
        this.iconImage = uAFPrivacyImage;
        this.tagExpansionOptions = immutableList3;
        this.privacyRowInput = uAFPrivacyRowInput;
    }

    public static void A00(Parcel parcel, ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 0);
        parcel.writeInt(immutableList.size());
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            UAFPrivacyAudienceMember uAFPrivacyAudienceMember = (UAFPrivacyAudienceMember) it.next();
            parcel.writeString(uAFPrivacyAudienceMember.typeName);
            parcel.writeString(uAFPrivacyAudienceMember.f3809id);
            parcel.writeString(uAFPrivacyAudienceMember.name);
        }
    }

    @JsonIgnore
    public final Integer A01() {
        String str;
        UAFPrivacyImage uAFPrivacyImage = this.iconImage;
        if (uAFPrivacyImage == null || (str = uAFPrivacyImage.name) == null) {
            return C0RG.A02;
        }
        try {
            String upperCaseLocaleSafe = StringLocaleUtil.toUpperCaseLocaleSafe(str);
            C24750yX.A0F(upperCaseLocaleSafe);
            return AbstractC47335MgN.A00(upperCaseLocaleSafe);
        } catch (IllegalArgumentException unused) {
            return C0RG.A02;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof UAFPrivacyOption) {
                UAFPrivacyOption uAFPrivacyOption = (UAFPrivacyOption) obj;
                if (!C24750yX.areEqual(this.name, uAFPrivacyOption.name) || !C24750yX.areEqual(this.label, uAFPrivacyOption.label) || !C24750yX.areEqual(this.legacyGraphApiPrivacyJson, uAFPrivacyOption.legacyGraphApiPrivacyJson) || !C24750yX.areEqual(this.privacyPostParam, uAFPrivacyOption.privacyPostParam) || !C24750yX.areEqual(this.explanation, uAFPrivacyOption.explanation) || !C24750yX.areEqual(this.descriptionText, uAFPrivacyOption.descriptionText) || !C24750yX.areEqual(this.f3810id, uAFPrivacyOption.f3810id) || !C24750yX.areEqual(this.type, uAFPrivacyOption.type) || this.isEarlyAccessOn != uAFPrivacyOption.isEarlyAccessOn || this.isPrimary != uAFPrivacyOption.isPrimary || this.isSelected != uAFPrivacyOption.isSelected || this.isMostRecent != uAFPrivacyOption.isMostRecent || this.currentTagExpansion != uAFPrivacyOption.currentTagExpansion || this.infoType != uAFPrivacyOption.infoType || this.savedCustomPrivacyType != uAFPrivacyOption.savedCustomPrivacyType || !C24750yX.areEqual(this.excludedMembers, uAFPrivacyOption.excludedMembers) || !C24750yX.areEqual(this.includedMembers, uAFPrivacyOption.includedMembers) || !C24750yX.areEqual(this.iconImage, uAFPrivacyOption.iconImage) || !C24750yX.areEqual(this.tagExpansionOptions, uAFPrivacyOption.tagExpansionOptions) || !C24750yX.areEqual(this.privacyRowInput, uAFPrivacyOption.privacyRowInput)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.tagExpansionOptions, (AnonymousClass002.A03(this.includedMembers, AnonymousClass002.A03(this.excludedMembers, (AnonymousClass002.A03(this.infoType, AnonymousClass002.A03(this.currentTagExpansion, AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(((((((((((((((C18P.A05(this.name) * 31) + C18P.A05(this.label)) * 31) + C18P.A05(this.legacyGraphApiPrivacyJson)) * 31) + C18P.A05(this.privacyPostParam)) * 31) + C18P.A05(this.explanation)) * 31) + C18P.A05(this.descriptionText)) * 31) + C18P.A05(this.f3810id)) * 31) + C18P.A05(this.type)) * 31, this.isEarlyAccessOn), this.isPrimary), this.isSelected), this.isMostRecent))) + AnonymousClass001.A00(this.savedCustomPrivacyType)) * 31)) + AnonymousClass001.A00(this.iconImage)) * 31) + AbstractC93734aB.A02(this.privacyRowInput);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("UAFPrivacyOption(name=");
        sbA0k.append(this.name);
        sbA0k.append(", label=");
        sbA0k.append(this.label);
        sbA0k.append(", legacyGraphApiPrivacyJson=");
        sbA0k.append(this.legacyGraphApiPrivacyJson);
        sbA0k.append(", privacyPostParam=");
        sbA0k.append(this.privacyPostParam);
        sbA0k.append(", explanation=");
        sbA0k.append(this.explanation);
        sbA0k.append(", descriptionText=");
        sbA0k.append(this.descriptionText);
        sbA0k.append(", id=");
        sbA0k.append(this.f3810id);
        sbA0k.append(", type=");
        sbA0k.append(this.type);
        sbA0k.append(", isEarlyAccessOn=");
        sbA0k.append(this.isEarlyAccessOn);
        sbA0k.append(", isPrimary=");
        sbA0k.append(this.isPrimary);
        sbA0k.append(AbstractC36434HSp.A00(66));
        sbA0k.append(this.isSelected);
        sbA0k.append(", isMostRecent=");
        sbA0k.append(this.isMostRecent);
        sbA0k.append(", currentTagExpansion=");
        sbA0k.append(this.currentTagExpansion);
        sbA0k.append(", infoType=");
        sbA0k.append(this.infoType);
        sbA0k.append(", savedCustomPrivacyType=");
        sbA0k.append(this.savedCustomPrivacyType);
        sbA0k.append(", excludedMembers=");
        sbA0k.append(this.excludedMembers);
        sbA0k.append(", includedMembers=");
        sbA0k.append(this.includedMembers);
        sbA0k.append(", iconImage=");
        sbA0k.append(this.iconImage);
        sbA0k.append(", tagExpansionOptions=");
        sbA0k.append(this.tagExpansionOptions);
        sbA0k.append(", privacyRowInput=");
        return AnonymousClass001.A0a(this.privacyRowInput, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.name);
        parcel.writeString(this.label);
        parcel.writeString(this.legacyGraphApiPrivacyJson);
        parcel.writeString(this.privacyPostParam);
        parcel.writeString(this.explanation);
        parcel.writeString(this.descriptionText);
        parcel.writeString(this.f3810id);
        parcel.writeString(this.type);
        parcel.writeInt(this.isEarlyAccessOn ? 1 : 0);
        parcel.writeInt(this.isPrimary ? 1 : 0);
        parcel.writeInt(this.isSelected ? 1 : 0);
        parcel.writeInt(this.isMostRecent ? 1 : 0);
        C18N.A1D(parcel, this.currentTagExpansion);
        C18N.A1D(parcel, this.infoType);
        MGV mgv = this.savedCustomPrivacyType;
        if (mgv == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C18N.A1D(parcel, mgv);
        }
        A00(parcel, this.excludedMembers);
        A00(parcel, this.includedMembers);
        UAFPrivacyImage uAFPrivacyImage = this.iconImage;
        if (uAFPrivacyImage == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            uAFPrivacyImage.writeToParcel(parcel, i);
        }
        ImmutableList<MGU> immutableList = this.tagExpansionOptions;
        C24750yX.A0G(immutableList, 0);
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableList);
        Iterator<MGU> it = immutableList.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(it.next().name());
        }
        parcel.writeStringList(arrayListA1R);
        UAFPrivacyRowInput uAFPrivacyRowInput = this.privacyRowInput;
        if (uAFPrivacyRowInput == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            uAFPrivacyRowInput.writeToParcel(parcel, i);
        }
    }

    public UAFPrivacyOption() {
        this(null, Pej.A08, MGU.A06, null, null, ImmutableList.m410of(), ImmutableList.m410of(), ImmutableList.m410of(), null, null, null, null, null, null, null, null, false, false, false, false);
    }
}
