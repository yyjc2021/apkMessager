package com.facebook.messaging.model.messages;

import android.os.Parcel;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import p000X.AbstractC34427GQy;
import p000X.C34471GUa;
import p000X.InterfaceC36415HRq;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class MediaSubscriptionManageInfoProperties extends GenericAdminMessageExtensibleData {
    public static final InterfaceC36415HRq CREATOR = new C34471GUa(4);
    public ImmutableList A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;

    public static MediaSubscriptionManageInfoProperties A00(String str, String str2, String str3, String str4, String str5) {
        ImmutableList immutableListA02 = AbstractC34427GQy.A02(str3);
        GraphQLStringDefUtil graphQLStringDefUtilA00 = GraphQLStringDefUtil.A00();
        if (str5 == null) {
            str5 = "UNSET_OR_UNRECOGNIZED_ENUM_VALUE";
        }
        String strAVe = graphQLStringDefUtilA00.AVe("GraphQLMediaSubscriptionManageMessageStateType", str5);
        MediaSubscriptionManageInfoProperties mediaSubscriptionManageInfoProperties = new MediaSubscriptionManageInfoProperties();
        mediaSubscriptionManageInfoProperties.A03 = str;
        mediaSubscriptionManageInfoProperties.A04 = str2;
        mediaSubscriptionManageInfoProperties.A00 = immutableListA02;
        mediaSubscriptionManageInfoProperties.A01 = str4;
        mediaSubscriptionManageInfoProperties.A02 = strAVe;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mediaSubscriptionManageInfoProperties;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof MediaSubscriptionManageInfoProperties)) {
            return false;
        }
        MediaSubscriptionManageInfoProperties mediaSubscriptionManageInfoProperties = (MediaSubscriptionManageInfoProperties) obj;
        return Objects.equal(this.A03, mediaSubscriptionManageInfoProperties.A03) && Objects.equal(this.A04, mediaSubscriptionManageInfoProperties.A04) && Objects.equal(AbstractC34427GQy.A03(this.A00), AbstractC34427GQy.A03(mediaSubscriptionManageInfoProperties.A00)) && Objects.equal(this.A01, mediaSubscriptionManageInfoProperties.A01) && Objects.equal(this.A02, mediaSubscriptionManageInfoProperties.A02);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A03, this.A04, AbstractC34427GQy.A03(this.A00), this.A01, this.A02});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
        parcel.writeString(AbstractC34427GQy.A03(this.A00));
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
    }
}
