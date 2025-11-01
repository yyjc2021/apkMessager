package com.facebook.growth.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import p000X.AbstractC165607oQ;
import p000X.AbstractC29281Ij;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44811L6q;
import p000X.AnonymousClass001;
import p000X.C18O;

/* loaded from: classes9.dex */
public final class DeviceOwnerData implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(99);
    public Birthday A00 = null;
    public LinkedHashSet A02 = AbstractC165607oQ.A1B();
    public LinkedHashSet A03 = AbstractC165607oQ.A1B();
    public Set A04 = AbstractC165607oQ.A1B();
    public Set A05 = AbstractC165607oQ.A1B();
    public String A01 = "";

    public synchronized ImmutableList A00() {
        return ImmutableList.copyOf((Collection) this.A02);
    }

    public synchronized String A01() {
        return this.A01;
    }

    public synchronized void A02(DeviceOwnerData deviceOwnerData) {
        if (deviceOwnerData != null) {
            if (this.A00 == null) {
                this.A00 = deviceOwnerData.A00;
            }
            Iterator it = deviceOwnerData.A02.iterator();
            while (it.hasNext()) {
                this.A02.add(AnonymousClass001.A0h(it));
            }
            Iterator it2 = deviceOwnerData.A03.iterator();
            while (it2.hasNext()) {
                this.A03.add(AnonymousClass001.A0h(it2));
            }
            Iterator it3 = deviceOwnerData.A04.iterator();
            while (it3.hasNext()) {
                this.A04.add((FullName) it3.next());
            }
            Iterator it4 = deviceOwnerData.A05.iterator();
            while (it4.hasNext()) {
                this.A05.add(AnonymousClass001.A0h(it4));
            }
            if (AbstractC29281Ij.A09(this.A01)) {
                this.A01 = deviceOwnerData.A01;
            }
        }
    }

    public synchronized void A03(String str) {
        this.A02.add(str);
    }

    public synchronized void A04(String str) {
        this.A01 = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A00, i);
        parcel.writeStringArray(C18O.A1b(this.A02, 0));
        parcel.writeStringArray(C18O.A1b(this.A03, 0));
        parcel.writeTypedArray((FullName[]) this.A04.toArray(new FullName[0]), i);
        parcel.writeStringArray(AbstractC44811L6q.A1b(this.A05, 0));
        parcel.writeString(this.A01);
    }
}
