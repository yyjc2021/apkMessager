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
import p000X.G60;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class MessageSearchThreadModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = EGL.A00(75);
    public int A00;
    public long A01;
    public ThreadSummary A02;
    public C51b A03;
    public ImmutableList A04;
    public Integer A05;
    public Long A06;
    public Long A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public boolean A0E;
    public boolean A0F;

    public MessageSearchThreadModel(G60 g60) {
        this.A06 = g60.A06;
        this.A08 = g60.A08;
        this.A0E = g60.A0E;
        this.A05 = g60.A05;
        this.A09 = g60.A09;
        this.A0A = g60.A0A;
        this.A00 = g60.A00;
        this.A04 = g60.A04;
        C51b c51b = g60.A03;
        C2N6.A07(c51b, "resultType");
        this.A03 = c51b;
        this.A0B = g60.A0B;
        this.A0C = g60.A0C;
        this.A0D = g60.A0D;
        this.A0F = false;
        this.A07 = g60.A07;
        ThreadSummary threadSummary = g60.A02;
        C2N6.A07(threadSummary, "threadSummary");
        this.A02 = threadSummary;
        this.A01 = g60.A01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MessageSearchThreadModel) {
                MessageSearchThreadModel messageSearchThreadModel = (MessageSearchThreadModel) obj;
                if (!C24750yX.areEqual(this.A06, messageSearchThreadModel.A06) || !C24750yX.areEqual(this.A08, messageSearchThreadModel.A08) || this.A0E != messageSearchThreadModel.A0E || !C24750yX.areEqual(this.A05, messageSearchThreadModel.A05) || !C24750yX.areEqual(this.A09, messageSearchThreadModel.A09) || !C24750yX.areEqual(this.A0A, messageSearchThreadModel.A0A) || this.A00 != messageSearchThreadModel.A00 || !C24750yX.areEqual(this.A04, messageSearchThreadModel.A04) || this.A03 != messageSearchThreadModel.A03 || !C24750yX.areEqual(this.A0B, messageSearchThreadModel.A0B) || !C24750yX.areEqual(this.A0C, messageSearchThreadModel.A0C) || !C24750yX.areEqual(this.A0D, messageSearchThreadModel.A0D) || this.A0F != messageSearchThreadModel.A0F || !C24750yX.areEqual(this.A07, messageSearchThreadModel.A07) || !C24750yX.areEqual(this.A02, messageSearchThreadModel.A02) || this.A01 != messageSearchThreadModel.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A01(C2N6.A04(this.A02, C2N6.A04(this.A07, C2N6.A02(C2N6.A04(this.A0D, C2N6.A04(this.A0C, C2N6.A04(this.A0B, (C2N6.A04(this.A04, (C2N6.A04(this.A0A, C2N6.A04(this.A09, C2N6.A04(this.A05, C2N6.A02(C2N6.A04(this.A08, C2N6.A03(this.A06)), this.A0E)))) * 31) + this.A00) * 31) + AbstractC165647oU.A08(this.A03)))), this.A0F))), this.A01);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0z(parcel, this.A06);
        C18P.A10(parcel, this.A08);
        parcel.writeInt(this.A0E ? 1 : 0);
        C18P.A0y(parcel, this.A05);
        C18P.A10(parcel, this.A09);
        C18P.A10(parcel, this.A0A);
        parcel.writeInt(this.A00);
        ImmutableList immutableList = this.A04;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                ((MessageSearchMatchRangesModel) c4ggA16.next()).writeToParcel(parcel, i);
            }
        }
        AbstractC93734aB.A1J(parcel, this.A03);
        C18P.A10(parcel, this.A0B);
        C18P.A10(parcel, this.A0C);
        C18P.A10(parcel, this.A0D);
        parcel.writeInt(this.A0F ? 1 : 0);
        C18P.A0z(parcel, this.A07);
        this.A02.writeToParcel(parcel, i);
        parcel.writeLong(this.A01);
    }
}
