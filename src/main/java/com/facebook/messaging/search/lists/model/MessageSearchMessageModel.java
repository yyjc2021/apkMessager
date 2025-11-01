package com.facebook.messaging.search.lists.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.data.model.MessageSearchMatchRangesModel;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C51b;
import p000X.ECK;
import p000X.EGL;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class MessageSearchMessageModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = EGL.A00(74);
    public long A00;
    public ThreadSummary A01;
    public C51b A02;
    public ImmutableList A03;
    public Boolean A04;
    public Long A05;
    public Long A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public boolean A0G = false;
    public boolean A0H = false;
    public boolean A0I;

    public MessageSearchMessageModel(ThreadSummary threadSummary, C51b c51b, ImmutableList immutableList, Boolean bool, Long l, Long l2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, long j, boolean z) {
        this.A07 = str;
        this.A04 = bool;
        C2N6.A07(str2, "message");
        this.A08 = str2;
        C2N6.A07(str3, "messageId");
        this.A09 = str3;
        this.A05 = l;
        this.A0A = str4;
        this.A03 = immutableList;
        C2N6.A07(c51b, "resultType");
        this.A02 = c51b;
        this.A0B = str5;
        this.A0C = str6;
        this.A0D = str7;
        this.A0E = str8;
        this.A0I = z;
        C2N6.A07(str9, "threadKey");
        this.A0F = str9;
        this.A01 = threadSummary;
        this.A00 = j;
        this.A06 = l2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MessageSearchMessageModel) {
                MessageSearchMessageModel messageSearchMessageModel = (MessageSearchMessageModel) obj;
                if (!C24750yX.areEqual(this.A07, messageSearchMessageModel.A07) || this.A0G != messageSearchMessageModel.A0G || this.A0H != messageSearchMessageModel.A0H || !C24750yX.areEqual(this.A04, messageSearchMessageModel.A04) || !C24750yX.areEqual(this.A08, messageSearchMessageModel.A08) || !C24750yX.areEqual(this.A09, messageSearchMessageModel.A09) || !C24750yX.areEqual(this.A05, messageSearchMessageModel.A05) || !C24750yX.areEqual(this.A0A, messageSearchMessageModel.A0A) || !C24750yX.areEqual(this.A03, messageSearchMessageModel.A03) || this.A02 != messageSearchMessageModel.A02 || !C24750yX.areEqual(this.A0B, messageSearchMessageModel.A0B) || !C24750yX.areEqual(this.A0C, messageSearchMessageModel.A0C) || !C24750yX.areEqual(this.A0D, messageSearchMessageModel.A0D) || !C24750yX.areEqual(this.A0E, messageSearchMessageModel.A0E) || this.A0I != messageSearchMessageModel.A0I || !C24750yX.areEqual(this.A0F, messageSearchMessageModel.A0F) || !C24750yX.areEqual(this.A01, messageSearchMessageModel.A01) || this.A00 != messageSearchMessageModel.A00 || !C24750yX.areEqual(this.A06, messageSearchMessageModel.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A06, C2N6.A01(C2N6.A04(this.A01, C2N6.A04(this.A0F, C2N6.A02(C2N6.A04(this.A0E, C2N6.A04(this.A0D, C2N6.A04(this.A0C, C2N6.A04(this.A0B, (C2N6.A04(this.A03, C2N6.A04(this.A0A, C2N6.A04(this.A05, C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A04(this.A04, C2N6.A02(C2N6.A02(C2N6.A03(this.A07), this.A0G), this.A0H))))))) * 31) + AbstractC165647oU.A08(this.A02))))), this.A0I))), this.A00));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A07);
        parcel.writeInt(this.A0G ? 1 : 0);
        parcel.writeInt(this.A0H ? 1 : 0);
        parcel.writeInt(this.A04.booleanValue() ? 1 : 0);
        parcel.writeString(this.A08);
        parcel.writeString(this.A09);
        C18P.A0z(parcel, this.A05);
        C18P.A10(parcel, this.A0A);
        ImmutableList immutableList = this.A03;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                ((MessageSearchMatchRangesModel) c4ggA16.next()).writeToParcel(parcel, i);
            }
        }
        AbstractC93734aB.A1J(parcel, this.A02);
        C18P.A10(parcel, this.A0B);
        C18P.A10(parcel, this.A0C);
        C18P.A10(parcel, this.A0D);
        C18P.A10(parcel, this.A0E);
        parcel.writeInt(this.A0I ? 1 : 0);
        parcel.writeString(this.A0F);
        ThreadSummary threadSummary = this.A01;
        if (threadSummary == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            threadSummary.writeToParcel(parcel, i);
        }
        parcel.writeLong(this.A00);
        Long l = this.A06;
        if (l == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l.longValue());
        }
    }
}
