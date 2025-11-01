package com.facebook.common.gcmcompat;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.Iterator;
import p000X.AbstractC10760Rg;
import p000X.AbstractC44810L6p;
import p000X.AnonymousClass001;

/* loaded from: classes9.dex */
public final class OneoffTask implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(8);
    public int A00;
    public long A01;
    public long A02;
    public Bundle A03;
    public String A04;
    public String A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;

    public static void A00(Bundle bundle) {
        if (bundle != null) {
            Parcel parcelObtain = Parcel.obtain();
            bundle.writeToParcel(parcelObtain, 0);
            if (parcelObtain.dataSize() > 10240) {
                parcelObtain.recycle();
                throw AbstractC10760Rg.A04("Extras exceeding maximum size(10240 bytes): ", Integer.toString(parcelObtain.dataSize()));
            }
            parcelObtain.recycle();
            Iterator itA0z = AnonymousClass001.A0z(bundle);
            while (itA0z.hasNext()) {
                Object obj = bundle.get(AnonymousClass001.A0h(itA0z));
                if (obj instanceof Bundle) {
                    A00((Bundle) obj);
                } else if (!(obj instanceof Integer) && !(obj instanceof Long) && !(obj instanceof Double) && !(obj instanceof String) && !(obj instanceof Boolean)) {
                    throw AnonymousClass001.A0L("Only the following extra parameter types are supported: Integer, Long, Double, String, Boolean, and nested Bundles with the same restrictions.");
                }
            }
        }
    }

    public static void A01(String str) {
        if (TextUtils.isEmpty(str)) {
            throw AnonymousClass001.A0L("Must provide a valid tag.");
        }
        if (str.length() > 100) {
            throw AnonymousClass001.A0L("Tag is larger than max permissible tag length (100)");
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
        parcel.writeInt(this.A08 ? 1 : 0);
        parcel.writeInt(this.A06 ? 1 : 0);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A07 ? 1 : 0);
        parcel.writeBundle(this.A03);
        parcel.writeLong(this.A02);
        parcel.writeLong(this.A01);
    }
}
