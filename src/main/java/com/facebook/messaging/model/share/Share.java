package com.facebook.messaging.model.share;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.business.commerce.model.retail.CommerceData;
import com.facebook.messaging.wellbeing.harmfulcontent.informtreatment.common.data.XMAInformTreatmentParams;
import com.facebook.platform.opengraph.model.OpenGraphActionRobotext;
import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.xma.data.SendTamXMAMessageParams;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;
import p000X.C24750yX;
import p000X.EDQ;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class Share implements Parcelable {
    public static final Parcelable.Creator CREATOR = EDQ.A00(34);
    public CommerceData A00;
    public XMAInformTreatmentParams A01;
    public OpenGraphActionRobotext A02;
    public SendTamXMAMessageParams A03;
    public ImmutableList A04;
    public ImmutableList A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public String A0J;

    public Share(CommerceData commerceData, XMAInformTreatmentParams xMAInformTreatmentParams, OpenGraphActionRobotext openGraphActionRobotext, SendTamXMAMessageParams sendTamXMAMessageParams, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, List list, List list2) {
        this.A0B = str6;
        this.A0H = str13;
        this.A0D = str8;
        this.A07 = str2;
        this.A0A = str5;
        this.A04 = ImmutableList.copyOf((Collection) list);
        this.A0C = str7;
        this.A05 = ImmutableList.copyOf((Collection) list2);
        this.A02 = openGraphActionRobotext;
        this.A06 = str;
        this.A09 = str4;
        this.A00 = commerceData;
        this.A03 = sendTamXMAMessageParams;
        this.A08 = str3;
        this.A01 = xMAInformTreatmentParams;
        this.A0J = str10;
        this.A0I = str14;
        this.A0F = str11;
        this.A0G = str12;
        this.A0E = str9;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A0B);
        parcel.writeString(this.A0H);
        parcel.writeString(this.A0D);
        parcel.writeString(this.A07);
        parcel.writeString(this.A0A);
        parcel.writeList(this.A04);
        parcel.writeString(this.A0C);
        parcel.writeList(this.A05);
        parcel.writeParcelable(this.A02, i);
        parcel.writeString(this.A06);
        parcel.writeString(this.A09);
        parcel.writeParcelable(this.A00, i);
        parcel.writeParcelable(this.A03, i);
        parcel.writeString(this.A08);
        parcel.writeParcelable(this.A01, i);
        parcel.writeString(this.A0J);
        parcel.writeString(this.A0I);
        parcel.writeString(this.A0F);
        parcel.writeString(this.A0G);
        parcel.writeString(this.A0E);
    }
}
