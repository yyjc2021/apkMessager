package com.facebook.privacy.audience.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.privacy.audience.model.utils.PrivacyParameter;
import com.facebook.privacy.audience.uafprivacyoption.UAFPrivacyAudienceMember;
import com.facebook.privacy.audience.uafprivacyoption.UAFPrivacyImage;
import com.facebook.privacy.audience.uafprivacyoption.UAFPrivacyOption;
import com.facebook.privacy.audience.uafprivacyoption.UAFPrivacyRowInput;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.base.Joiner;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import p000X.AbstractC33473FqC;
import p000X.AbstractC57668Sst;
import p000X.AbstractC57669Ssu;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C17700kr;
import p000X.C24750yX;
import p000X.C37991kY;
import p000X.C44839L7x;
import p000X.EnumC32455FKx;
import p000X.MGU;
import p000X.MGV;
import p000X.Pej;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class SelectablePrivacyData implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C44839L7x(14);
    public PrivacyOptionsResult A00;
    public UAFPrivacyOption A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;

    /* JADX WARN: Removed duplicated region for block: B:40:0x0128 A[Catch: IOException -> 0x015b, TryCatch #0 {IOException -> 0x015b, blocks: (B:15:0x0098, B:17:0x00a8, B:19:0x00c6, B:21:0x00d2, B:24:0x00e0, B:26:0x00e6, B:27:0x00ec, B:30:0x00f5, B:31:0x00f8, B:32:0x0104, B:38:0x0122, B:40:0x0128, B:41:0x0131, B:33:0x0109, B:35:0x0115), top: B:47:0x0098 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String A00() {
        UAFPrivacyOption uAFPrivacyOption = this.A01;
        if (uAFPrivacyOption == null) {
            return null;
        }
        if (this.A00 != null && this.A03) {
            C24750yX.A0C(ImmutableList.m410of());
            C24750yX.A0C(ImmutableList.m410of());
            C24750yX.A0C(ImmutableList.m410of());
            C17700kr c17700kr = C17700kr.A00;
            String str = uAFPrivacyOption.name;
            String str2 = uAFPrivacyOption.label;
            String str3 = uAFPrivacyOption.legacyGraphApiPrivacyJson;
            String str4 = uAFPrivacyOption.privacyPostParam;
            String str5 = uAFPrivacyOption.explanation;
            String str6 = uAFPrivacyOption.descriptionText;
            String str7 = uAFPrivacyOption.f3810id;
            String str8 = uAFPrivacyOption.type;
            boolean z = uAFPrivacyOption.isEarlyAccessOn;
            boolean z2 = uAFPrivacyOption.isPrimary;
            boolean z3 = uAFPrivacyOption.isSelected;
            boolean z4 = uAFPrivacyOption.isMostRecent;
            MGU mgu = uAFPrivacyOption.currentTagExpansion;
            Pej pej = uAFPrivacyOption.infoType;
            MGV mgv = uAFPrivacyOption.savedCustomPrivacyType;
            ImmutableList<UAFPrivacyAudienceMember> immutableList = uAFPrivacyOption.excludedMembers;
            ImmutableList<UAFPrivacyAudienceMember> immutableList2 = uAFPrivacyOption.includedMembers;
            UAFPrivacyImage uAFPrivacyImage = uAFPrivacyOption.iconImage;
            ImmutableList<MGU> immutableList3 = uAFPrivacyOption.tagExpansionOptions;
            UAFPrivacyRowInput uAFPrivacyRowInput = uAFPrivacyOption.privacyRowInput;
            if (immutableList3.size() > 1) {
                MGU mgu2 = immutableList3.get(1);
                C24750yX.A0C(mgu2);
                mgu = mgu2;
                C24750yX.A0G(mgu, 0);
            }
            uAFPrivacyOption = new UAFPrivacyOption(uAFPrivacyImage, pej, mgu, uAFPrivacyRowInput, mgv, immutableList, immutableList2, immutableList3, str, str2, str3, str4, str5, str6, str7, str8, z, z2, z3, z4);
            boolean zA00 = AbstractC57669Ssu.A00(uAFPrivacyOption);
            if (zA00) {
                try {
                    PrivacyParameter privacyParameter = (PrivacyParameter) C37991kY.A00().A0S(uAFPrivacyOption.legacyGraphApiPrivacyJson, PrivacyParameter.class);
                    if (privacyParameter != null) {
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                        String string = privacyParameter.value;
                        String str9 = privacyParameter.allow;
                        String strJoin = privacyParameter.deny;
                        String str10 = privacyParameter.friends;
                        arrayListA0t.addAll(c17700kr);
                        arrayListA0t2.addAll(c17700kr);
                        if (arrayListA0t.isEmpty()) {
                            if (C24750yX.areEqual(EnumC32455FKx.A02.toString(), string) || C24750yX.areEqual(EnumC32455FKx.A05.toString(), string)) {
                            }
                            if (!arrayListA0t2.isEmpty()) {
                                strJoin = new Joiner(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1).join(arrayListA0t2);
                            }
                            String string2 = EnumC32455FKx.A03.toString();
                            PrivacyParameter privacyParameter2 = new PrivacyParameter();
                            privacyParameter2.value = string2;
                            privacyParameter2.allow = str9;
                            privacyParameter2.deny = strJoin;
                            PrivacyParameter.Settings settings = new PrivacyParameter.Settings();
                            settings.noTagExpansion = zA00;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            privacyParameter2.settings = settings;
                            privacyParameter2.friends = str10;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            uAFPrivacyOption = new UAFPrivacyOption(uAFPrivacyImage, pej, mgu, uAFPrivacyRowInput, mgv, immutableList, immutableList2, immutableList3, str, str2, C37991kY.A00().A0T(privacyParameter2), str4, str5, str6, str7, str8, z, z2, z3, z4);
                        } else {
                            if (C24750yX.areEqual(AbstractC33473FqC.A00(C0RG.A01), str9) || C24750yX.areEqual(AbstractC33473FqC.A00(C0RG.A0C), str9)) {
                                str9 = "";
                            }
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            if (str9 != null) {
                                sbA0k.append(str9);
                                sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                            }
                            int size = arrayListA0t.size();
                            for (int i = 0; i < size; i++) {
                                if (i != 0) {
                                    sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                                }
                                sbA0k.append((String) arrayListA0t.get(i));
                            }
                            string = sbA0k.toString();
                        }
                        str9 = string;
                        if (!arrayListA0t2.isEmpty()) {
                        }
                        String string22 = EnumC32455FKx.A03.toString();
                        PrivacyParameter privacyParameter22 = new PrivacyParameter();
                        privacyParameter22.value = string22;
                        privacyParameter22.allow = str9;
                        privacyParameter22.deny = strJoin;
                        PrivacyParameter.Settings settings2 = new PrivacyParameter.Settings();
                        settings2.noTagExpansion = zA00;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        privacyParameter22.settings = settings2;
                        privacyParameter22.friends = str10;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        uAFPrivacyOption = new UAFPrivacyOption(uAFPrivacyImage, pej, mgu, uAFPrivacyRowInput, mgv, immutableList, immutableList2, immutableList3, str, str2, C37991kY.A00().A0T(privacyParameter22), str4, str5, str6, str7, str8, z, z2, z3, z4);
                    }
                } catch (IOException unused) {
                    throw AnonymousClass001.A0T("Could not construct privacy.");
                }
            }
        }
        return uAFPrivacyOption.legacyGraphApiPrivacyJson;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SelectablePrivacyData) {
                SelectablePrivacyData selectablePrivacyData = (SelectablePrivacyData) obj;
                if (!C24750yX.areEqual(this.A00, selectablePrivacyData.A00) || !AbstractC57668Sst.A00(this.A01, selectablePrivacyData.A01) || this.A03 != selectablePrivacyData.A03 || this.A04 != selectablePrivacyData.A04 || this.A02 != selectablePrivacyData.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A00, Boolean.valueOf(this.A03), Boolean.valueOf(this.A04), Boolean.valueOf(this.A02)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A00, i);
        parcel.writeParcelable(this.A01, i);
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeInt(this.A04 ? 1 : 0);
        parcel.writeInt(this.A02 ? 1 : 0);
    }
}
