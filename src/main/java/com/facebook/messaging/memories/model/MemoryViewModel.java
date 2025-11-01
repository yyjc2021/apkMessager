package com.facebook.messaging.memories.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC165627oS;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22359AkK;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0JW;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.EDQ;

/* loaded from: classes6.dex */
public final class MemoryViewModel extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new EDQ(16);
    public final float A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final long A04;
    public final long A05;
    public final long A06;
    public final ThreadKey A07;
    public final Integer A08;
    public final Long A09;
    public final Long A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;
    public final String A0E;
    public final String A0F;
    public final String A0G;
    public final String A0H;
    public final List A0I;
    public final List A0J;
    public final List A0K;
    public final boolean A0L;
    public final boolean A0M;
    public final boolean A0N;
    public final boolean A0O;

    public MemoryViewModel(ThreadKey threadKey, Integer num, Long l, Long l2, String str, String str2, String str3, String str4, String str5, String str6, String str7, List list, List list2, List list3, int i, int i2, int i3, long j, long j2, long j3, boolean z, boolean z2, boolean z3) {
        C18P.A1I(str, str2);
        C18O.A1Q(str4, 6, list);
        AbstractC22357AkI.A1Q(list2, 10, str6);
        this.A0C = str;
        this.A0D = str2;
        this.A07 = threadKey;
        this.A0E = str3;
        this.A05 = j;
        this.A0B = str4;
        this.A02 = i;
        this.A01 = i2;
        this.A0I = list;
        this.A0J = list2;
        this.A06 = j2;
        this.A0F = str5;
        this.A0G = str6;
        this.A0L = z;
        this.A0H = str7;
        this.A04 = j3;
        this.A0A = l;
        this.A08 = num;
        this.A09 = l2;
        this.A03 = i3;
        this.A0K = list3;
        this.A0O = z2;
        this.A0M = z3;
        this.A00 = i / i2;
        this.A0N = AbstractC165627oS.A1W(i, i2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MemoryViewModel) {
                MemoryViewModel memoryViewModel = (MemoryViewModel) obj;
                if (!C24750yX.areEqual(this.A0C, memoryViewModel.A0C) || !C24750yX.areEqual(this.A0D, memoryViewModel.A0D) || !C24750yX.areEqual(this.A07, memoryViewModel.A07) || !C24750yX.areEqual(this.A0E, memoryViewModel.A0E) || this.A05 != memoryViewModel.A05 || !C24750yX.areEqual(this.A0B, memoryViewModel.A0B) || this.A02 != memoryViewModel.A02 || this.A01 != memoryViewModel.A01 || !C24750yX.areEqual(this.A0I, memoryViewModel.A0I) || !C24750yX.areEqual(this.A0J, memoryViewModel.A0J) || this.A06 != memoryViewModel.A06 || !C24750yX.areEqual(this.A0F, memoryViewModel.A0F) || !C24750yX.areEqual(this.A0G, memoryViewModel.A0G) || this.A0L != memoryViewModel.A0L || !C24750yX.areEqual(this.A0H, memoryViewModel.A0H) || this.A04 != memoryViewModel.A04 || !C24750yX.areEqual(this.A0A, memoryViewModel.A0A) || !C24750yX.areEqual(this.A08, memoryViewModel.A08) || !C24750yX.areEqual(this.A09, memoryViewModel.A09) || this.A03 != memoryViewModel.A03 || !C24750yX.areEqual(this.A0K, memoryViewModel.A0K) || this.A0O != memoryViewModel.A0O || this.A0M != memoryViewModel.A0M) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01(AnonymousClass002.A03(this.A0K, (((((((AnonymousClass002.A01(this.A04, (AbstractC56782gY.A01(AnonymousClass001.A04(this.A0G, (AnonymousClass002.A01(this.A06, AnonymousClass002.A03(this.A0J, AnonymousClass002.A03(this.A0I, (((AnonymousClass001.A04(this.A0B, AnonymousClass002.A01(this.A05, (((AnonymousClass001.A04(this.A0D, AbstractC93734aB.A03(this.A0C)) + AnonymousClass001.A00(this.A07)) * 31) + C18P.A05(this.A0E)) * 31)) + this.A02) * 31) + this.A01) * 31))) + C18P.A05(this.A0F)) * 31), this.A0L) + C18P.A05(this.A0H)) * 31) + AnonymousClass001.A00(this.A0A)) * 31) + AnonymousClass001.A00(this.A08)) * 31) + AbstractC93734aB.A02(this.A09)) * 31) + this.A03) * 31), this.A0O), this.A0M);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A0C);
        parcel.writeString(this.A0D);
        parcel.writeParcelable(this.A07, i);
        parcel.writeString(this.A0E);
        parcel.writeLong(this.A05);
        parcel.writeString(this.A0B);
        parcel.writeInt(this.A02);
        parcel.writeInt(this.A01);
        parcel.writeStringList(this.A0I);
        parcel.writeStringList(this.A0J);
        parcel.writeLong(this.A06);
        parcel.writeString(this.A0F);
        parcel.writeString(this.A0G);
        parcel.writeInt(this.A0L ? 1 : 0);
        parcel.writeString(this.A0H);
        parcel.writeLong(this.A04);
        C18P.A0z(parcel, this.A0A);
        C18P.A0y(parcel, this.A08);
        C18P.A0z(parcel, this.A09);
        parcel.writeInt(this.A03);
        Iterator itA12 = AbstractC22359AkK.A12(parcel, this.A0K);
        while (itA12.hasNext()) {
            AbstractC22356AkH.A14(parcel, itA12, i);
        }
        parcel.writeInt(this.A0O ? 1 : 0);
        parcel.writeInt(this.A0M ? 1 : 0);
    }
}
