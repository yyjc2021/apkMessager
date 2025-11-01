package com.facebook.quicksilver.model;

import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import com.crossapp.graphql.facebook.enums.stringdefs.GraphQLCloudGamingVirtualGamepadKeycode;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C44839L7x;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class CloudGamingGredosVirtualGamepad implements Parcelable {
    public static final Parcelable.Creator CREATOR = C44839L7x.A0H(36);
    public double A00;
    public double A01;
    public double A02;
    public double A03;
    public double A04;
    public double A05;
    public double A06;
    public int A07;
    public int A08;
    public int A09;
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
    public boolean A0K;
    public boolean A0L;

    public CloudGamingGredosVirtualGamepad(Parcel parcel) {
        boolean z;
        if (Build.VERSION.SDK_INT >= 29) {
            this.A0K = parcel.readBoolean();
            z = parcel.readBoolean();
        } else {
            this.A0K = true;
            z = false;
        }
        this.A0L = z;
        this.A07 = parcel.readInt();
        this.A08 = parcel.readInt();
        this.A09 = parcel.readInt();
        this.A02 = parcel.readDouble();
        this.A03 = parcel.readDouble();
        this.A04 = parcel.readDouble();
        this.A05 = parcel.readDouble();
        this.A06 = parcel.readDouble();
        this.A0C = parcel.readString();
        this.A0D = parcel.readString();
        this.A0E = parcel.readString();
        this.A0F = parcel.readString();
        this.A0H = parcel.readString();
        this.A0G = parcel.readString();
        String string = parcel.readString();
        this.A0B = string != null ? GraphQLStringDefUtil.A00().AVe("GraphQLCloudGamingVirtualGamepadCollisionShape", string) : "CIRCLE";
        String string2 = parcel.readString();
        this.A0I = string2 != null ? GraphQLStringDefUtil.A00().AVe("GraphQLCloudGamingVirtualGamepadOrientation", string2) : "NONE";
        String string3 = parcel.readString();
        this.A0J = string3 != null ? GraphQLStringDefUtil.A00().AVe("GraphQLCloudGamingVirtualGamepadWidgetType", string3) : "BUTTON";
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        parcel.readList(arrayListA0t, GraphQLCloudGamingVirtualGamepadKeycode.class.getClassLoader());
        this.A0A = ImmutableList.copyOf((Collection) arrayListA0t);
        this.A00 = parcel.readDouble();
        this.A01 = parcel.readDouble();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        if (Build.VERSION.SDK_INT >= 29) {
            parcel.writeBoolean(this.A0K);
            parcel.writeBoolean(this.A0L);
        }
        parcel.writeInt(this.A07);
        parcel.writeInt(this.A08);
        parcel.writeInt(this.A09);
        parcel.writeDouble(this.A02);
        parcel.writeDouble(this.A03);
        parcel.writeDouble(this.A04);
        parcel.writeDouble(this.A05);
        parcel.writeDouble(this.A06);
        parcel.writeString(this.A0C);
        parcel.writeString(this.A0D);
        parcel.writeString(this.A0E);
        parcel.writeString(this.A0F);
        parcel.writeString(this.A0H);
        parcel.writeString(this.A0G);
        parcel.writeString(this.A0B);
        parcel.writeString(this.A0I);
        parcel.writeString(this.A0J);
        parcel.writeList(this.A0A);
        parcel.writeDouble(this.A00);
        parcel.writeDouble(this.A01);
    }
}
