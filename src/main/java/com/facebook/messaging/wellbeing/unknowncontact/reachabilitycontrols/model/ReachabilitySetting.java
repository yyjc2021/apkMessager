package com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.ECF;
import p000X.ECJ;
import p000X.EnumC32498FMq;
import p000X.L8J;
import p000X.MIL;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class ReachabilitySetting implements Parcelable {
    public static volatile EnumC32498FMq A0F;
    public static final Parcelable.Creator CREATOR = new L8J(5);
    public MIL A00;
    public EnumC32498FMq A01;
    public DeliverySetting A02;
    public ImmutableList A03;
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
    public Set A0E;

    public ReachabilitySetting(MIL mil, EnumC32498FMq enumC32498FMq, DeliverySetting deliverySetting, ImmutableList immutableList, ImmutableList immutableList2, ImmutableList immutableList3, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Set set) {
        this.A01 = enumC32498FMq;
        C2N6.A07(str, "audience");
        this.A06 = str;
        C2N6.A07(deliverySetting, "currentDeliverySetting");
        this.A02 = deliverySetting;
        C2N6.A07(str2, "deliveryInfoText");
        this.A07 = str2;
        C2N6.A07(immutableList, "deliverySettings");
        this.A03 = immutableList;
        this.A08 = str3;
        C2N6.A07(immutableList2, "multiIgSettings");
        this.A04 = immutableList2;
        this.A09 = str4;
        this.A0A = str5;
        C2N6.A07(immutableList3, "proposedChanges");
        this.A05 = immutableList3;
        C2N6.A07(mil, "section");
        this.A00 = mil;
        ECF.A1Y(str6);
        this.A0B = str6;
        C2N6.A07(str7, "warningDialogueDescription");
        this.A0C = str7;
        C2N6.A07(str8, "warningDialogueTitle");
        this.A0D = str8;
        this.A0E = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public EnumC32498FMq A00() {
        if (this.A0E.contains("accessType")) {
            return this.A01;
        }
        if (A0F == null) {
            synchronized (this) {
                if (A0F == null) {
                    A0F = EnumC32498FMq.FULL_ACCESS;
                }
            }
        }
        return A0F;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ReachabilitySetting) {
                ReachabilitySetting reachabilitySetting = (ReachabilitySetting) obj;
                if (A00() != reachabilitySetting.A00() || !C24750yX.areEqual(this.A06, reachabilitySetting.A06) || !C24750yX.areEqual(this.A02, reachabilitySetting.A02) || !C24750yX.areEqual(this.A07, reachabilitySetting.A07) || !C24750yX.areEqual(this.A03, reachabilitySetting.A03) || !C24750yX.areEqual(this.A08, reachabilitySetting.A08) || !C24750yX.areEqual(this.A04, reachabilitySetting.A04) || !C24750yX.areEqual(this.A09, reachabilitySetting.A09) || !C24750yX.areEqual(this.A0A, reachabilitySetting.A0A) || !C24750yX.areEqual(this.A05, reachabilitySetting.A05) || this.A00 != reachabilitySetting.A00 || !C24750yX.areEqual(this.A0B, reachabilitySetting.A0B) || !C24750yX.areEqual(this.A0C, reachabilitySetting.A0C) || !C24750yX.areEqual(this.A0D, reachabilitySetting.A0D)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A0D, C2N6.A04(this.A0C, C2N6.A04(this.A0B, (C2N6.A04(this.A05, C2N6.A04(this.A0A, C2N6.A04(this.A09, C2N6.A04(this.A04, C2N6.A04(this.A08, C2N6.A04(this.A03, C2N6.A04(this.A07, C2N6.A04(this.A02, C2N6.A04(this.A06, AbstractC165647oU.A08(A00()) + 31))))))))) * 31) + ECJ.A01(this.A00))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0x(parcel, this.A01);
        parcel.writeString(this.A06);
        parcel.writeParcelable(this.A02, i);
        parcel.writeString(this.A07);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A03);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((DeliverySetting) c4ggA0a.next(), i);
        }
        C18P.A10(parcel, this.A08);
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A04);
        while (c4ggA0a2.hasNext()) {
            parcel.writeParcelable((MultiIgSetting) c4ggA0a2.next(), i);
        }
        C18P.A10(parcel, this.A09);
        C18P.A10(parcel, this.A0A);
        C4GG c4ggA0a3 = C18P.A0a(parcel, this.A05);
        while (c4ggA0a3.hasNext()) {
            parcel.writeParcelable((ReachabilitySettingsProposedChanges) c4ggA0a3.next(), i);
        }
        AbstractC93734aB.A1J(parcel, this.A00);
        parcel.writeString(this.A0B);
        parcel.writeString(this.A0C);
        parcel.writeString(this.A0D);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0E);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
