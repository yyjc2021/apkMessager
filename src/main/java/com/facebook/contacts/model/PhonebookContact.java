package com.facebook.contacts.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p000X.AbstractC44810L6p;
import p000X.AnonymousClass001;
import p000X.C48211Mw0;
import p000X.C50194OGc;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class PhonebookContact implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(38);
    public ImmutableList A00;
    public ImmutableList A01;
    public ImmutableList A02;
    public ImmutableList A03;
    public ImmutableList A04;
    public ImmutableList A05;
    public ImmutableList A06;
    public ImmutableList A07;
    public ImmutableList A08;
    public ImmutableList A09;
    public ImmutableList A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public String A0J;
    public String A0K;
    public boolean A0L;
    public boolean A0M;

    public PhonebookContact(C48211Mw0 c48211Mw0) {
        this.A0B = c48211Mw0.A0B;
        this.A0C = c48211Mw0.A00;
        this.A0E = c48211Mw0.A02;
        this.A0D = c48211Mw0.A01;
        this.A0J = c48211Mw0.A07;
        this.A0F = c48211Mw0.A03;
        this.A0K = c48211Mw0.A08;
        this.A0H = c48211Mw0.A05;
        this.A0I = c48211Mw0.A06;
        this.A0G = c48211Mw0.A04;
        this.A0M = c48211Mw0.A0A;
        this.A0L = c48211Mw0.A09;
        this.A07 = ImmutableList.copyOf((Collection) c48211Mw0.A0J);
        this.A02 = ImmutableList.copyOf((Collection) c48211Mw0.A0E);
        this.A04 = ImmutableList.copyOf((Collection) c48211Mw0.A0G);
        this.A05 = ImmutableList.copyOf((Collection) c48211Mw0.A0H);
        this.A00 = ImmutableList.copyOf((Collection) c48211Mw0.A0C);
        this.A09 = ImmutableList.copyOf((Collection) c48211Mw0.A0L);
        this.A08 = ImmutableList.copyOf((Collection) c48211Mw0.A0K);
        this.A06 = ImmutableList.copyOf((Collection) c48211Mw0.A0I);
        this.A03 = ImmutableList.copyOf((Collection) c48211Mw0.A0F);
        this.A01 = ImmutableList.copyOf((Collection) c48211Mw0.A0D);
        this.A0A = ImmutableList.copyOf((Collection) c48211Mw0.A0M);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static ImmutableList A00(List list) {
        ArrayList arrayListA0v = AnonymousClass001.A0v(list);
        Collections.sort(arrayListA0v, new C50194OGc(13));
        return ImmutableList.copyOf((Collection) arrayListA0v);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A0B, this.A0C, this.A0E, this.A0D, this.A0J, this.A0F, this.A0K, this.A0H, this.A0I, this.A0G, Boolean.valueOf(this.A0M), Boolean.valueOf(this.A0L), A00(this.A07), A00(this.A02), A00(this.A04), A00(this.A05), A00(this.A00), A00(this.A09), A00(this.A08), A00(this.A06), A00(this.A03), A00(this.A01), A00(this.A0A)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A0B);
        parcel.writeString(this.A0C);
        parcel.writeString(this.A0E);
        parcel.writeString(this.A0D);
        parcel.writeString(this.A0J);
        parcel.writeString(this.A0F);
        parcel.writeString(this.A0K);
        parcel.writeString(this.A0H);
        parcel.writeString(this.A0I);
        parcel.writeString(this.A0G);
        parcel.writeInt(this.A0M ? 1 : 0);
        parcel.writeInt(this.A0L ? 1 : 0);
        parcel.writeList(this.A07);
        parcel.writeList(this.A02);
        parcel.writeList(this.A04);
        parcel.writeList(this.A05);
        parcel.writeList(this.A00);
        parcel.writeList(this.A09);
        parcel.writeList(this.A08);
        parcel.writeList(this.A06);
        parcel.writeList(this.A03);
        parcel.writeList(this.A01);
        parcel.writeList(this.A0A);
    }
}
