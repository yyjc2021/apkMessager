package com.instagram.common.clips.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC16250gj;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22359AkK;
import p000X.AbstractC36440HSv;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C42123Jvq;

/* loaded from: classes8.dex */
public final class HSLColorAdjustments implements Parcelable {
    public static final Parcelable.Creator CREATOR = C42123Jvq.A00(0);
    public List A00;
    public List A01;
    public List A02;
    public List A03;
    public List A04;
    public List A05;
    public List A06;
    public List A07;

    public /* synthetic */ HSLColorAdjustments(List list, List list2, List list3, List list4, List list5, List list6, List list7, List list8, DefaultConstructorMarker defaultConstructorMarker, int i) {
        Float fA0o = AbstractC22355AkG.A0o();
        List listA1H = AbstractC16250gj.A1H(fA0o, fA0o, fA0o);
        List listA1H2 = AbstractC16250gj.A1H(fA0o, fA0o, fA0o);
        List listA1H3 = AbstractC16250gj.A1H(fA0o, fA0o, fA0o);
        List listA1H4 = AbstractC16250gj.A1H(fA0o, fA0o, fA0o);
        List listA1H5 = AbstractC16250gj.A1H(fA0o, fA0o, fA0o);
        List listA1H6 = AbstractC16250gj.A1H(fA0o, fA0o, fA0o);
        List listA1H7 = AbstractC16250gj.A1H(fA0o, fA0o, fA0o);
        List listA1H8 = AbstractC16250gj.A1H(fA0o, fA0o, fA0o);
        this.A00 = listA1H;
        this.A01 = listA1H2;
        this.A02 = listA1H3;
        this.A03 = listA1H4;
        this.A04 = listA1H5;
        this.A05 = listA1H6;
        this.A06 = listA1H7;
        this.A07 = listA1H8;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof HSLColorAdjustments) {
                HSLColorAdjustments hSLColorAdjustments = (HSLColorAdjustments) obj;
                if (!C24750yX.areEqual(this.A00, hSLColorAdjustments.A00) || !C24750yX.areEqual(this.A01, hSLColorAdjustments.A01) || !C24750yX.areEqual(this.A02, hSLColorAdjustments.A02) || !C24750yX.areEqual(this.A03, hSLColorAdjustments.A03) || !C24750yX.areEqual(this.A04, hSLColorAdjustments.A04) || !C24750yX.areEqual(this.A05, hSLColorAdjustments.A05) || !C24750yX.areEqual(this.A06, hSLColorAdjustments.A06) || !C24750yX.areEqual(this.A07, hSLColorAdjustments.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A07, AnonymousClass002.A03(this.A06, AnonymousClass002.A03(this.A05, AnonymousClass002.A03(this.A04, AnonymousClass002.A03(this.A03, AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A01, C18N.A06(this.A00))))))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("HSLColorAdjustments(hsl0=");
        sbA0k.append(this.A00);
        sbA0k.append(", hsl1=");
        sbA0k.append(this.A01);
        sbA0k.append(", hsl2=");
        sbA0k.append(this.A02);
        sbA0k.append(", hsl3=");
        sbA0k.append(this.A03);
        sbA0k.append(", hsl4=");
        sbA0k.append(this.A04);
        sbA0k.append(", hsl5=");
        sbA0k.append(this.A05);
        sbA0k.append(", hsl6=");
        sbA0k.append(this.A06);
        sbA0k.append(", hsl7=");
        return AnonymousClass001.A0a(this.A07, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        Iterator itA12 = AbstractC22359AkK.A12(parcel, this.A00);
        while (itA12.hasNext()) {
            AbstractC36440HSv.A0u(parcel, itA12);
        }
        Iterator itA122 = AbstractC22359AkK.A12(parcel, this.A01);
        while (itA122.hasNext()) {
            AbstractC36440HSv.A0u(parcel, itA122);
        }
        Iterator itA123 = AbstractC22359AkK.A12(parcel, this.A02);
        while (itA123.hasNext()) {
            AbstractC36440HSv.A0u(parcel, itA123);
        }
        Iterator itA124 = AbstractC22359AkK.A12(parcel, this.A03);
        while (itA124.hasNext()) {
            AbstractC36440HSv.A0u(parcel, itA124);
        }
        Iterator itA125 = AbstractC22359AkK.A12(parcel, this.A04);
        while (itA125.hasNext()) {
            AbstractC36440HSv.A0u(parcel, itA125);
        }
        Iterator itA126 = AbstractC22359AkK.A12(parcel, this.A05);
        while (itA126.hasNext()) {
            AbstractC36440HSv.A0u(parcel, itA126);
        }
        Iterator itA127 = AbstractC22359AkK.A12(parcel, this.A06);
        while (itA127.hasNext()) {
            AbstractC36440HSv.A0u(parcel, itA127);
        }
        Iterator itA128 = AbstractC22359AkK.A12(parcel, this.A07);
        while (itA128.hasNext()) {
            AbstractC36440HSv.A0u(parcel, itA128);
        }
    }

    public HSLColorAdjustments() {
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 255);
    }
}
