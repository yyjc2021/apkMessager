package com.facebook.xapp.messaging.mentions.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC93754aD;
import p000X.C134256Rz;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C36455HTq;
import p000X.EnumC134246Ry;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public final class TextMentionRange implements Parcelable {
    public static volatile EnumC134246Ry A08;
    public static final Parcelable.Creator CREATOR = new C36455HTq(47);
    public int A00;
    public int A01;
    public EnumC134246Ry A02;
    public String A03;
    public String A04;
    public String A05;
    public Set A06;
    public boolean A07;

    public TextMentionRange(C134256Rz c134256Rz) {
        String str = c134256Rz.A03;
        C2N6.A07(str, "displayName");
        this.A03 = str;
        this.A07 = false;
        this.A00 = c134256Rz.A00;
        this.A02 = c134256Rz.A02;
        this.A04 = c134256Rz.A04;
        this.A01 = c134256Rz.A01;
        this.A05 = null;
        this.A06 = Collections.unmodifiableSet(c134256Rz.A05);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public EnumC134246Ry A00() {
        if (this.A06.contains("mentionType")) {
            return this.A02;
        }
        if (A08 == null) {
            synchronized (this) {
                if (A08 == null) {
                    A08 = EnumC134246Ry.A06;
                }
            }
        }
        return A08;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof TextMentionRange) {
                TextMentionRange textMentionRange = (TextMentionRange) obj;
                if (!C24750yX.areEqual(this.A03, textMentionRange.A03) || this.A07 != textMentionRange.A07 || this.A00 != textMentionRange.A00 || A00() != textMentionRange.A00() || !C24750yX.areEqual(this.A04, textMentionRange.A04) || this.A01 != textMentionRange.A01 || !C24750yX.areEqual(this.A05, textMentionRange.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA02 = (C2N6.A02(C2N6.A03(this.A03), this.A07) * 31) + this.A00;
        EnumC134246Ry enumC134246RyA00 = A00();
        return C2N6.A04(this.A05, (C2N6.A04(this.A04, (iA02 * 31) + (enumC134246RyA00 == null ? -1 : enumC134246RyA00.ordinal())) * 31) + this.A01);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A03);
        parcel.writeInt(this.A07 ? 1 : 0);
        parcel.writeInt(this.A00);
        C18P.A0x(parcel, this.A02);
        C18P.A10(parcel, this.A04);
        parcel.writeInt(this.A01);
        C18P.A10(parcel, this.A05);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A06);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
