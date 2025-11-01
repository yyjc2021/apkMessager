package com.facebook.xapp.messaging.aibot.initparams;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.initparams.model.ThreadInitParamsMetadata;
import java.util.List;
import p000X.AbstractC93734aB;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass289;
import p000X.C0JW;
import p000X.C186168pY;
import p000X.C18P;
import p000X.C24750yX;

/* loaded from: classes4.dex */
public final class OnThreadOpenSendMessageParamsMetadata extends C0JW implements ThreadInitParamsMetadata {
    public static final AnonymousClass289 A0M;
    public static final Parcelable.Creator CREATOR = new C186168pY(7);
    public final AudioPromptMetadata A00;
    public final PhotoPromptMetadata A01;
    public final XmaPreviewMetadata A02;
    public final Boolean A03;
    public final Integer A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;
    public final String A0E;
    public final String A0F;
    public final String A0G;
    public final String A0H;
    public final String A0I;
    public final String A0J;
    public final List A0K;
    public final List A0L;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A0M = new AnonymousClass289(OnThreadOpenSendMessageParamsMetadata.class, null);
    }

    public OnThreadOpenSendMessageParamsMetadata(AudioPromptMetadata audioPromptMetadata, PhotoPromptMetadata photoPromptMetadata, XmaPreviewMetadata xmaPreviewMetadata, Boolean bool, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, List list, List list2) {
        this.A0G = str;
        this.A0E = str2;
        this.A0F = str3;
        this.A09 = str4;
        this.A04 = num;
        this.A0H = str5;
        this.A0D = str6;
        this.A05 = str7;
        this.A06 = str8;
        this.A07 = str9;
        this.A0A = str10;
        this.A08 = str11;
        this.A0I = str12;
        this.A0J = str13;
        this.A0L = list;
        this.A0K = list2;
        this.A0C = str14;
        this.A0B = str15;
        this.A03 = bool;
        this.A01 = photoPromptMetadata;
        this.A02 = xmaPreviewMetadata;
        this.A00 = audioPromptMetadata;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof OnThreadOpenSendMessageParamsMetadata) {
                OnThreadOpenSendMessageParamsMetadata onThreadOpenSendMessageParamsMetadata = (OnThreadOpenSendMessageParamsMetadata) obj;
                if (!C24750yX.areEqual(this.A0G, onThreadOpenSendMessageParamsMetadata.A0G) || !C24750yX.areEqual(this.A0E, onThreadOpenSendMessageParamsMetadata.A0E) || !C24750yX.areEqual(this.A0F, onThreadOpenSendMessageParamsMetadata.A0F) || !C24750yX.areEqual(this.A09, onThreadOpenSendMessageParamsMetadata.A09) || !C24750yX.areEqual(this.A04, onThreadOpenSendMessageParamsMetadata.A04) || !C24750yX.areEqual(this.A0H, onThreadOpenSendMessageParamsMetadata.A0H) || !C24750yX.areEqual(this.A0D, onThreadOpenSendMessageParamsMetadata.A0D) || !C24750yX.areEqual(this.A05, onThreadOpenSendMessageParamsMetadata.A05) || !C24750yX.areEqual(this.A06, onThreadOpenSendMessageParamsMetadata.A06) || !C24750yX.areEqual(this.A07, onThreadOpenSendMessageParamsMetadata.A07) || !C24750yX.areEqual(this.A0A, onThreadOpenSendMessageParamsMetadata.A0A) || !C24750yX.areEqual(this.A08, onThreadOpenSendMessageParamsMetadata.A08) || !C24750yX.areEqual(this.A0I, onThreadOpenSendMessageParamsMetadata.A0I) || !C24750yX.areEqual(this.A0J, onThreadOpenSendMessageParamsMetadata.A0J) || !C24750yX.areEqual(this.A0L, onThreadOpenSendMessageParamsMetadata.A0L) || !C24750yX.areEqual(this.A0K, onThreadOpenSendMessageParamsMetadata.A0K) || !C24750yX.areEqual(this.A0C, onThreadOpenSendMessageParamsMetadata.A0C) || !C24750yX.areEqual(this.A0B, onThreadOpenSendMessageParamsMetadata.A0B) || !C24750yX.areEqual(this.A03, onThreadOpenSendMessageParamsMetadata.A03) || !C24750yX.areEqual(this.A01, onThreadOpenSendMessageParamsMetadata.A01) || !C24750yX.areEqual(this.A02, onThreadOpenSendMessageParamsMetadata.A02) || !C24750yX.areEqual(this.A00, onThreadOpenSendMessageParamsMetadata.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((C18P.A05(this.A0G) * 31) + C18P.A05(this.A0E)) * 31) + C18P.A05(this.A0F)) * 31) + C18P.A05(this.A09)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + C18P.A05(this.A0H)) * 31) + C18P.A05(this.A0D)) * 31) + C18P.A05(this.A05)) * 31) + C18P.A05(this.A06)) * 31) + C18P.A05(this.A07)) * 31) + C18P.A05(this.A0A)) * 31) + C18P.A05(this.A08)) * 31) + C18P.A05(this.A0I)) * 31) + C18P.A05(this.A0J)) * 31) + AnonymousClass001.A00(this.A0L)) * 31) + AnonymousClass001.A00(this.A0K)) * 31) + C18P.A05(this.A0C)) * 31) + C18P.A05(this.A0B)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AbstractC93734aB.A02(this.A00);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A0G);
        parcel.writeString(this.A0E);
        parcel.writeString(this.A0F);
        parcel.writeString(this.A09);
        C18P.A0y(parcel, this.A04);
        parcel.writeString(this.A0H);
        parcel.writeString(this.A0D);
        parcel.writeString(this.A05);
        parcel.writeString(this.A06);
        parcel.writeString(this.A07);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A08);
        parcel.writeString(this.A0I);
        parcel.writeString(this.A0J);
        parcel.writeStringList(this.A0L);
        parcel.writeStringList(this.A0K);
        parcel.writeString(this.A0C);
        parcel.writeString(this.A0B);
        AbstractC93764aE.A0o(parcel, this.A03);
        PhotoPromptMetadata photoPromptMetadata = this.A01;
        if (photoPromptMetadata == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            photoPromptMetadata.writeToParcel(parcel, i);
        }
        XmaPreviewMetadata xmaPreviewMetadata = this.A02;
        if (xmaPreviewMetadata == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            xmaPreviewMetadata.writeToParcel(parcel, i);
        }
        AudioPromptMetadata audioPromptMetadata = this.A00;
        if (audioPromptMetadata == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            audioPromptMetadata.writeToParcel(parcel, i);
        }
    }
}
