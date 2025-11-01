package com.facebook.privacy.audience.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.facebook.privacy.audience.uafprivacyoption.UAFPrivacyOption;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.base.MoreObjects;
import com.google.common.collect.ImmutableList;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import p000X.AbstractC57668Sst;
import p000X.C0DB;
import p000X.C18O;
import p000X.C44839L7x;
import p000X.C4GG;
import p000X.C51T;
import p000X.ECH;
import p000X.NQ3;
import p000X.SDD;
import p000X.SDE;
import p000X.SDF;

@AutoGenJsonSerializer
@JsonDeserialize(using = PrivacyOptionsResultDeserializer.class)
@JsonSerialize(using = PrivacyOptionsResultSerializer.class)
@AutoGenJsonDeserializer
/* loaded from: classes11.dex */
public final class PrivacyOptionsResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C44839L7x(13);

    @JsonProperty("audience_picker_description_override")
    public final ImmutableList<SDF> audiencePickerDescriptionFromServer;

    @JsonProperty("basic_privacy_options")
    public final ImmutableList<UAFPrivacyOption> basicPrivacyOptions;

    @JsonProperty("default_privacy_info")
    public final SDD defaultPrivacyInfo;

    @JsonProperty("expandable_privacy_option_indices")
    public final ImmutableList<Integer> expandablePrivacyOptionIndices;

    @JsonProperty("friend_list_privacy_options")
    public final ImmutableList<UAFPrivacyOption> friendListPrivacyOptions;

    @JsonProperty("is_result_from_server")
    public final boolean isResultFromServer;

    @JsonProperty("is_selected_option_external")
    public final boolean isSelectedOptionExternal;

    @JsonProperty("primary_option_indices")
    public final ImmutableList<Integer> primaryOptionIndices;

    @JsonProperty("privacy_scope_for_composer")
    public final SDE privacyScopeForComposer;

    @JsonProperty("privacy_write_id")
    public final String privacyWriteId;

    @JsonProperty("recent_privacy_option")
    public final UAFPrivacyOption recentPrivacyOption;

    @JsonProperty("recent_privacy_option_index")
    public final int recentPrivacyOptionIndex;

    @JsonProperty("selected_privacy_option")
    public final UAFPrivacyOption selectedPrivacyOption;

    @JsonProperty("selected_privacy_option_index")
    public final int selectedPrivacyOptionIndex;

    public PrivacyOptionsResult(Parcel parcel) {
        Parcelable.Creator creator = UAFPrivacyOption.CREATOR;
        this.basicPrivacyOptions = C51T.A00(parcel, creator);
        this.friendListPrivacyOptions = C51T.A00(parcel, creator);
        AbstractCollection arrayList = parcel.readArrayList(Integer.class.getClassLoader());
        this.primaryOptionIndices = arrayList == null ? ImmutableList.m410of() : arrayList instanceof ImmutableList ? (ImmutableList) arrayList : ImmutableList.copyOf((Collection) arrayList);
        AbstractCollection arrayList2 = parcel.readArrayList(Integer.class.getClassLoader());
        this.expandablePrivacyOptionIndices = arrayList2 == null ? ImmutableList.m410of() : arrayList2 instanceof ImmutableList ? (ImmutableList) arrayList2 : ImmutableList.copyOf((Collection) arrayList2);
        this.selectedPrivacyOptionIndex = parcel.readInt();
        this.selectedPrivacyOption = A00((UAFPrivacyOption) C18O.A07(parcel, UAFPrivacyOption.class));
        NQ3.A01(parcel);
        this.defaultPrivacyInfo = null;
        ArrayList arrayListA05 = NQ3.A05(parcel);
        this.audiencePickerDescriptionFromServer = arrayListA05 == null ? null : ImmutableList.copyOf((Collection) arrayListA05);
        this.privacyWriteId = parcel.readString();
        this.recentPrivacyOptionIndex = parcel.readInt();
        this.recentPrivacyOption = A00((UAFPrivacyOption) C18O.A07(parcel, UAFPrivacyOption.class));
        this.isSelectedOptionExternal = C51T.A0L(parcel);
        this.isResultFromServer = C51T.A0L(parcel);
        NQ3.A01(parcel);
        this.privacyScopeForComposer = null;
    }

    @JsonIgnore
    private UAFPrivacyOption A00(UAFPrivacyOption uAFPrivacyOption) {
        C4GG it = this.basicPrivacyOptions.iterator();
        while (it.hasNext()) {
            UAFPrivacyOption uAFPrivacyOption2 = (UAFPrivacyOption) it.next();
            if (AbstractC57668Sst.A00(uAFPrivacyOption2, uAFPrivacyOption)) {
                return uAFPrivacyOption2;
            }
        }
        C4GG it2 = this.friendListPrivacyOptions.iterator();
        while (it2.hasNext()) {
            UAFPrivacyOption uAFPrivacyOption3 = (UAFPrivacyOption) it2.next();
            if (AbstractC57668Sst.A00(uAFPrivacyOption3, uAFPrivacyOption)) {
                return uAFPrivacyOption3;
            }
        }
        return null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj != null) {
            if (obj != this) {
                if (obj instanceof PrivacyOptionsResult) {
                    PrivacyOptionsResult privacyOptionsResult = (PrivacyOptionsResult) obj;
                    if (this.basicPrivacyOptions.size() == privacyOptionsResult.basicPrivacyOptions.size()) {
                        int i = 0;
                        while (true) {
                            if (i < this.basicPrivacyOptions.size()) {
                                if (!AbstractC57668Sst.A00(this.basicPrivacyOptions.get(i), privacyOptionsResult.basicPrivacyOptions.get(i))) {
                                    break;
                                }
                                i++;
                            } else if (this.friendListPrivacyOptions.size() == privacyOptionsResult.friendListPrivacyOptions.size()) {
                                int i2 = 0;
                                while (true) {
                                    if (i2 >= this.friendListPrivacyOptions.size()) {
                                        boolean zA01 = C0DB.A01(this.primaryOptionIndices);
                                        boolean zA012 = C0DB.A01(privacyOptionsResult.primaryOptionIndices);
                                        if (!(zA01 ^ zA012) && (zA01 || zA012 || this.primaryOptionIndices.equals(privacyOptionsResult.primaryOptionIndices))) {
                                            boolean zA013 = C0DB.A01(this.expandablePrivacyOptionIndices);
                                            boolean zA014 = C0DB.A01(privacyOptionsResult.expandablePrivacyOptionIndices);
                                            if ((zA013 ^ zA014) || ((!zA013 && !zA014 && !this.expandablePrivacyOptionIndices.equals(privacyOptionsResult.expandablePrivacyOptionIndices)) || this.selectedPrivacyOptionIndex != privacyOptionsResult.selectedPrivacyOptionIndex || !AbstractC57668Sst.A00(this.selectedPrivacyOption, privacyOptionsResult.selectedPrivacyOption) || this.audiencePickerDescriptionFromServer != privacyOptionsResult.audiencePickerDescriptionFromServer || (((str = this.privacyWriteId) != null && !str.equals(str)) || this.recentPrivacyOptionIndex != privacyOptionsResult.recentPrivacyOptionIndex || !AbstractC57668Sst.A00(this.recentPrivacyOption, privacyOptionsResult.recentPrivacyOption) || this.isSelectedOptionExternal != privacyOptionsResult.isSelectedOptionExternal || this.isResultFromServer != privacyOptionsResult.isResultFromServer))) {
                                                break;
                                            }
                                        } else {
                                            return false;
                                        }
                                    } else {
                                        if (!AbstractC57668Sst.A00(this.friendListPrivacyOptions.get(i2), privacyOptionsResult.friendListPrivacyOptions.get(i2))) {
                                            break;
                                        }
                                        i2++;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{ECH.A0s(this.basicPrivacyOptions), ECH.A0s(this.friendListPrivacyOptions), ECH.A0s(this.primaryOptionIndices), ECH.A0s(this.expandablePrivacyOptionIndices), Integer.valueOf(this.selectedPrivacyOptionIndex), Integer.valueOf(this.recentPrivacyOptionIndex), Boolean.valueOf(this.isSelectedOptionExternal), Boolean.valueOf(this.isResultFromServer)});
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(PrivacyOptionsResult.class);
        stringHelper.add("basicPrivacyOptions", this.basicPrivacyOptions);
        stringHelper.add("friendListOptions", this.friendListPrivacyOptions);
        stringHelper.add("primaryOptionIndices", this.primaryOptionIndices);
        stringHelper.add("expandablePrivacyOptionIndices", this.expandablePrivacyOptionIndices);
        stringHelper.add("selectedPrivacyOptionIndex", this.selectedPrivacyOptionIndex);
        stringHelper.add("selectedPrivacyOption", this.selectedPrivacyOption);
        stringHelper.add("defaultPrivacyInfo", (Object) null);
        stringHelper.add("audiencePickerDescriptionFromServer", this.audiencePickerDescriptionFromServer);
        stringHelper.add("privacyWriteId", this.privacyWriteId);
        stringHelper.add("recentPrivacyOptionIndex", this.recentPrivacyOptionIndex);
        stringHelper.add("recentPrivacyOption", this.recentPrivacyOption);
        stringHelper.add("isSelectedOptionExternal", this.isSelectedOptionExternal);
        stringHelper.add("privacyScopeForComposer", (Object) null);
        return stringHelper.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.basicPrivacyOptions);
        parcel.writeTypedList(this.friendListPrivacyOptions);
        parcel.writeList(this.primaryOptionIndices);
        parcel.writeList(this.expandablePrivacyOptionIndices);
        parcel.writeInt(this.selectedPrivacyOptionIndex);
        parcel.writeParcelable(this.selectedPrivacyOption, i);
        parcel.writeInt(-1);
        NQ3.A0A(parcel, this.audiencePickerDescriptionFromServer);
        parcel.writeString(this.privacyWriteId);
        parcel.writeInt(this.recentPrivacyOptionIndex);
        parcel.writeParcelable(this.recentPrivacyOption, i);
        parcel.writeInt(this.isSelectedOptionExternal ? 1 : 0);
        parcel.writeInt(this.isResultFromServer ? 1 : 0);
        parcel.writeInt(-1);
    }

    public PrivacyOptionsResult() {
        this.basicPrivacyOptions = ImmutableList.m410of();
        this.friendListPrivacyOptions = ImmutableList.m410of();
        this.primaryOptionIndices = ImmutableList.m410of();
        this.expandablePrivacyOptionIndices = ImmutableList.m410of();
        this.selectedPrivacyOptionIndex = -1;
        this.selectedPrivacyOption = null;
        this.defaultPrivacyInfo = null;
        this.audiencePickerDescriptionFromServer = null;
        this.privacyWriteId = null;
        this.recentPrivacyOptionIndex = -1;
        this.recentPrivacyOption = null;
        this.isSelectedOptionExternal = false;
        this.isResultFromServer = false;
        this.privacyScopeForComposer = null;
    }
}
