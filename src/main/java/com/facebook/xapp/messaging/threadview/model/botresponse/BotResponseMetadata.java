package com.facebook.xapp.messaging.threadview.model.botresponse;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C36455HTq;
import p000X.EnumC142706lu;
import p000X.EnumC142716lv;
import p000X.EnumC198319Ym;
import p000X.InterfaceC118405he;

/* loaded from: classes4.dex */
public final class BotResponseMetadata extends C0JW implements Parcelable, InterfaceC118405he {
    public static final Parcelable.Creator CREATOR = new C36455HTq(65);
    public final EnumC142706lu A00;
    public final EnumC198319Ym A01;
    public final EnumC142716lv A02;
    public final PSIQueryPlan A03;
    public final ImmutableList A04;
    public final Integer A05;
    public final Integer A06;
    public final Integer A07;
    public final Integer A08;
    public final Long A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;
    public final String A0E;
    public final String A0F;
    public final String A0G;
    public final String A0H;
    public final String A0I;
    public final List A0J;
    public final boolean A0K;

    public BotResponseMetadata(EnumC142706lu enumC142706lu, EnumC198319Ym enumC198319Ym, EnumC142716lv enumC142716lv, PSIQueryPlan pSIQueryPlan, ImmutableList immutableList, Integer num, Integer num2, Integer num3, Integer num4, Long l, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, List list, boolean z) {
        C24750yX.A0G(num, 2);
        this.A0E = str;
        this.A08 = num;
        this.A0B = str2;
        this.A0C = str3;
        this.A0A = str4;
        this.A0D = str5;
        this.A04 = immutableList;
        this.A01 = enumC198319Ym;
        this.A09 = l;
        this.A00 = enumC142706lu;
        this.A02 = enumC142716lv;
        this.A0G = str6;
        this.A0K = z;
        this.A0J = list;
        this.A0F = str7;
        this.A06 = num2;
        this.A07 = num3;
        this.A0H = str8;
        this.A0I = str9;
        this.A05 = num4;
        this.A03 = pSIQueryPlan;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BotResponseMetadata) {
                BotResponseMetadata botResponseMetadata = (BotResponseMetadata) obj;
                if (!C24750yX.areEqual(this.A0E, botResponseMetadata.A0E) || this.A08 != botResponseMetadata.A08 || !C24750yX.areEqual(this.A0B, botResponseMetadata.A0B) || !C24750yX.areEqual(this.A0C, botResponseMetadata.A0C) || !C24750yX.areEqual(this.A0A, botResponseMetadata.A0A) || !C24750yX.areEqual(this.A0D, botResponseMetadata.A0D) || !C24750yX.areEqual(this.A04, botResponseMetadata.A04) || this.A01 != botResponseMetadata.A01 || !C24750yX.areEqual(this.A09, botResponseMetadata.A09) || this.A00 != botResponseMetadata.A00 || this.A02 != botResponseMetadata.A02 || !C24750yX.areEqual(this.A0G, botResponseMetadata.A0G) || this.A0K != botResponseMetadata.A0K || !C24750yX.areEqual(this.A0J, botResponseMetadata.A0J) || !C24750yX.areEqual(this.A0F, botResponseMetadata.A0F) || !C24750yX.areEqual(this.A06, botResponseMetadata.A06) || !C24750yX.areEqual(this.A07, botResponseMetadata.A07) || !C24750yX.areEqual(this.A0H, botResponseMetadata.A0H) || !C24750yX.areEqual(this.A0I, botResponseMetadata.A0I) || !C24750yX.areEqual(this.A05, botResponseMetadata.A05) || !C24750yX.areEqual(this.A03, botResponseMetadata.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA05 = C18P.A05(this.A0E) * 31;
        int iIntValue = this.A08.intValue();
        return ((((((((((((((AbstractC56782gY.A01((((((((((((((((((((AbstractC93754aD.A05(1 != iIntValue ? "NONE" : "SERVER_STREAMING_TEXT", iIntValue, iA05) + C18P.A05(this.A0B)) * 31) + C18P.A05(this.A0C)) * 31) + C18P.A05(this.A0A)) * 31) + C18P.A05(this.A0D)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AnonymousClass001.A00(this.A09)) * 31) + AnonymousClass001.A00(this.A00)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + C18P.A05(this.A0G)) * 31, this.A0K) + AnonymousClass001.A00(this.A0J)) * 31) + C18P.A05(this.A0F)) * 31) + AnonymousClass001.A00(this.A06)) * 31) + AnonymousClass001.A00(this.A07)) * 31) + C18P.A05(this.A0H)) * 31) + C18P.A05(this.A0I)) * 31) + AnonymousClass001.A00(this.A05)) * 31) + AbstractC93734aB.A02(this.A03);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A0E);
        parcel.writeString(1 - this.A08.intValue() != 0 ? "NONE" : "SERVER_STREAMING_TEXT");
        parcel.writeString(this.A0B);
        parcel.writeString(this.A0C);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A0D);
        parcel.writeSerializable(this.A04);
        EnumC198319Ym enumC198319Ym = this.A01;
        if (enumC198319Ym == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C18N.A1D(parcel, enumC198319Ym);
        }
        C18P.A0z(parcel, this.A09);
        EnumC142706lu enumC142706lu = this.A00;
        if (enumC142706lu == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C18N.A1D(parcel, enumC142706lu);
        }
        EnumC142716lv enumC142716lv = this.A02;
        if (enumC142716lv == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C18N.A1D(parcel, enumC142716lv);
        }
        parcel.writeString(this.A0G);
        parcel.writeInt(this.A0K ? 1 : 0);
        List list = this.A0J;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((AIImagineMediaInfo) it.next()).writeToParcel(parcel, i);
            }
        }
        parcel.writeString(this.A0F);
        C18P.A0y(parcel, this.A06);
        C18P.A0y(parcel, this.A07);
        parcel.writeString(this.A0H);
        parcel.writeString(this.A0I);
        C18P.A0y(parcel, this.A05);
        PSIQueryPlan pSIQueryPlan = this.A03;
        if (pSIQueryPlan == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            pSIQueryPlan.writeToParcel(parcel, i);
        }
    }
}
