package com.facebook.messaging.business.attachments.generic.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;
import p000X.AnonymousClass001;
import p000X.C17700kr;
import p000X.C24750yX;
import p000X.C51T;
import p000X.EnumC39964Ixl;
import p000X.HVy;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class PlatformGenericAttachmentItem implements Parcelable {
    public static final Parcelable.Creator CREATOR = HVy.A00(59);
    public float A00;
    public int A01;
    public Uri A02;
    public Uri A03;
    public EnumC39964Ixl A04;
    public CallToAction A05;
    public ImmutableList A06;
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

    public PlatformGenericAttachmentItem(Uri uri, Uri uri2, EnumC39964Ixl enumC39964Ixl, CallToAction callToAction, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, List list, float f, int i) {
        if (str4 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A0A = str4;
        if (str9 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A0G = str9;
        this.A07 = str;
        this.A03 = uri2;
        this.A02 = uri;
        this.A09 = str3;
        this.A01 = i;
        this.A0F = str5;
        this.A0B = str5;
        this.A0C = str6;
        this.A0D = str7;
        this.A0E = str8;
        this.A00 = f;
        this.A05 = callToAction;
        this.A06 = ImmutableList.copyOf((Collection) (list == null ? C17700kr.A00 : list));
        this.A08 = str2;
        this.A04 = enumC39964Ixl;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A0G);
        parcel.writeString(this.A07);
        parcel.writeParcelable(this.A03, i);
        parcel.writeString(this.A09);
        parcel.writeInt(this.A01);
        parcel.writeString(this.A0F);
        parcel.writeString(this.A0B);
        parcel.writeString(this.A0C);
        parcel.writeString(this.A0D);
        parcel.writeString(this.A0E);
        parcel.writeFloat(this.A00);
        parcel.writeParcelable(this.A05, i);
        parcel.writeList(this.A06);
        parcel.writeParcelable(this.A02, i);
        parcel.writeString(this.A08);
        C51T.A0F(parcel, this.A04);
    }
}
